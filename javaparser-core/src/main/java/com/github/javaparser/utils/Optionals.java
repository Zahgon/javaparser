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
package com.github.javaparser.utils;

import java.util.Optional;
import java.util.function.Supplier;

/**
 * Utility methods for {@link Optional}, backporting Java 9+ operations to Java 8.
 *
 * <p>This class emulates {@code Optional.or()} chaining from Java 9+, allowing
 * lazy evaluation of alternative Optional values.
 *
 * <p><b>Migration notice:</b> Remove this class when upgrading to Java 11+.
 * Replace {@code Optionals.or()} calls with native {@code Optional.or()} chaining.
 *
 * @since 3.28.0
 */
public final class Optionals {

    private Optionals() {
        throw new AssertionError("Optionals is a utility class and should not be instantiated");
    }

    @SafeVarargs
    public static <T> Optional<T> or(Supplier<Optional<T>>... suppliers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
