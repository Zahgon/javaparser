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

import com.github.javaparser.HasParentNode;
import com.github.javaparser.ast.observer.AstObserver;
import com.github.javaparser.ast.observer.Observable;
import com.github.javaparser.ast.visitor.GenericVisitor;
import com.github.javaparser.ast.visitor.Visitable;
import com.github.javaparser.ast.visitor.VoidVisitor;
import com.github.javaparser.metamodel.InternalProperty;
import java.util.*;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.UnaryOperator;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * A list of nodes.
 * It usually has a parent node.
 * Unlike normal Nodes, this does not mean that it is a child of that parent.
 * Instead, this list will make every node it contains a child of its parent.
 * This way, a NodeList does not create an extra level inside the AST.
 *
 * @param <N> the type of nodes contained.
 */
public class NodeList<N extends Node> implements List<N>, Iterable<N>, HasParentNode<NodeList<N>>, Visitable, Observable {

    @InternalProperty
    private final List<N> innerList = new ArrayList<>(0);

    private Node parentNode;

    private final List<AstObserver> observers = new ArrayList<>();

    public NodeList() {
        parentNode = null;
    }

    public NodeList(Collection<N> n) {
        this.addAll(n);
    }

    @SafeVarargs
    public NodeList(N... n) {
        this.addAll(Arrays.asList(n));
    }

    @Override
    public boolean add(N node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void own(N node) {
        if (node == null) {
            return;
        }
        setAsParentNodeOf(node);
    }

    public boolean remove(Node node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public N removeFirst() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public N removeLast() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SafeVarargs
    public static <X extends Node> NodeList<X> nodeList(X... nodes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <X extends Node> NodeList<X> nodeList(Collection<X> nodes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <X extends Node> NodeList<X> nodeList(NodeList<X> nodes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean contains(N node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public N get(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Iterator<N> iterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public N set(int index, N element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public N remove(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void sort(Comparator<? super N> comparator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addAll(NodeList<N> otherList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void add(int index, N node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NodeList<N> addFirst(N node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NodeList<N> addLast(N node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NodeList<N> addAfter(N node, N afterThisNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NodeList<N> addBefore(N node, N beforeThisNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<N> getFirst() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<N> getLast() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<Node> getParentNode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NodeList<N> setParentNode(Node parentNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Node getParentNodeForChildren() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <R, A> R accept(final GenericVisitor<R, A> v, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <A> void accept(final VoidVisitor<A> v, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void forEach(Consumer<? super N> action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean contains(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object[] toArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> T[] toArray(T[] a) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean remove(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean containsAll(Collection<?> c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean addAll(Collection<? extends N> c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean addAll(int index, Collection<? extends N> c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean removeAll(Collection<?> c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean retainAll(Collection<?> c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void replaceAll(UnaryOperator<N> operator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean removeIf(Predicate<? super N> filter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int indexOf(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int lastIndexOf(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ListIterator<N> listIterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ListIterator<N> listIterator(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Stream<N> parallelStream() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<N> subList(int fromIndex, int toIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Spliterator<N> spliterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void notifyElementAdded(int index, Node nodeAddedOrRemoved) {
        this.observers.forEach(o -> o.listChange(this, AstObserver.ListChangeType.ADDITION, index, nodeAddedOrRemoved));
    }

    private void notifyElementRemoved(int index, Node nodeAddedOrRemoved) {
        this.observers.forEach(o -> o.listChange(this, AstObserver.ListChangeType.REMOVAL, index, nodeAddedOrRemoved));
    }

    private void notifyElementReplaced(int index, Node nodeAddedOrRemoved) {
        this.observers.forEach(o -> o.listReplacement(this, index, this.get(index), nodeAddedOrRemoved));
    }

    @Override
    public void unregister(AstObserver observer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void register(AstObserver observer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isRegistered(AstObserver observer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean replace(N old, N replacement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isNonEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void ifNonEmpty(Consumer<? super NodeList<N>> consumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T extends Node> Collector<T, NodeList<T>, NodeList<T>> toNodeList() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void setAsParentNodeOf(List<? extends Node> childNodes) {
        if (childNodes != null) {
            for (HasParentNode current : childNodes) {
                current.setParentNode(getParentNodeForChildren());
            }
        }
    }

    private void setAsParentNodeOf(Node childNode) {
        if (childNode != null) {
            childNode.setParentNode(getParentNodeForChildren());
        }
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected class NodeListIterator implements ListIterator<N> {

        ListIterator<N> iterator;

        N current = null;

        // initialize pointer to head of the list for iteration
        public NodeListIterator(List<N> list) {
            iterator = list.listIterator();
        }

        public NodeListIterator(List<N> list, int index) {
            iterator = list.listIterator(index);
        }

        @Override
        public boolean hasNext() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public N next() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean hasPrevious() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public N previous() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int nextIndex() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int previousIndex() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void remove() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void set(N n) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void add(N n) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void forEachRemaining(Consumer<? super N> action) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
