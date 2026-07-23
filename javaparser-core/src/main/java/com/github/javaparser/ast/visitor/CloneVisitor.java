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
import java.util.Optional;

/**
 * A visitor that clones (copies) a node and all its children.
 */
public class CloneVisitor implements GenericVisitor<Visitable, Object> {

    @Override
    @Generated("com.github.javaparser.generator.core.visitor.CloneVisitorGenerator")
    public Visitable visit(final CompilationUnit n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Generated("com.github.javaparser.generator.core.visitor.CloneVisitorGenerator")
    public Visitable visit(final PackageDeclaration n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final TypeParameter n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final LineComment n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final BlockComment n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final ClassOrInterfaceDeclaration n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final EnumDeclaration n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final EnumConstantDeclaration n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final AnnotationDeclaration n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final AnnotationMemberDeclaration n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final FieldDeclaration n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final VariableDeclarator n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final ConstructorDeclaration n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final MethodDeclaration n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final Parameter n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final InitializerDeclaration n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final TraditionalJavadocComment n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final ClassOrInterfaceType n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final PrimitiveType n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final ArrayType n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final ArrayCreationLevel n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final IntersectionType n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final UnionType n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final VoidType n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final WildcardType n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final UnknownType n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final ArrayAccessExpr n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final ArrayCreationExpr n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final ArrayInitializerExpr n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final AssignExpr n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final BinaryExpr n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final CastExpr n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final ClassExpr n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final ConditionalExpr n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final EnclosedExpr n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final FieldAccessExpr n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final InstanceOfExpr n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final StringLiteralExpr n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final IntegerLiteralExpr n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final LongLiteralExpr n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final CharLiteralExpr n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final DoubleLiteralExpr n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final BooleanLiteralExpr n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final NullLiteralExpr n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final MethodCallExpr n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final NameExpr n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final ObjectCreationExpr n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final Name n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final SimpleName n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final ThisExpr n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final SuperExpr n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final UnaryExpr n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final VariableDeclarationExpr n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final MarkerAnnotationExpr n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final SingleMemberAnnotationExpr n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final NormalAnnotationExpr n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final MemberValuePair n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final ExplicitConstructorInvocationStmt n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final LocalClassDeclarationStmt n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final LocalRecordDeclarationStmt n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final AssertStmt n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final BlockStmt n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final LabeledStmt n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final EmptyStmt n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final ExpressionStmt n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final SwitchStmt n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final SwitchEntry n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final BreakStmt n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final ReturnStmt n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final IfStmt n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final WhileStmt n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final ContinueStmt n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final DoStmt n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final ForEachStmt n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final ForStmt n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final ThrowStmt n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final SynchronizedStmt n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final TryStmt n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final CatchClause n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final LambdaExpr n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final MethodReferenceExpr n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final TypeExpr n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(NodeList n, Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Node visit(final ImportDeclaration n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final ModuleDeclaration n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final ModuleRequiresDirective n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    protected <T extends Node> T cloneNode(Optional<T> node, Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    protected <T extends Node> T cloneNode(T node, Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private <N extends Node> NodeList<N> cloneList(NodeList<N> list, Object arg) {
        if (list == null) {
            return null;
        }
        return (NodeList<N>) list.accept(this, arg);
    }

    @Override
    public Visitable visit(final ModuleExportsDirective n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final ModuleProvidesDirective n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final ModuleUsesDirective n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final ModuleOpensDirective n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final UnparsableStmt n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final ReceiverParameter n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final VarType n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final Modifier n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final SwitchExpr n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void copyData(Node source, Node destination) {
        for (DataKey dataKey : source.getDataKeys()) {
            destination.setData(dataKey, source.getData(dataKey));
        }
    }

    @Override
    public Visitable visit(final YieldStmt n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final TextBlockLiteralExpr n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final TypePatternExpr n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final RecordDeclaration n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final CompactConstructorDeclaration n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final RecordPatternExpr n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final MatchAllPatternExpr n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Visitable visit(final MarkdownComment n, final Object arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
