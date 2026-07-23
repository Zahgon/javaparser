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
package com.github.javaparser.resolution.model.typesystem;

import com.github.javaparser.resolution.declarations.ResolvedTypeParameterDeclaration;
import com.github.javaparser.resolution.types.*;
import java.util.Map;
import java.util.function.Function;

public class LazyType implements ResolvedType {

    private ResolvedType concrete;

    private Function<Void, ResolvedType> provider;

    public LazyType(Function<Void, ResolvedType> provider) {
        this.provider = provider;
    }

    public ResolvedType getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int arrayLevel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isPrimitive() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isNull() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isReference() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isReferenceType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isVoid() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isTypeVariable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isWildcard() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ResolvedArrayType asArrayType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ResolvedReferenceType asReferenceType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ResolvedTypeParameterDeclaration asTypeParameter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ResolvedTypeVariable asTypeVariable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ResolvedPrimitiveType asPrimitive() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ResolvedWildcard asWildcard() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String describe() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ResolvedType replaceTypeVariables(ResolvedTypeParameterDeclaration tp, ResolvedType replaced, Map<ResolvedTypeParameterDeclaration, ResolvedType> inferredTypes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ResolvedType replaceTypeVariables(ResolvedTypeParameterDeclaration tp, ResolvedType replaced) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isAssignableBy(ResolvedType other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
