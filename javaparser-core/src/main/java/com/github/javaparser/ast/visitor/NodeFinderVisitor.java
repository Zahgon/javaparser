/*
 * Copyright (C) 2013-2026 The JavaParser Team.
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
package com.github.javaparser.ast.visitor;

import com.github.javaparser.Range;
import com.github.javaparser.ast.ArrayCreationLevel;
import com.github.javaparser.ast.CompilationUnit;
import com.github.javaparser.ast.ImportDeclaration;
import com.github.javaparser.ast.Modifier;
import com.github.javaparser.ast.Node;
import com.github.javaparser.ast.NodeList;
import com.github.javaparser.ast.PackageDeclaration;
import com.github.javaparser.ast.body.AnnotationDeclaration;
import com.github.javaparser.ast.body.AnnotationMemberDeclaration;
import com.github.javaparser.ast.body.ClassOrInterfaceDeclaration;
import com.github.javaparser.ast.body.CompactConstructorDeclaration;
import com.github.javaparser.ast.body.ConstructorDeclaration;
import com.github.javaparser.ast.body.EnumConstantDeclaration;
import com.github.javaparser.ast.body.EnumDeclaration;
import com.github.javaparser.ast.body.FieldDeclaration;
import com.github.javaparser.ast.body.InitializerDeclaration;
import com.github.javaparser.ast.body.MethodDeclaration;
import com.github.javaparser.ast.body.Parameter;
import com.github.javaparser.ast.body.ReceiverParameter;
import com.github.javaparser.ast.body.RecordDeclaration;
import com.github.javaparser.ast.body.VariableDeclarator;
import com.github.javaparser.ast.comments.BlockComment;
import com.github.javaparser.ast.comments.LineComment;
import com.github.javaparser.ast.comments.TraditionalJavadocComment;
import com.github.javaparser.ast.expr.ArrayAccessExpr;
import com.github.javaparser.ast.expr.ArrayCreationExpr;
import com.github.javaparser.ast.expr.ArrayInitializerExpr;
import com.github.javaparser.ast.expr.AssignExpr;
import com.github.javaparser.ast.expr.BinaryExpr;
import com.github.javaparser.ast.expr.BooleanLiteralExpr;
import com.github.javaparser.ast.expr.CastExpr;
import com.github.javaparser.ast.expr.CharLiteralExpr;
import com.github.javaparser.ast.expr.ClassExpr;
import com.github.javaparser.ast.expr.ConditionalExpr;
import com.github.javaparser.ast.expr.DoubleLiteralExpr;
import com.github.javaparser.ast.expr.EnclosedExpr;
import com.github.javaparser.ast.expr.FieldAccessExpr;
import com.github.javaparser.ast.expr.InstanceOfExpr;
import com.github.javaparser.ast.expr.IntegerLiteralExpr;
import com.github.javaparser.ast.expr.LambdaExpr;
import com.github.javaparser.ast.expr.LongLiteralExpr;
import com.github.javaparser.ast.expr.MarkerAnnotationExpr;
import com.github.javaparser.ast.expr.MemberValuePair;
import com.github.javaparser.ast.expr.MethodCallExpr;
import com.github.javaparser.ast.expr.MethodReferenceExpr;
import com.github.javaparser.ast.expr.Name;
import com.github.javaparser.ast.expr.NameExpr;
import com.github.javaparser.ast.expr.NormalAnnotationExpr;
import com.github.javaparser.ast.expr.NullLiteralExpr;
import com.github.javaparser.ast.expr.ObjectCreationExpr;
import com.github.javaparser.ast.expr.SimpleName;
import com.github.javaparser.ast.expr.SingleMemberAnnotationExpr;
import com.github.javaparser.ast.expr.StringLiteralExpr;
import com.github.javaparser.ast.expr.SuperExpr;
import com.github.javaparser.ast.expr.SwitchExpr;
import com.github.javaparser.ast.expr.TextBlockLiteralExpr;
import com.github.javaparser.ast.expr.ThisExpr;
import com.github.javaparser.ast.expr.TypeExpr;
import com.github.javaparser.ast.expr.TypePatternExpr;
import com.github.javaparser.ast.expr.UnaryExpr;
import com.github.javaparser.ast.expr.VariableDeclarationExpr;
import com.github.javaparser.ast.modules.ModuleDeclaration;
import com.github.javaparser.ast.modules.ModuleExportsDirective;
import com.github.javaparser.ast.modules.ModuleOpensDirective;
import com.github.javaparser.ast.modules.ModuleProvidesDirective;
import com.github.javaparser.ast.modules.ModuleRequiresDirective;
import com.github.javaparser.ast.modules.ModuleUsesDirective;
import com.github.javaparser.ast.stmt.AssertStmt;
import com.github.javaparser.ast.stmt.BlockStmt;
import com.github.javaparser.ast.stmt.BreakStmt;
import com.github.javaparser.ast.stmt.CatchClause;
import com.github.javaparser.ast.stmt.ContinueStmt;
import com.github.javaparser.ast.stmt.DoStmt;
import com.github.javaparser.ast.stmt.EmptyStmt;
import com.github.javaparser.ast.stmt.ExplicitConstructorInvocationStmt;
import com.github.javaparser.ast.stmt.ExpressionStmt;
import com.github.javaparser.ast.stmt.ForEachStmt;
import com.github.javaparser.ast.stmt.ForStmt;
import com.github.javaparser.ast.stmt.IfStmt;
import com.github.javaparser.ast.stmt.LabeledStmt;
import com.github.javaparser.ast.stmt.LocalClassDeclarationStmt;
import com.github.javaparser.ast.stmt.LocalRecordDeclarationStmt;
import com.github.javaparser.ast.stmt.ReturnStmt;
import com.github.javaparser.ast.stmt.SwitchEntry;
import com.github.javaparser.ast.stmt.SwitchStmt;
import com.github.javaparser.ast.stmt.SynchronizedStmt;
import com.github.javaparser.ast.stmt.ThrowStmt;
import com.github.javaparser.ast.stmt.TryStmt;
import com.github.javaparser.ast.stmt.UnparsableStmt;
import com.github.javaparser.ast.stmt.WhileStmt;
import com.github.javaparser.ast.stmt.YieldStmt;
import com.github.javaparser.ast.type.ArrayType;
import com.github.javaparser.ast.type.ClassOrInterfaceType;
import com.github.javaparser.ast.type.IntersectionType;
import com.github.javaparser.ast.type.PrimitiveType;
import com.github.javaparser.ast.type.TypeParameter;
import com.github.javaparser.ast.type.UnionType;
import com.github.javaparser.ast.type.UnknownType;
import com.github.javaparser.ast.type.VarType;
import com.github.javaparser.ast.type.VoidType;
import com.github.javaparser.ast.type.WildcardType;
import java.util.function.BiFunction;

/*
 * A visitor who applies a function (based on a range) on each node of the AST and retains the node selected by the function.
 * An example usage might be to find the node that encompasses a range (the covering node).
 */
public class NodeFinderVisitor extends VoidVisitorAdapter<Range> {

    public static BiFunction<Node, Range, Boolean> fConveringNode = (Node n, Range range) -> {
        return n.hasRange() && n.getRange().get().contains(range);
    };

    private Node selectedNode;

    /*
     * A range-based function that is evaluated on each node of the AST until a node
     * matches the function.
     */
    private static BiFunction<Node, Range, Boolean> fn;

    public NodeFinderVisitor(BiFunction<Node, Range, Boolean> fn) {
        this.fn = fn;
    }

    public Node getSelectedNode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final AnnotationDeclaration n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final AnnotationMemberDeclaration n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final ArrayAccessExpr n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final ArrayCreationExpr n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final ArrayInitializerExpr n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final AssertStmt n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final AssignExpr n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final BinaryExpr n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final BlockStmt n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final BooleanLiteralExpr n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final BreakStmt n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final CastExpr n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final CatchClause n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final CharLiteralExpr n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final ClassExpr n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final ClassOrInterfaceDeclaration n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final ClassOrInterfaceType n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final CompilationUnit n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final ConditionalExpr n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final ConstructorDeclaration n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final ContinueStmt n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final DoStmt n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final DoubleLiteralExpr n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final EmptyStmt n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final EnclosedExpr n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final EnumConstantDeclaration n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final EnumDeclaration n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final ExplicitConstructorInvocationStmt n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final ExpressionStmt n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final FieldAccessExpr n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final FieldDeclaration n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final ForEachStmt n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final ForStmt n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final IfStmt n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final InitializerDeclaration n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final InstanceOfExpr n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final IntegerLiteralExpr n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final TraditionalJavadocComment n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final LabeledStmt n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final LongLiteralExpr n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final MarkerAnnotationExpr n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final MemberValuePair n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final MethodCallExpr n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final MethodDeclaration n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final NameExpr n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final NormalAnnotationExpr n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final NullLiteralExpr n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final ObjectCreationExpr n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final PackageDeclaration n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final Parameter n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final PrimitiveType n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final Name n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final SimpleName n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final ArrayType n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final ArrayCreationLevel n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final IntersectionType n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final UnionType n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final ReturnStmt n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final SingleMemberAnnotationExpr n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final StringLiteralExpr n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final SuperExpr n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final SwitchEntry n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final SwitchStmt n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final SynchronizedStmt n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final ThisExpr n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final ThrowStmt n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final TryStmt n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final LocalClassDeclarationStmt n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final LocalRecordDeclarationStmt n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final TypeParameter n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final UnaryExpr n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final UnknownType n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final VariableDeclarationExpr n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final VariableDeclarator n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final VoidType n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final WhileStmt n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final WildcardType n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final LambdaExpr n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final MethodReferenceExpr n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final TypeExpr n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final ImportDeclaration n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final BlockComment n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final LineComment n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(NodeList n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final ModuleDeclaration n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final ModuleRequiresDirective n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override()
    public void visit(final ModuleExportsDirective n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override()
    public void visit(final ModuleProvidesDirective n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override()
    public void visit(final ModuleUsesDirective n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final ModuleOpensDirective n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final UnparsableStmt n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final ReceiverParameter n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final VarType n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final Modifier n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final SwitchExpr n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final YieldStmt n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final TextBlockLiteralExpr n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final TypePatternExpr n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final RecordDeclaration n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final CompactConstructorDeclaration n, final Range arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
