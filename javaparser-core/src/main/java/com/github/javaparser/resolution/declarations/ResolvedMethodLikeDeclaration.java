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
package com.github.javaparser.resolution.declarations;

import com.github.javaparser.resolution.types.ResolvedType;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

/**
 * This is a common interface for MethodDeclaration and ConstructorDeclaration.
 *
 * @author Federico Tomassetti
 */
public interface ResolvedMethodLikeDeclaration extends ResolvedDeclaration, ResolvedTypeParametrizable, HasAccessSpecifier {

    default String getPackageName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default String getClassName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default String getQualifiedName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default String getSignature() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default String getQualifiedSignature() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The type in which the method is declared.
     */
    ResolvedReferenceTypeDeclaration declaringType();

    /**
     * Number of params.
     */
    int getNumberOfParams();

    /**
     * Get the ParameterDeclaration at the corresponding position or throw IllegalArgumentException.
     */
    ResolvedParameterDeclaration getParam(int i);

    default ResolvedParameterDeclaration getLastParam() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
     * Returns the list of formal parameter types
     */
    default List<ResolvedType> formalParameterTypes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean hasVariadicParameter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default Optional<ResolvedTypeParameterDeclaration> findTypeParameter(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Number of exceptions listed in the throws clause.
     */
    int getNumberOfSpecifiedExceptions();

    /**
     * Type of the corresponding entry in the throws clause.
     *
     * @throws IllegalArgumentException if the index is negative or it is equal or greater than the value returned by
     *                                  getNumberOfSpecifiedExceptions
     * @throws UnsupportedOperationException for those types of methods of constructor that do not declare exceptions
     */
    ResolvedType getSpecifiedException(int index);

    default List<ResolvedType> getSpecifiedExceptions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
