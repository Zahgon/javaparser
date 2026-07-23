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
package com.github.javaparser.printer.lexicalpreservation;

import com.github.javaparser.TokenTypes;
import com.github.javaparser.ast.type.PrimitiveType;
import com.github.javaparser.printer.concretesyntaxmodel.CsmElement;
import com.github.javaparser.printer.concretesyntaxmodel.CsmIndent;
import com.github.javaparser.printer.concretesyntaxmodel.CsmToken;
import com.github.javaparser.printer.concretesyntaxmodel.CsmUnindent;

public class Kept implements DifferenceElement {

    private final CsmElement element;

    Kept(CsmElement element) {
        this.element = element;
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

    @Override
    public CsmElement getElement() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getTokenType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isAdded() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isRemoved() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isKept() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isIndent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isUnindent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isToken() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isPrimitiveType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isWhiteSpace() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isWhiteSpaceOrComment() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isNewLine() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
