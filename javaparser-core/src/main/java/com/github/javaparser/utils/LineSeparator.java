/*
 * Copyright (C) 2013-2026 The JavaParser Team.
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

/**
 * A representation of line endings, that can be used throughout the codebase.
 * <br>This is to replace {@code Utils.EOL} which is not explicit in representing the system's EOL character.
 * <br>It also exposes helper methods for, e.g., detection of the line ending of a given string.
 *
 * @author Roger Howell
 * @see <a href="https://github.com/javaparser/javaparser/issues/2647">https://github.com/javaparser/javaparser/issues/2647</a>
 */
public enum LineSeparator {

    /**
     * The CR {@code \r} line ending is the default line separator for classic MacOS
     */
    CR("\r", "CR (\\r)"),
    /**
     * The LF {@code \n} line ending is the default line separator for Unix and modern MacOS
     */
    LF("\n", "LF (\\n)"),
    /**
     * The CRLF {@code \r\n} line ending is the default line separator for Windows
     */
    CRLF("\r\n", "CRLF (\\r\\n)"),
    /**
     * This line ending is set to whatever the host system's line separator is
     */
    SYSTEM(System.getProperty("line.separator"), "SYSTEM : (" + System.getProperty("line.separator").replace("\r", "\\r").replace("\n", "\\n") + ")"),
    /**
     * The ARBITRARY line ending can be used where we do not care about the line separator,
     * only that we use the same one consistently
     */
    ARBITRARY("\n", "ARBITRARY (\\n)"),
    /**
     * The MIXED line ending is used where strings appear to have multiple different line separators e.g. {@code "line
     * 1\nline 2\rline 3\r\n"} or {@code "line 1\nline 2\rline 3\nline 4\n"}
     */
    MIXED("", "MIXED"),
    /**
     * The UNKNOWN line ending can be used in the case where the given string has not yet been analysed to determine its
     * line separator
     */
    UNKNOWN("", "UNKNOWN"),
    /**
     * The NONE line ending is used where there are precisely zero line endings e.g. a simple one-line string
     */
    NONE("", "NONE");

    private final String text;

    private final String description;

    LineSeparator(String text, String description) {
        this.text = text;
        this.description = description;
    }

    /**
     * @return The number of times that the given needle is found within the haystack.
     */
    private static int count(String haystack, String needle) {
        // Note that if the needle is multiple characters, e.g. \r\n, the difference in string length will be
        // disproportionately affected.
        return (haystack.length() - haystack.replaceAll(needle, "").length()) / needle.length();
    }

    public static LineSeparator detect(String string) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LineSeparator getLineEnding(int countCr, int countLf, int countCrLf) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Optional<LineSeparator> lookup(String ending) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Optional<LineSeparator> lookupEscaped(String ending) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String describe() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean equalsString(LineSeparator lineSeparator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isStandardEol() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String asEscapedString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String asRawString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //    // TODO: Determine if this should be used within TokenTypes.java -- thus leaving this as private for now.
    //    private Optional<JavaToken.Kind> asJavaTokenKind() {
    //        if (this == CR) {
    //            return Optional.of(JavaToken.Kind.OLD_MAC_EOL);
    //        } else if (this == LF) {
    //            return Optional.of(JavaToken.Kind.UNIX_EOL);
    //        } else if (this == CRLF) {
    //            return Optional.of(JavaToken.Kind.WINDOWS_EOL);
    //        }
    //        return Optional.empty();
    //    }
    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
