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
package com.github.javaparser.ast.nodeTypes;

import static com.github.javaparser.StaticJavaParser.parseType;
import static com.github.javaparser.ast.Modifier.Keyword;
import static com.github.javaparser.ast.Modifier.Keyword.*;
import static com.github.javaparser.ast.Modifier.createModifierList;
import static java.util.Collections.unmodifiableList;
import static java.util.stream.Collectors.toList;
import com.github.javaparser.ast.Modifier;
import com.github.javaparser.ast.Node;
import com.github.javaparser.ast.NodeList;
import com.github.javaparser.ast.body.*;
import com.github.javaparser.ast.expr.Expression;
import com.github.javaparser.ast.stmt.BlockStmt;
import com.github.javaparser.ast.type.Type;
import com.github.javaparser.ast.type.VoidType;
import java.util.List;
import java.util.Optional;

/**
 * A node having members.
 * <p>
 * The main reason for this interface is to permit users to manipulate homogeneously all nodes with a getMembers
 * method.
 */
public interface NodeWithMembers<N extends Node> extends NodeWithSimpleName<N> {

    /**
     * @return all members inside the braces of this node,
     * like fields, methods, nested types, etc.
     */
    NodeList<BodyDeclaration<?>> getMembers();

    void tryAddImportToParentCompilationUnit(Class<?> clazz);

    default BodyDeclaration<?> getMember(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    default N setMember(int i, BodyDeclaration<?> member) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    default N addMember(BodyDeclaration<?> member) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    N setMembers(NodeList<BodyDeclaration<?>> members);

    default FieldDeclaration addField(Class<?> typeClass, String name, Modifier.Keyword... modifiers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default FieldDeclaration addField(String type, String name, Modifier.Keyword... modifiers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default FieldDeclaration addField(Type type, String name, Modifier.Keyword... modifiers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default FieldDeclaration addFieldWithInitializer(Class<?> typeClass, String name, Expression initializer, Modifier.Keyword... modifiers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default FieldDeclaration addFieldWithInitializer(String type, String name, Expression initializer, Modifier.Keyword... modifiers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default FieldDeclaration addFieldWithInitializer(Type type, String name, Expression initializer, Modifier.Keyword... modifiers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default FieldDeclaration addPrivateField(Class<?> typeClass, String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default FieldDeclaration addPrivateField(String type, String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default FieldDeclaration addPrivateField(Type type, String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default FieldDeclaration addPublicField(Class<?> typeClass, String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default FieldDeclaration addPublicField(String type, String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default FieldDeclaration addPublicField(Type type, String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default FieldDeclaration addProtectedField(Class<?> typeClass, String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default FieldDeclaration addProtectedField(String type, String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default FieldDeclaration addProtectedField(Type type, String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default MethodDeclaration addMethod(String methodName, Keyword... modifiers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ConstructorDeclaration addConstructor(Modifier.Keyword... modifiers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default BlockStmt addInitializer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default BlockStmt addStaticInitializer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default List<MethodDeclaration> getMethodsByName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default List<MethodDeclaration> getMethods() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default List<MethodDeclaration> getMethodsByParameterTypes(String... paramTypes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default List<MethodDeclaration> getMethodsBySignature(String name, String... paramTypes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default List<MethodDeclaration> getMethodsByParameterTypes(Class<?>... paramTypes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default List<ConstructorDeclaration> getConstructors() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Optional<ConstructorDeclaration> getDefaultConstructor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Optional<ConstructorDeclaration> getConstructorByParameterTypes(String... paramTypes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Optional<ConstructorDeclaration> getConstructorByParameterTypes(Class<?>... paramTypes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Optional<FieldDeclaration> getFieldByName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default List<FieldDeclaration> getFields() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
