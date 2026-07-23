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

import static com.github.javaparser.utils.Utils.assertNotNull;
import java.util.Iterator;
import java.util.Optional;

/**
 * The range of tokens covered by this node.
 */
public class TokenRange implements Iterable<JavaToken> {

    public static final TokenRange INVALID = new TokenRange(JavaToken.INVALID, JavaToken.INVALID);

    private final JavaToken begin;

    private final JavaToken end;

    public TokenRange(JavaToken begin, JavaToken end) {
        this.begin = assertNotNull(begin);
        this.end = assertNotNull(end);
    }

    public JavaToken getBegin() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JavaToken getEnd() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<Range> toRange() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TokenRange withBegin(JavaToken begin) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TokenRange withEnd(JavaToken end) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Iterator<JavaToken> iterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
