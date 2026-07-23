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

import com.github.javaparser.resolution.types.ResolvedReferenceType;
import com.github.javaparser.resolution.types.ResolvedType;
import java.util.List;
import java.util.Optional;

/**
 * Declaration of a type parameter.
 * For example:
 * <p>
 * class A&lt;E extends String&gt;{}
 * </p>
 * <p>
 * In this case <b>E</b> would be a type parameter.
 *
 * @author Federico Tomassetti
 */
public interface ResolvedTypeParameterDeclaration extends ResolvedTypeDeclaration {

    static ResolvedTypeParameterDeclaration onType(final String name, String classQName, List<Bound> bounds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Name of the type parameter.
     */
    @Override
    String getName();

    default boolean declaredOnType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean declaredOnMethod() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean declaredOnConstructor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default String getPackageName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default String getClassName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default String getQualifiedName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The qualified name of the container.
     */
    String getContainerQualifiedName();

    /**
     * The ID of the container. See TypeContainer.getId
     */
    String getContainerId();

    /**
     * The TypeParametrizable of the container. Can be either a ReferenceTypeDeclaration or a MethodLikeDeclaration
     */
    ResolvedTypeParametrizable getContainer();

    /**
     * The bounds specified for the type parameter.
     * For example:
     * "extends A" or "super B"
     */
    List<Bound> getBounds();

    default boolean hasBound() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean hasLowerBound() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean hasUpperBound() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ResolvedType getLowerBound() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ResolvedType getUpperBound() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default ResolvedTypeParameterDeclaration asTypeParameter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default boolean isTypeParameter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean isBounded() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean isUnbounded() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
     * Return an Object ResolvedType
     */
    ResolvedReferenceType object();

    /**
     * A Bound on a Type Parameter.
     */
    class Bound {

        private boolean extendsBound;

        private ResolvedType type;

        private Bound(boolean extendsBound, ResolvedType type) {
            this.extendsBound = extendsBound;
            this.type = type;
        }

        public static Bound extendsBound(ResolvedType type) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static Bound superBound(ResolvedType type) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public ResolvedType getType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean isExtends() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean isSuper() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String toString() {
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
    }
}
