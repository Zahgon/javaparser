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

import com.github.javaparser.JavaToken;
import com.github.javaparser.JavaToken.Kind;
import com.github.javaparser.Range;
import com.github.javaparser.ast.Node;
import java.util.Optional;

public class TokenTextElement extends TextElement {

    private final JavaToken token;

    TokenTextElement(JavaToken token) {
        this.token = token;
    }

    TokenTextElement(int tokenKind, String text) {
        this(new JavaToken(tokenKind, text));
    }

    TokenTextElement(int tokenKind) {
        this(new JavaToken(tokenKind));
    }

    @Override
    public String expand() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Visible for testing
    public String getText() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getTokenKind() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JavaToken getToken() {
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
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    boolean isToken(int tokenKind) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    boolean isNode(Node node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isWhiteSpace() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isSpaceOrTab() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isComment() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isSeparator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isNewline() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isChildOfClass(Class<? extends Node> nodeClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isIdentifier() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isKeyword() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isLiteral() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isPrimitive() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    Optional<Range> getRange() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void accept(LexicalPreservingVisitor visitor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
