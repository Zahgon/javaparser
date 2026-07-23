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
package com.github.javaparser;

/**
 * A range of characters in a source file, from "begin" to "end", including the characters at "begin" and "end".
 */
public class Range {

    public final Position begin;

    public final Position end;

    /**
     * A range of characters in a source file, from "begin" to "end".
     * This range is inclusive of the characters at the "begin" and "end" positions.
     * <p>
     * Note that if the given parameters are reversed (i.e. the end is earlier than begin, then the values are swapped.
     *
     * @param begin The starting position of the range.
     * @param end   The end position of the range.
     */
    public Range(Position begin, Position end) {
        if (begin == null) {
            throw new IllegalArgumentException("begin can't be null");
        }
        if (end == null) {
            throw new IllegalArgumentException("end can't be null");
        }
        // Force `begin` to be the position that is earliest within the document:
        if (begin.isBefore(end)) {
            this.begin = begin;
            this.end = end;
        } else {
            this.begin = end;
            this.end = begin;
        }
    }

    public static Range range(Position begin, Position end) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Range range(int beginLine, int beginColumn, int endLine, int endColumn) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Range withBeginColumn(int beginColumn) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Range withBeginLine(int beginLine) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Range withEndColumn(int endColumn) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Range withEndLine(int endLine) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Range withBegin(Position begin) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Range withEnd(Position end) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean contains(Range other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean contains(Position position) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean strictlyContains(Range other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean strictlyContains(Position position) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean overlapsWith(Range other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isBefore(Position position) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isBefore(Range other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isAfter(Position position) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isAfter(Range other) {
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

    public int getLineCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
