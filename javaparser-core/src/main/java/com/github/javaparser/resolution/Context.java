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

import com.github.javaparser.ast.Node;
import com.github.javaparser.ast.body.Parameter;
import com.github.javaparser.ast.body.VariableDeclarator;
import com.github.javaparser.ast.expr.TypePatternExpr;
import com.github.javaparser.quality.Nullable;
import com.github.javaparser.resolution.declarations.*;
import com.github.javaparser.resolution.model.SymbolReference;
import com.github.javaparser.resolution.model.Value;
import com.github.javaparser.resolution.types.ResolvedType;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

/**
 * Context is very similar to scope.
 * In the context we look for solving symbols.
 *
 * @author Federico Tomassetti
 */
public interface Context {

    /**
     * Returns the node wrapped in the context
     */
    <N extends Node> N getWrappedNode();

    /**
     * @return The parent context, if there is one. For example, a method exists within a compilation unit.
     */
    Optional<Context> getParent();

    /* Type resolution */
    default Optional<ResolvedType> solveGenericType(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Optional<ResolvedType> solveGenericTypeInParentContext(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Default to being unable to solve any reference in this context, delegating solving to the parent context.
     * Contexts which exist as the "parent" of a resolvable type will override this method.
     * For example, a compilation unit can contain classes. A class declaration can also contain types (e.g. a subclass).
     *
     * @param name For example, solving {@code List} or {@code java.util.List}.
     * @return The declaration associated with the given type name.
     *
     * @deprecated Consider using method {@link #solveType(String, List)} that also consider the type arguments.
     *             If you want to keep to use the new function, but keep the same behavior consider passing type
     *             arguments as {@code null}.
     */
    @Deprecated
    default SymbolReference<ResolvedTypeDeclaration> solveType(String name) {
        return solveType(name, null);
    }

    default SymbolReference<ResolvedTypeDeclaration> solveType(String name, @Nullable List<ResolvedType> typeArguments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Solve a name in the parent context.
     *
     * @param name The name to be solved.
     *
     * @return The declaration associated with the given type name.
     *
     * @deprecated Consider using method {@link #solveTypeInParentContext(String, List)} that also consider the type arguments.
     *             If you want to keep to use the new function, but keep the same behavior consider passing type
     *             arguments as {@code null}.
     */
    @Deprecated
    default SymbolReference<ResolvedTypeDeclaration> solveTypeInParentContext(String name) {
        return solveTypeInParentContext(name, null);
    }

    default SymbolReference<ResolvedTypeDeclaration> solveTypeInParentContext(String name, @Nullable List<ResolvedType> typeArguments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /* Symbol resolution */
    default SymbolReference<? extends ResolvedValueDeclaration> solveSymbol(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default SymbolReference<? extends ResolvedValueDeclaration> solveSymbolInParentContext(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Optional<Value> solveSymbolAsValue(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Optional<Value> solveSymbolAsValueInParentContext(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default List<ResolvedFieldDeclaration> fieldsExposedToChild(Node child) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default List<VariableDeclarator> localVariablesExposedToChild(Node child) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default List<Parameter> parametersExposedToChild(Node child) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default List<TypePatternExpr> typePatternExprsExposedToChild(Node child) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default List<TypePatternExpr> typePatternExprsExposedFromChildren() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default List<TypePatternExpr> negatedTypePatternExprsExposedFromChildren() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Optional<VariableDeclarator> localVariableDeclarationInScope(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Optional<Parameter> parameterDeclarationInScope(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Optional<TypePatternExpr> typePatternExprInScope(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Optional<ResolvedFieldDeclaration> fieldDeclarationInScope(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /* Constructor resolution */
    default SymbolReference<ResolvedConstructorDeclaration> solveConstructor(List<ResolvedType> argumentsTypes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /* Methods resolution */
    default SymbolReference<ResolvedMethodDeclaration> solveMethod(String name, List<ResolvedType> argumentsTypes, boolean staticOnly) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default SymbolReference<ResolvedMethodDeclaration> solveMethodInParentContext(String name, List<ResolvedType> argumentsTypes, boolean staticOnly) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Similar to solveMethod but we return a MethodUsage.
     * A MethodUsage corresponds to a MethodDeclaration plus the resolved type variables.
     */
    Optional<MethodUsage> solveMethodAsUsage(String name, List<ResolvedType> argumentsTypes);
}
