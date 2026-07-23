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
package com.github.javaparser.quality;

public final class Preconditions {

    private Preconditions() {
        // This constructor hide the public one.
    }

    public static void checkArgument(boolean expression, Object message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void checkArgument(boolean expression) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void checkNotNull(Object reference, Object message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void checkNotNull(Object reference) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
