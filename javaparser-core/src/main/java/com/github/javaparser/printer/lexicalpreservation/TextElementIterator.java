/*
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

import java.util.List;
import java.util.ListIterator;

/**
 * Iterator that tracks its current position in a TextElement list.
 *
 * <p>Unlike standard {@link ListIterator}, this class provides direct access
 * to the current index via {@link #currentIndex()}, which returns the index of
 * the element that was returned by the most recent call to {@link #next()} or
 * {@link #previous()}.
 *
 * <p>This iterator is a replacement for the internal {@code ArrayIterator} class,
 * with clearer semantics and better naming. It correctly handles bidirectional
 * iteration by maintaining the current index internally.
 *
 * @since 3.28.0
 */
public class TextElementIterator implements ListIterator<TextElement> {

    private final ListIterator<TextElement> delegate;

    private int currentIndex;

    /**
     * Creates an iterator starting at the specified index.
     * The current index is initialized to -1, indicating that no element
     * has been read yet.
     *
     * @param elements the list to iterate over
     * @param fromIndex the starting index (cursor position)
     * @throws IndexOutOfBoundsException if fromIndex is out of range
     */
    public TextElementIterator(List<TextElement> elements, int fromIndex) {
        this.delegate = elements.listIterator(fromIndex);
        // No element read yet
        this.currentIndex = -1;
    }

    public int currentIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // === LISTITERATOR METHODS WITH INDEX TRACKING ===
    @Override
    public boolean hasNext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TextElement next() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasPrevious() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TextElement previous() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int nextIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int previousIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void set(TextElement element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void add(TextElement element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
