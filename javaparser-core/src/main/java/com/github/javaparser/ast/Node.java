/*
 * Copyright (C) 2007-2010 Júlio Vilmar Gesser.
 * Copyright (C) 2011, 2013-2026 The JavaParser Team.
 *
 * This file is part of JavaParser.
 *
 * JavaParser can be used either under the terms of
 * a) the GNU Lesser General Public License as published by
 *     the Free Software Foundation, either version 3 of the License, or
 *     (at your option) any later version.
 * b) the terms of the Apache License
 *
 * You should have received a copy of both licenses in LICENCE.LGPL and
 * LICENCE.APACHE. Please refer to those files for details.
 *
 * JavaParser is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU Lesser General Public License for more details.
 */
package com.github.javaparser.ast;

import static com.github.javaparser.ast.Node.Parsedness.PARSED;
import static com.github.javaparser.ast.Node.TreeTraversal.PREORDER;
import static java.util.Collections.emptySet;
import static java.util.Collections.unmodifiableList;
import static java.util.Spliterator.DISTINCT;
import static java.util.Spliterator.NONNULL;
import com.github.javaparser.HasParentNode;
import com.github.javaparser.Position;
import com.github.javaparser.Range;
import com.github.javaparser.TokenRange;
import com.github.javaparser.ast.comments.BlockComment;
import com.github.javaparser.ast.comments.Comment;
import com.github.javaparser.ast.comments.LineComment;
import com.github.javaparser.ast.nodeTypes.NodeWithOptionalScope;
import com.github.javaparser.ast.nodeTypes.NodeWithRange;
import com.github.javaparser.ast.nodeTypes.NodeWithScope;
import com.github.javaparser.ast.nodeTypes.NodeWithTokenRange;
import com.github.javaparser.ast.observer.AstObserver;
import com.github.javaparser.ast.observer.ObservableProperty;
import com.github.javaparser.ast.observer.PropagatingAstObserver;
import com.github.javaparser.ast.visitor.CloneVisitor;
import com.github.javaparser.ast.visitor.EqualsVisitor;
import com.github.javaparser.ast.visitor.HashCodeVisitor;
import com.github.javaparser.ast.visitor.Visitable;
import com.github.javaparser.metamodel.InternalProperty;
import com.github.javaparser.metamodel.JavaParserMetaModel;
import com.github.javaparser.metamodel.NodeMetaModel;
import com.github.javaparser.metamodel.OptionalProperty;
import com.github.javaparser.metamodel.PropertyMetaModel;
import com.github.javaparser.printer.ConfigurablePrinter;
import com.github.javaparser.printer.DefaultPrettyPrinter;
import com.github.javaparser.printer.Printer;
import com.github.javaparser.printer.configuration.DefaultConfigurationOption;
import com.github.javaparser.printer.configuration.DefaultPrinterConfiguration;
import com.github.javaparser.printer.configuration.DefaultPrinterConfiguration.ConfigOption;
import com.github.javaparser.printer.configuration.PrinterConfiguration;
import com.github.javaparser.resolution.SymbolResolver;
import com.github.javaparser.utils.LineSeparator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.Queue;
import java.util.Set;
import java.util.Spliterators;
import java.util.Stack;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;

/**
 * Base class for all nodes of the abstract syntax tree.
 * <h2>Construction</h2>
 * <p>The tree is built by instantiating the required nodes, then adding them to other nodes.
 * If it is the parser who is building the tree, it will use the largest constructor,
 * the one with "range" as the first parameter.
 * If you want to manually instantiate nodes, we suggest to...
 * <ul>
 * <li>use a convenience method, like "addStatement(...)", or if none are available...</li>
 * <li>use a convenient constructor, like ClassOrInterfaceType(String name), or if none are available...</li>
 * <li>use the default constructor.</li>
 * <li>Alternatively, use one of the JavaParser.parse(snippet) methods.</li>
 * </ul>
 * ... and use the various methods on the node to initialize it further, if needed.
 * <h2>Parent/child</h2>
 * <p>The parent node field is managed automatically and can be seen as read only.
 * Note that there is only one parent,
 * and trying to use the same node in two places will lead to unexpected behaviour.
 * It is advised to clone() a node before moving it around.
 * <h2>Comments</h2>
 * <p>Each Node can have one associated comment which describes it and
 * a number of "orphan comments" which it contains but are not specifically
 * associated to any child.
 * <h2>Positions</h2>
 * <p>When the parser creates nodes, it sets their source code position in the "range" field.
 * When you manually instantiate nodes, their range is not set.
 * The top left character is position 1, 1.
 * Note that since this is an <i>abstract</i> syntax tree,
 * it leaves out a lot of text from the original source file,
 * like where braces or comma's are exactly.
 * Therefore there is no position information on everything in the original source file.
 * <h2>Observers</h2>
 * <p>It is possible to add observers to the tree.
 * Any change in the tree is sent as an event to any observers watching.
 * <h2>Visitors</h2>
 * <p>The most comfortable way of working with an abstract syntax tree is using visitors.
 * You can use one of the visitors in the visitor package, or extend one of them.
 * A visitor can be "run" by calling accept on a node:
 * <pre>node.accept(visitor, argument);</pre>
 * where argument is an object of your choice (often simply null.)
 *
 * @author Julio Vilmar Gesser
 */
public abstract class Node implements Cloneable, HasParentNode<Node>, Visitable, NodeWithRange<Node>, NodeWithTokenRange<Node> {

    /**
     * Different registration mode for observers on nodes.
     */
    public enum ObserverRegistrationMode {

        /**
         * Notify exclusively for changes happening on this node alone.
         */
        JUST_THIS_NODE,
        /**
         * Notify for changes happening on this node and all its descendants existing at the moment in
         * which the observer was registered. Nodes attached later will not be observed.
         */
        THIS_NODE_AND_EXISTING_DESCENDANTS,
        /**
         * Notify for changes happening on this node and all its descendants. The descendants existing at the moment in
         * which the observer was registered will be observed immediately. As new nodes are attached later they are
         * automatically registered to be observed.
         */
        SELF_PROPAGATING
    }

    public enum Parsedness {

        PARSED, UNPARSABLE
    }

    /**
     * This can be used to sort nodes on position.
     */
    public static Comparator<NodeWithRange<?>> NODE_BY_BEGIN_POSITION = (a, b) -> {
        if (a.hasRange() && b.hasRange()) {
            return a.getRange().get().begin.compareTo(b.getRange().get().begin);
        }
        if (a.hasRange() || b.hasRange()) {
            if (a.hasRange()) {
                return 1;
            }
            return -1;
        }
        return 0;
    };

    // usefull to find if the node is a phantom node
    private static final int LEVELS_TO_EXPLORE = 3;

    protected static final PrinterConfiguration prettyPrinterNoCommentsConfiguration = new DefaultPrinterConfiguration().removeOption(new DefaultConfigurationOption(ConfigOption.PRINT_COMMENTS));

    @InternalProperty
    private Range range;

    @InternalProperty
    private TokenRange tokenRange;

    @InternalProperty
    private Node parentNode;

    @InternalProperty
    private ArrayList<Node> childNodes = new ArrayList<>(0);

    @InternalProperty
    private ArrayList<Comment> orphanComments = new ArrayList<>(0);

    @InternalProperty
    private IdentityHashMap<DataKey<?>, Object> data = null;

    @OptionalProperty
    private Comment comment;

    @InternalProperty
    private ArrayList<AstObserver> observers = new ArrayList<>(0);

    @InternalProperty
    private Parsedness parsed = PARSED;

    protected Node(TokenRange tokenRange) {
        setTokenRange(tokenRange);
    }

    protected void customInitialization() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
     * If there is a printer defined in CompilationUnit, returns it
     * else create a new DefaultPrettyPrinter with default parameters
     */
    protected Printer getPrinter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
     * Return the printer initialized with the specified configuration
     */
    protected Printer getPrinter(PrinterConfiguration configuration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Printer createDefaultPrinter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Printer createDefaultPrinter(PrinterConfiguration configuration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
     * returns a default printer configuration
     */
    protected PrinterConfiguration getDefaultPrinterConfiguration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Generated("com.github.javaparser.generator.core.node.PropertyGenerator")
    public Optional<Comment> getComment() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<Range> getRange() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<TokenRange> getTokenRange() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Node setTokenRange(TokenRange tokenRange) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Node setRange(Range range) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Node setComment(final Comment comment) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Node setLineComment(String comment) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Node setBlockComment(String comment) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final String toString(PrinterConfiguration configuration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(final Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<Node> getParentNode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Node> getChildNodes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addOrphanComment(Comment comment) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean removeOrphanComment(Comment comment) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Comment> getOrphanComments() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Comment> getAllContainedComments() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Node setParentNode(Node newParentNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void setAsParentNodeOf(Node childNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @deprecated Use {@link Position#ABSOLUTE_BEGIN_LINE}
     */
    @Deprecated
    public static final int ABSOLUTE_BEGIN_LINE = Position.ABSOLUTE_BEGIN_LINE;

    /**
     * @deprecated Use {@link Position#ABSOLUTE_END_LINE}
     */
    @Deprecated
    public static final int ABSOLUTE_END_LINE = Position.ABSOLUTE_END_LINE;

    public void tryAddImportToParentCompilationUnit(Class<?> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Recursively finds all nodes of a certain type.
     *
     * @param clazz the type of node to find.
     * @deprecated use {@link Node#findAll(Class)} but be aware that findAll also considers the initial node.
     */
    @Deprecated
    public <N extends Node> List<N> getChildNodesByType(Class<N> clazz) {
        List<N> nodes = new ArrayList<>();
        for (Node child : getChildNodes()) {
            if (clazz.isInstance(child)) {
                nodes.add(clazz.cast(child));
            }
            nodes.addAll(child.getChildNodesByType(clazz));
        }
        return nodes;
    }

    /**
     * @deprecated use {@link Node#findAll(Class)} but be aware that findAll also considers the initial node.
     */
    @Deprecated
    public <N extends Node> List<N> getNodesByType(Class<N> clazz) {
        return getChildNodesByType(clazz);
    }

    @SuppressWarnings("unchecked")
    public <M> M getData(final DataKey<M> key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public <M> Optional<M> findData(final DataKey<M> key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Set<DataKey<?>> getDataKeys() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <M> void setData(DataKey<M> key, M object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean containsData(DataKey<?> key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void removeData(DataKey<?> key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean remove() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean replace(Node node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void removeForced() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Node getParentNodeForChildren() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void setAsParentNodeOf(NodeList<? extends Node> list) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <P> void notifyPropertyChange(ObservableProperty property, P oldValue, P newValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void unregister(AstObserver observer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void register(AstObserver observer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void register(AstObserver observer, ObserverRegistrationMode mode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void registerForSubtree(AstObserver observer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isRegistered(AstObserver observer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Generated("com.github.javaparser.generator.core.node.RemoveMethodGenerator")
    public boolean remove(Node node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Generated("com.github.javaparser.generator.core.node.RemoveMethodGenerator")
    public Node removeComment() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Generated("com.github.javaparser.generator.core.node.CloneGenerator")
    public Node clone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Generated("com.github.javaparser.generator.core.node.GetMetaModelGenerator")
    public NodeMetaModel getMetaModel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Parsedness getParsed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Node setParsed(Parsedness parsed) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Generated("com.github.javaparser.generator.core.node.ReplaceMethodGenerator")
    public boolean replace(Node node, Node replacementNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Node findRootNode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<CompilationUnit> findCompilationUnit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LineSeparator getLineEndingStyleOrDefault(LineSeparator defaultLineSeparator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LineSeparator getLineEndingStyle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SymbolResolver getSymbolResolver() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // We need to expose it because we will need to use it to inject the SymbolSolver
    public static final DataKey<SymbolResolver> SYMBOL_RESOLVER_KEY = new DataKey<SymbolResolver>() {
    };

    public static final DataKey<LineSeparator> LINE_SEPARATOR_KEY = new DataKey<LineSeparator>() {
    };

    // We need to expose it because we will need to use it to inject the printer
    public static final DataKey<Printer> PRINTER_KEY = new DataKey<Printer>() {
    };

    protected static final DataKey<Boolean> PHANTOM_KEY = new DataKey<Boolean>() {
    };

    public enum TreeTraversal {

        PREORDER, BREADTHFIRST, POSTORDER, PARENTS, DIRECT_CHILDREN
    }

    private Iterator<Node> treeIterator(TreeTraversal traversal) {
        switch(traversal) {
            case BREADTHFIRST:
                return new BreadthFirstIterator(this);
            case POSTORDER:
                return new PostOrderIterator(this);
            case PREORDER:
                return new PreOrderIterator(this);
            case DIRECT_CHILDREN:
                return new DirectChildrenIterator(this);
            case PARENTS:
                return new ParentsVisitor(this);
            default:
                throw new IllegalArgumentException("Unknown traversal choice.");
        }
    }

    private Iterable<Node> treeIterable(TreeTraversal traversal) {
        return () -> treeIterator(traversal);
    }

    public Stream<Node> stream(TreeTraversal traversal) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Stream<Node> stream() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void walk(TreeTraversal traversal, Consumer<Node> consumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void walk(Consumer<Node> consumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T extends Node> void walk(Class<T> nodeType, Consumer<T> consumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T extends Node> List<T> findAll(Class<T> nodeType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T extends Node> List<T> findAll(Class<T> nodeType, TreeTraversal traversal) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T extends Node> List<T> findAll(Class<T> nodeType, Predicate<T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> Optional<T> findFirst(TreeTraversal traversal, Function<Node, Optional<T>> consumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <N extends Node> Optional<N> findFirst(Class<N> nodeType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <N extends Node> Optional<N> findFirst(Class<N> nodeType, Predicate<N> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
     * Find a node by a range. The search is performed on the current node and its children.
     */
    public Optional<Node> findByRange(Range range) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isAncestorOf(Node descendant) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Performs a breadth-first node traversal starting with a given node.
     *
     * @see <a href="https://en.wikipedia.org/wiki/Breadth-first_search">Breadth-first traversal</a>
     */
    public static class BreadthFirstIterator implements Iterator<Node> {

        private final Queue<Node> queue = new LinkedList<>();

        public BreadthFirstIterator(Node node) {
            queue.add(node);
        }

        @Override
        public boolean hasNext() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Node next() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Performs a simple traversal over all nodes that have the passed node as their parent.
     */
    public static class DirectChildrenIterator implements Iterator<Node> {

        private final Iterator<Node> childrenIterator;

        public DirectChildrenIterator(Node node) {
            childrenIterator = node.getChildNodes().iterator();
        }

        @Override
        public boolean hasNext() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Node next() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Iterates over the parent of the node, then the parent's parent, then the parent's parent's parent, until running
     * out of parents.
     */
    public static class ParentsVisitor implements Iterator<Node> {

        private Node node;

        public ParentsVisitor(Node node) {
            this.node = node;
        }

        @Override
        public boolean hasNext() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Node next() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Performs a pre-order (or depth-first) node traversal starting with a given node.
     *
     * @see <a href="https://en.wikipedia.org/wiki/Pre-order">Pre-order traversal</a>
     */
    public static class PreOrderIterator implements Iterator<Node> {

        private final Stack<Node> stack = new Stack<>();

        public PreOrderIterator(Node node) {
            stack.add(node);
        }

        @Override
        public boolean hasNext() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Node next() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Performs a post-order (or leaves-first) node traversal starting with a given node.
     *
     * @see <a href="https://en.wikipedia.org/wiki/Post-order">Post-order traversal</a>
     */
    public static class PostOrderIterator implements Iterator<Node> {

        private final Stack<Level> stack = new Stack<>();

        public PostOrderIterator(Node root) {
            stack.push(new Level(Collections.singletonList(root)));
        }

        @Override
        public boolean hasNext() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Node next() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private Node getNextAndCleanupStack(Level state) {
            Node result = state.getCurrent();
            state.goToNext();
            cleanupStack(state);
            return result;
        }

        private void cleanupStack(Level state) {
            if (!state.done()) {
                stack.pop();
            }
        }

        private void expand(Level state) {
            List<Node> children = state.getCurrent().getChildNodes();
            if (!children.isEmpty()) {
                stack.push(new Level(children));
            }
            state.setCurrentExpanded();
        }

        /**
         * Represents a level in the traversal stack during the post-order iteration. A level consists of a list of
         * siblings to be traversed, an index indicating the current node, and a flag to indicate if the current node
         * has been expanded, i.e., if its children have been processed.
         */
        private static class Level {

            private final List<Node> nodes;

            private int index = 0;

            private boolean expanded = false;

            public Level(List<Node> nodes) {
                this.nodes = nodes;
            }

            public boolean done() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            public Node getCurrent() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            public void goToNext() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            public void setCurrentExpanded() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            public boolean isCurrentExpanded() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
    }

    /*
     * Returns true if the node has an (optional) scope expression eg. method calls (object.method())
     */
    public boolean hasScope() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
     * A "phantom" node, is a node that is not really an AST node (like the fake type of variable in FieldDeclaration or an UnknownType)
     */
    public boolean isPhantom() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean isPhantom(Node node) {
        if (!node.containsData(PHANTOM_KEY)) {
            boolean res = (node.getParentNode().isPresent() && node.getParentNode().get().hasRange() && node.hasRange() && !node.getParentNode().get().getRange().get().contains(node.getRange().get()) || inPhantomNode(node, LEVELS_TO_EXPLORE));
            node.setData(PHANTOM_KEY, res);
        }
        return node.getData(PHANTOM_KEY);
    }

    /**
     * A node contained in a phantom node is also a phantom node. We limit how many levels up we check just for performance reasons.
     */
    private boolean inPhantomNode(Node node, int levels) {
        return node.getParentNode().isPresent() && (isPhantom(node.getParentNode().get()) || inPhantomNode(node.getParentNode().get(), levels - 1));
    }
}
