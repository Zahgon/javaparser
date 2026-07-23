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

import java.util.List;
import java.util.ListIterator;

/**
 * A generic iterator that tracks the index of the current element.
 *
 * <p>This iterator wraps a standard {@link ListIterator} and maintains
 * the index of the most recently read element, which can be accessed via
 * {@link #currentIndex()}.
 *
 * <p>This class provides a generic implementation that can be used with any
 * type of list elements. It correctly handles bidirectional iteration by
 * tracking the current index internally.
 *
 * <p>This iterator is particularly useful for operations that need to know
 * the position of elements during iteration, such as calculating
 * correspondences between lists or tracking modifications.
 *
 * @param <T> the type of elements in the list
 * @since 3.28.0
 */
public class IndexTrackingIterator<T> implements ListIterator<T> {

    private final ListIterator<T> delegate;

    private int currentIndex;

    /**
     * Creates an iterator starting at the beginning of the list.
     *
     * @param elements the list to iterate over
     */
    public IndexTrackingIterator(List<T> elements) {
        this(elements, 0);
    }

    /**
     * Creates an iterator starting at the specified index.
     * The current index is initialized to -1, indicating that no element
     * has been read yet.
     *
     * @param elements the list to iterate over
     * @param fromIndex the starting index (cursor position)
     * @throws IndexOutOfBoundsException if fromIndex is out of range
     */
    public IndexTrackingIterator(List<T> elements, int fromIndex) {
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
    public T next() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasPrevious() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T previous() {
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
    public void set(T element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void add(T element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
