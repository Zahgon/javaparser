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
package com.github.javaparser.resolution.types;

import com.github.javaparser.resolution.Context;
import com.github.javaparser.resolution.declarations.ResolvedTypeParameterDeclaration;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * <p>A resolved type. </p>
 * <ul>
 *     <li>
 *         It could be a primitive type or a reference type (enum, class, interface).
 *         In the latter case, it could take type typeParametersValues (other {@code TypeUsages}).</p>
 *     </li>
 *     <li>
 *         It could also be a {@code TypeVariable}, like in: {@code class A<B> {} } where {@code B} is a {@code TypeVariable}.
 *     </li>
 *     <li>
 *         It could also be {@code Wildcard} Type, possibly with constraints.
 *     </li>
 *     <li>
 *         It could also be a {@code TypeVariable}, like in: {@code class A<B> {}}.
 *     </li>
 * </ul>
 *
 * @author Federico Tomassetti
 */
public interface ResolvedType {

    // /
    // / Relation with other types
    // /
    default boolean isArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default int arrayLevel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean isPrimitive() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean isNull() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean isUnionType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean isReference() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean isConstraint() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean isReferenceType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean isVoid() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean isTypeVariable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean isWildcard() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean isInferenceVariable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // /
    // / Downcasting
    // /
    default ResolvedArrayType asArrayType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ResolvedReferenceType asReferenceType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ResolvedTypeParameterDeclaration asTypeParameter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ResolvedTypeVariable asTypeVariable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ResolvedPrimitiveType asPrimitive() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ResolvedWildcard asWildcard() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ResolvedLambdaConstraintType asConstraintType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ResolvedUnionType asUnionType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // /
    // / Naming
    // /
    String describe();

    // /
    // / TypeParameters
    // /
    default ResolvedType replaceTypeVariables(ResolvedTypeParameterDeclaration tp, ResolvedType replaced, Map<ResolvedTypeParameterDeclaration, ResolvedType> inferredTypes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ResolvedType replaceTypeVariables(ResolvedTypeParameterDeclaration tp, ResolvedType replaced) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean mention(List<ResolvedTypeParameterDeclaration> typeParameters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // /
    // / Assignability
    // /
    /**
     * This method checks if ThisType t = new OtherType() would compile.
     */
    boolean isAssignableBy(ResolvedType other);

    /*
     * Returns true if the ResolvedType is a numeric
     */
    default boolean isNumericType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // /
    // / Erasure
    // /
    // Type erasure is a mapping from types (possibly including parameterized types and type variables) to types (that
    // / are never parameterized types or type variables). We write |T| for the erasure of type T. The erasure mapping
    // / is defined as follows:
    //
    // The erasure of a parameterized type (§4.5) G<T1,...,Tn> is |G|.
    //
    // The erasure of a nested type T.C is |T|.C.
    //
    // The erasure of an array type T[] is |T|[].
    //
    // The erasure of a type variable (§4.4) is the erasure of its leftmost bound.
    //
    // The erasure of every other type is the type itself.
    default ResolvedType erasure() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
     * Returns the resolved type for a type variable or the bounded resolved type or the type itself.
     */
    default ResolvedType solveGenericTypes(Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default String toDescriptor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
