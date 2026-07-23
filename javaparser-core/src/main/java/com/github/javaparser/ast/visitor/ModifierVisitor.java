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
package com.github.javaparser.ast.visitor;

import static com.github.javaparser.utils.Utils.removeElementByObjectIdentity;
import static com.github.javaparser.utils.Utils.replaceElementByObjectIdentity;
import com.github.javaparser.ast.*;
import com.github.javaparser.ast.body.*;
import com.github.javaparser.ast.comments.BlockComment;
import com.github.javaparser.ast.comments.Comment;
import com.github.javaparser.ast.comments.LineComment;
import com.github.javaparser.ast.comments.MarkdownComment;
import com.github.javaparser.ast.comments.TraditionalJavadocComment;
import com.github.javaparser.ast.expr.*;
import com.github.javaparser.ast.modules.*;
import com.github.javaparser.ast.stmt.*;
import com.github.javaparser.ast.type.*;
import com.github.javaparser.utils.Pair;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * This visitor can be used to save time when some specific nodes needs
 * to be changed. To do that just extend this class and override the methods
 * from the nodes who needs to be changed, returning the changed node.
 * Returning null will remove the node.
 * <p>
 * If a node is removed that was required in its parent node,
 * the parent node will be removed too.
 *
 * @author Julio Vilmar Gesser
 */
public class ModifierVisitor<A> implements GenericVisitor<Visitable, A> {

    @Override
    public Visitable visit(final AnnotationDeclaration n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final AnnotationMemberDeclaration n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final ArrayAccessExpr n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final ArrayCreationExpr n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final ArrayInitializerExpr n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final AssertStmt n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final AssignExpr n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final BinaryExpr n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final BlockStmt n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final BooleanLiteralExpr n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final BreakStmt n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final CastExpr n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final CatchClause n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final CharLiteralExpr n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final ClassExpr n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final ClassOrInterfaceDeclaration n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final RecordDeclaration n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final ClassOrInterfaceType n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final CompilationUnit n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final ConditionalExpr n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final ConstructorDeclaration n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final CompactConstructorDeclaration n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final ContinueStmt n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final DoStmt n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final DoubleLiteralExpr n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final EmptyStmt n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final EnclosedExpr n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final EnumConstantDeclaration n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final EnumDeclaration n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final ExplicitConstructorInvocationStmt n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final ExpressionStmt n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final FieldAccessExpr n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final FieldDeclaration n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final ForEachStmt n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final ForStmt n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final IfStmt n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final InitializerDeclaration n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final InstanceOfExpr n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final IntegerLiteralExpr n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final TraditionalJavadocComment n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final LabeledStmt n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final LongLiteralExpr n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final MarkerAnnotationExpr n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final MemberValuePair n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final MethodCallExpr n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final MethodDeclaration n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final NameExpr n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final NormalAnnotationExpr n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final NullLiteralExpr n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final ObjectCreationExpr n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final PackageDeclaration n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final Parameter n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final Name n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final PrimitiveType n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final SimpleName n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final ArrayType n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final ArrayCreationLevel n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final IntersectionType n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final UnionType n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final ReturnStmt n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final SingleMemberAnnotationExpr n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final StringLiteralExpr n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final SuperExpr n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final SwitchEntry n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final SwitchStmt n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final SynchronizedStmt n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final ThisExpr n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final ThrowStmt n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final TryStmt n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final LocalClassDeclarationStmt n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final LocalRecordDeclarationStmt n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final TypeParameter n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final UnaryExpr n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final UnknownType n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final VariableDeclarationExpr n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final VariableDeclarator n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final VoidType n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final WhileStmt n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final WildcardType n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final LambdaExpr n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final MethodReferenceExpr n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final TypeExpr n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(NodeList n, A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Node visit(final ImportDeclaration n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final BlockComment n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final LineComment n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private <N extends Node> NodeList<N> modifyList(NodeList<N> list, A arg) {
        return (NodeList<N>) list.accept(this, arg);
    }

    private <N extends Node> NodeList<N> modifyList(Optional<NodeList<N>> list, A arg) {
        return list.map(ns -> modifyList(ns, arg)).orElse(null);
    }

    public Visitable visit(final ModuleDeclaration n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Visitable visit(final ModuleRequiresDirective n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override()
    public Visitable visit(final ModuleExportsDirective n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override()
    public Visitable visit(final ModuleProvidesDirective n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override()
    public Visitable visit(final ModuleUsesDirective n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final ModuleOpensDirective n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final UnparsableStmt n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final ReceiverParameter n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final VarType n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final Modifier n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final SwitchExpr n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final YieldStmt n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final TextBlockLiteralExpr n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final TypePatternExpr n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final RecordPatternExpr n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final MatchAllPatternExpr n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final MarkdownComment n, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
