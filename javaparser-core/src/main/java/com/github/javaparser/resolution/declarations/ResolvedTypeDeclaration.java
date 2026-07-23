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

import com.github.javaparser.resolution.UnsolvedSymbolException;
import java.util.Optional;
import java.util.Set;

/**
 * A declaration of a type. It could be a primitive type, an enum, a class, an interface
 * or a type variable.
 * It cannot be an annotation or an array.
 *
 * @author Federico Tomassetti
 */
public interface ResolvedTypeDeclaration extends ResolvedDeclaration {

    // /
    // / Containment
    // /
    default Set<ResolvedReferenceTypeDeclaration> internalTypes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ResolvedReferenceTypeDeclaration getInternalType(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean hasInternalType(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get the ReferenceTypeDeclaration enclosing this declaration.
     */
    Optional<ResolvedReferenceTypeDeclaration> containerType();

    // /
    // / Misc
    // /
    default boolean isClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean isInterface() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean isEnum() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean isRecord() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean isAnnotation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean isReferenceType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean isTypeParameter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default boolean isType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean isAnonymousClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default ResolvedTypeDeclaration asType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ResolvedClassDeclaration asClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ResolvedInterfaceDeclaration asInterface() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ResolvedEnumDeclaration asEnum() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ResolvedRecordDeclaration asRecord() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ResolvedAnnotationDeclaration asAnnotation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ResolvedTypeParameterDeclaration asTypeParameter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ResolvedReferenceTypeDeclaration asReferenceType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The package name of the type.
     */
    String getPackageName();

    /**
     * The class(es) wrapping this type.
     */
    String getClassName();

    /**
     * The fully qualified name of the type declared.
     */
    String getQualifiedName();

    default String getId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
