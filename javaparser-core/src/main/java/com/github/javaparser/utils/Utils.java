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

import static java.util.Arrays.asList;
import com.github.javaparser.ast.Node;
import com.github.javaparser.ast.expr.UnaryExpr;
import java.io.IOException;
import java.io.Reader;
import java.util.*;
import java.util.function.Function;

/**
 * Any kind of utility.
 *
 * @author Federico Tomassetti
 */
public class Utils {

    public static <E> boolean isNullOrEmpty(Collection<E> collection) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> T assertNotNull(T o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String assertNonEmpty(String string) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T extends Number> T assertNonNegative(T number) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T extends Number> T assertPositive(T number) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String escapeEndOfLines(String string) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String readerToString(Reader reader) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @deprecated use screamingToCamelCase
     */
    @Deprecated
    public static String toCamelCase(String original) {
        return screamingToCamelCase(original);
    }

    public static String screamingToCamelCase(String original) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String camelCaseToScreaming(String input) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String nextWord(String string) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static StringBuilder indent(StringBuilder builder, int indentLevel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String capitalize(String s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String decapitalize(String s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static String stringTransformer(String s, String operationDescription, Function<String, String> transformation) {
        if (s.isEmpty()) {
            throw new IllegalArgumentException(String.format("You cannot %s an empty string", operationDescription));
        }
        return transformation.apply(s.substring(0, 1)) + s.substring(1);
    }

    public static boolean valueIsNullOrEmpty(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean valueIsNullOrEmptyStringOrOptional(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <E> void replaceElementByObjectIdentity(List<E> list, E oldObject, E newObject) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <E> void removeElementByObjectIdentity(List<E> list, E o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <E> int indexOfElementByObjectIdentity(List<E> list, E o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SafeVarargs
    public static <T> Set<T> set(T... items) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String normalizeEolInTextBlock(String content, String desiredEndOfLineCharacter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String normalizeEolInTextBlock(String content, LineSeparator desiredEndOfLineCharacter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String removeFileExtension(String filename) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String trimTrailingSpaces(String line) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean hasUnaryMinusAsParent(Node n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
