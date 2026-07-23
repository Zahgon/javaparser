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

import com.github.javaparser.ast.Node;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;

/**
 * This contains the lexical information for a single node.
 * It is basically a list of tokens and children.
 *
 * <p>This class has been refactored to use {@link TextElementList} internally
 * for better code reuse and maintainability, while preserving the exact same
 * external API and behavior.
 */
class NodeText {

    // Changed from List<TextElement> to TextElementList for internal optimization
    private final TextElementList elements;

    public static final int NOT_FOUND = -1;

    //
    // Constructors
    //
    /**
     * Creates a NodeText wrapping the given list of elements.
     *
     * @param elements the list to wrap (will be wrapped in TextElementList)
     */
    NodeText(List<TextElement> elements) {
        this.elements = new TextElementList(elements);
    }

    /**
     * Initialize with an empty list of elements.
     */
    NodeText() {
        this(new LinkedList<>());
    }

    //
    // Adding elements
    //
    void addElement(TextElement nodeTextElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void addElement(int index, TextElement nodeTextElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void addChild(Node child) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void addChild(int index, Node child) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void addToken(int tokenKind, String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void addToken(int index, int tokenKind, String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //
    // Finding elements
    //
    int findElement(TextElementMatcher matcher) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    int findElement(TextElementMatcher matcher, int from) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    int tryToFindElement(TextElementMatcher matcher, int from) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    int findChild(Node child) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    int findChild(Node child, int from) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    int tryToFindChild(Node child) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    int tryToFindChild(Node child, int from) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //
    // Removing single elements
    //
    public void remove(TextElementMatcher matcher, boolean potentiallyFollowingWhitespace) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //
    // Removing sequences
    //
    void removeElement(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //
    // Replacing elements
    //
    void replace(TextElementMatcher position, TextElement newElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void replace(TextElementMatcher position, Collection<? extends TextElement> newElements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //
    // Other methods
    //
    String expand() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    int numberOfElements() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    TextElement getTextElement(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    List<TextElement> getElements() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
