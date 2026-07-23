/*
 * Copyright (C) 2015-2016 Federico Tomassetti
 * Copyright (C) 2017-2026 The JavaParser Team.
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
package com.github.javaparser.resolution;

import com.github.javaparser.ast.CompilationUnit;
import com.github.javaparser.ast.Node;
import com.github.javaparser.ast.body.*;
import com.github.javaparser.ast.expr.MethodCallExpr;
import com.github.javaparser.ast.expr.NameExpr;
import com.github.javaparser.ast.expr.SimpleName;
import com.github.javaparser.ast.stmt.ReturnStmt;
import com.github.javaparser.ast.stmt.SwitchStmt;
import java.util.Optional;
import java.util.function.Predicate;

/**
 * This class can be used to easily retrieve nodes from a JavaParser AST.
 *
 * Note that methods with the prefix `demand` indicate that if the search value is not found, an exception will be thrown.
 *
 * @author Federico Tomassetti
 */
public final class Navigator {

    private Navigator() {
        // prevent instantiation
    }

    public static ClassOrInterfaceDeclaration demandClass(CompilationUnit cu, String qualifiedName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClassOrInterfaceDeclaration demandClassOrInterface(CompilationUnit compilationUnit, String qualifiedName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ConstructorDeclaration demandConstructor(TypeDeclaration<?> td, int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static EnumDeclaration demandEnum(CompilationUnit cu, String qualifiedName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static VariableDeclarator demandField(ClassOrInterfaceDeclaration cd, String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClassOrInterfaceDeclaration demandInterface(CompilationUnit cu, String qualifiedName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static MethodDeclaration demandMethod(TypeDeclaration<?> cd, String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <N extends Node> N demandNodeOfGivenClass(Node node, Class<N> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Node demandParentNode(Node node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Node demandParentNode(Node node, Predicate<Node> isAcceptedParentNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ReturnStmt demandReturnStmt(MethodDeclaration method) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SwitchStmt demandSwitch(Node node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Optional<VariableDeclarator> demandVariableDeclaration(Node node, String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Optional<MethodCallExpr> findMethodCall(Node node, String methodName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Optional<NameExpr> findNameExpression(Node node, String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @deprecated Use {@link #demandNodeOfGivenClass(Node, Class)}
     */
    @Deprecated
    public static <N extends Node> N findNodeOfGivenClass(Node node, Class<N> clazz) {
        return demandNodeOfGivenClass(node, clazz);
    }

    /**
     * @deprecated Use {@link #demandReturnStmt(MethodDeclaration)}
     */
    @Deprecated
    public static ReturnStmt findReturnStmt(MethodDeclaration method) {
        return demandReturnStmt(method);
    }

    public static Optional<SimpleName> findSimpleName(Node node, String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @deprecated Use {@link #demandSwitch(Node)}
     */
    @Deprecated
    public static SwitchStmt findSwitch(Node node) {
        return demandSwitch(node);
    }

    private static Optional<SwitchStmt> findSwitchHelper(Node node) {
        if (node instanceof SwitchStmt) {
            return Optional.of((SwitchStmt) node);
        }
        return node.findFirst(SwitchStmt.class);
    }

    public static Optional<TypeDeclaration<?>> findType(CompilationUnit cu, String qualifiedName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Optional<TypeDeclaration<?>> findType(TypeDeclaration<?> td, String qualifiedName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static String getInnerTypeName(String qualifiedName) {
        if (qualifiedName.contains(".")) {
            return qualifiedName.split("\\.", 2)[1];
        }
        return "";
    }

    private static String getOuterTypeName(String qualifiedName) {
        return qualifiedName.split("\\.", 2)[0];
    }

    /**
     * @deprecated Use {@link #demandParentNode(Node)}
     */
    @Deprecated
    public static Node requireParentNode(Node node) {
        return demandParentNode(node);
    }
}
