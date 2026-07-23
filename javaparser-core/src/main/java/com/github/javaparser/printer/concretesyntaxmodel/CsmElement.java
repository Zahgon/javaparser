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
package com.github.javaparser.printer.concretesyntaxmodel;

import static com.github.javaparser.TokenTypes.eolTokenKind;
import static com.github.javaparser.TokenTypes.spaceTokenKind;
import com.github.javaparser.GeneratedJavaParserConstants;
import com.github.javaparser.ast.Node;
import com.github.javaparser.ast.observer.ObservableProperty;
import com.github.javaparser.printer.SourcePrinter;
import com.github.javaparser.printer.lexicalpreservation.TextElement;
import com.github.javaparser.utils.LineSeparator;
import java.util.Arrays;
import java.util.List;

public interface CsmElement {

    void prettyPrint(Node node, SourcePrinter printer);

    static CsmElement child(ObservableProperty property) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static CsmElement attribute(ObservableProperty property) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static CsmElement sequence(CsmElement... elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static CsmElement string(int tokenType, String content) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static CsmElement string(int tokenType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static CsmElement stringToken(ObservableProperty property) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static CsmElement textBlockToken(ObservableProperty property) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static CsmElement charToken(ObservableProperty property) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static CsmElement token(int tokenType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static CsmElement conditional(ObservableProperty property, CsmConditional.Condition condition, CsmElement thenElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static CsmElement conditional(ObservableProperty property, CsmConditional.Condition condition, CsmElement thenElement, CsmElement elseElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static CsmElement conditional(List<ObservableProperty> properties, CsmConditional.Condition condition, CsmElement thenElement, CsmElement elseElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static CsmElement space() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static CsmElement semicolon() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static CsmElement comment() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static CsmElement newline() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static CsmElement newline(LineSeparator lineSeparator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static CsmElement none() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static CsmElement comma() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static CsmElement list(ObservableProperty property) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static CsmElement list(ObservableProperty property, CsmElement separator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static CsmElement list(ObservableProperty property, CsmElement separator, CsmElement preceeding, CsmElement following) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static CsmElement list(ObservableProperty property, CsmElement separatorPre, CsmElement separatorPost, CsmElement preceeding, CsmElement following) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static CsmElement orphanCommentsEnding() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static CsmElement orphanCommentsBeforeThis() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static CsmElement indent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static CsmElement unindent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static CsmElement block(CsmElement content) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
     * Verifies if the content of the {@code CsmElement} is the same as the provided {@code TextElement}
     */
    default boolean isCorrespondingElement(TextElement textElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
