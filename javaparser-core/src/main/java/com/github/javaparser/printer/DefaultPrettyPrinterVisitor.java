/*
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
package com.github.javaparser.printer;

import static com.github.javaparser.ast.Node.Parsedness.UNPARSABLE;
import static com.github.javaparser.utils.PositionUtils.sortByBeginPosition;
import static com.github.javaparser.utils.Utils.*;
import static java.util.stream.Collectors.joining;
import com.github.javaparser.ast.*;
import com.github.javaparser.ast.body.*;
import com.github.javaparser.ast.comments.*;
import com.github.javaparser.ast.expr.*;
import com.github.javaparser.ast.modules.*;
import com.github.javaparser.ast.nodeTypes.NodeWithTraversableScope;
import com.github.javaparser.ast.nodeTypes.NodeWithTypeArguments;
import com.github.javaparser.ast.nodeTypes.NodeWithVariables;
import com.github.javaparser.ast.nodeTypes.SwitchNode;
import com.github.javaparser.ast.stmt.*;
import com.github.javaparser.ast.type.*;
import com.github.javaparser.ast.visitor.Visitable;
import com.github.javaparser.ast.visitor.VoidVisitor;
import com.github.javaparser.printer.configuration.ConfigurationOption;
import com.github.javaparser.printer.configuration.DefaultConfigurationOption;
import com.github.javaparser.printer.configuration.DefaultPrinterConfiguration.ConfigOption;
import com.github.javaparser.printer.configuration.ImportOrderingStrategy;
import com.github.javaparser.printer.configuration.PrinterConfiguration;
import com.github.javaparser.printer.configuration.imports.DefaultImportOrderingStrategy;
import java.util.*;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;

/**
 * Outputs the AST as formatted Java source code.
 */
public class DefaultPrettyPrinterVisitor implements VoidVisitor<Void> {

    private static Pattern RTRIM = Pattern.compile("\\s+$");

    /**
     * The printer configuration.
     */
    protected final PrinterConfiguration configuration;

    /**
     * Object for outputting source code.
     */
    protected final SourcePrinter printer;

    public DefaultPrettyPrinterVisitor(PrinterConfiguration configuration) {
        this(configuration, new SourcePrinter(configuration));
    }

    public DefaultPrettyPrinterVisitor(PrinterConfiguration configuration, SourcePrinter printer) {
        this.configuration = configuration;
        this.printer = printer;
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void printModifiers(final NodeList<Modifier> modifiers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void printMembers(final NodeList<BodyDeclaration<?>> members, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void printCompactClassMembers(final NodeList<BodyDeclaration<?>> members, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void printMemberAnnotations(final NodeList<AnnotationExpr> annotations, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void printAnnotations(final NodeList<AnnotationExpr> annotations, boolean prefixWithASpace, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void printTypeArgs(final NodeWithTypeArguments<?> nodeWithTypeArguments, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void printTypeParameters(final NodeList<TypeParameter> args, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected <T extends Expression> void printArguments(final NodeList<T> args, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void printPrePostFixOptionalList(final NodeList<? extends Visitable> args, final Void arg, String prefix, String separator, String postfix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void printPrePostFixRequiredList(final NodeList<? extends Visitable> args, final Void arg, String prefix, String separator, String postfix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void printComment(final Optional<Comment> comment, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final CompilationUnit n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final PackageDeclaration n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final NameExpr n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final Name n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(SimpleName n, Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final ClassOrInterfaceDeclaration n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(RecordDeclaration n, Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final TraditionalJavadocComment n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final ClassOrInterfaceType n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final TypeParameter n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final PrimitiveType n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final ArrayType n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final ArrayCreationLevel n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final IntersectionType n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final UnionType n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final WildcardType n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final UnknownType n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final FieldDeclaration n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final VariableDeclarator n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final ArrayInitializerExpr n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Should the given array initializer expression be output on multiple lines,
     * as an array of annotations?
     * @return true iff the {@code INDENT_PRINT_ARRAYS_OF_ANNOTATIONS} is set
     * and the array consists of {@code AnnotationExpr} entries.
     */
    private boolean doPrintAsArrayOfAnnotations(final ArrayInitializerExpr n) {
        return getOption(ConfigOption.INDENT_PRINT_ARRAYS_OF_ANNOTATIONS).isPresent() && n.getValues().stream().allMatch(s -> s instanceof AnnotationExpr);
    }

    @Override
    public void visit(final VoidType n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final VarType n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(Modifier n, Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final ArrayAccessExpr n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final ArrayCreationExpr n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final AssignExpr n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final BinaryExpr n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final CastExpr n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final ClassExpr n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final ConditionalExpr n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final EnclosedExpr n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final FieldAccessExpr n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final InstanceOfExpr n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final TypePatternExpr n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final RecordPatternExpr n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final MatchAllPatternExpr n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final CharLiteralExpr n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final DoubleLiteralExpr n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final IntegerLiteralExpr n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final LongLiteralExpr n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final StringLiteralExpr n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final TextBlockLiteralExpr n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final BooleanLiteralExpr n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final NullLiteralExpr n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final ThisExpr n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final SuperExpr n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final MethodCallExpr n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final ObjectCreationExpr n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final UnaryExpr n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final ConstructorDeclaration n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final CompactConstructorDeclaration n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final MethodDeclaration n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final Parameter n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final ReceiverParameter n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final ExplicitConstructorInvocationStmt n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final VariableDeclarationExpr n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final LocalClassDeclarationStmt n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final LocalRecordDeclarationStmt n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final AssertStmt n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final BlockStmt n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final LabeledStmt n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final EmptyStmt n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final ExpressionStmt n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final SwitchStmt n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(SwitchExpr n, Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void printSwitchNode(SwitchNode n, Void arg) {
        printComment(n.getComment(), arg);
        printer.print("switch(");
        n.getSelector().accept(this, arg);
        printer.println(") {");
        if (n.getEntries() != null) {
            indentIf(getOption(ConfigOption.INDENT_CASE_IN_SWITCH).isPresent());
            for (final SwitchEntry e : n.getEntries()) {
                e.accept(this, arg);
            }
            unindentIf(getOption(ConfigOption.INDENT_CASE_IN_SWITCH).isPresent());
        }
        printer.print("}");
    }

    @Override
    public void visit(final SwitchEntry n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final BreakStmt n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final YieldStmt n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final ReturnStmt n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final EnumDeclaration n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final EnumConstantDeclaration n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final InitializerDeclaration n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final IfStmt n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final WhileStmt n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final ContinueStmt n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final DoStmt n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final ForEachStmt n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final ForStmt n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final ThrowStmt n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final SynchronizedStmt n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final TryStmt n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final CatchClause n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final AnnotationDeclaration n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final AnnotationMemberDeclaration n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final MarkerAnnotationExpr n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final SingleMemberAnnotationExpr n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final NormalAnnotationExpr n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final MemberValuePair n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final LineComment n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final BlockComment n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final MarkdownComment n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(LambdaExpr n, Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(MethodReferenceExpr n, Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(TypeExpr n, Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(NodeList n, Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final ImportDeclaration n, final Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(ModuleDeclaration n, Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(ModuleRequiresDirective n, Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(ModuleExportsDirective n, Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(ModuleProvidesDirective n, Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(ModuleUsesDirective n, Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(ModuleOpensDirective n, Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(UnparsableStmt n, Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void printImports(NodeList<ImportDeclaration> imports, Void arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void printOrphanCommentsBeforeThisChildNode(final Node node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void printOrphanCommentsEnding(final Node node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Conditionally increase indent.
     */
    private void indentIf(boolean expr) {
        if (expr)
            printer.indent();
    }

    /**
     * Conditionally decrease indent.
     */
    private void unindentIf(boolean expr) {
        if (expr)
            printer.unindent();
    }

    protected Optional<ConfigurationOption> getOption(ConfigOption cOption) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
