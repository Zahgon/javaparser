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

import static com.github.javaparser.GeneratedJavaParserConstants.*;
import com.github.javaparser.utils.LineSeparator;

/**
 * Complements GeneratedJavaParserConstants
 */
public class TokenTypes {

    public static boolean isWhitespace(int kind) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isEndOfLineToken(int kind) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isWhitespaceOrComment(int kind) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @deprecated Use {@link #isWhitespaceButNotEndOfLine(int)} which more explicitly reflects that this also includes
     *  other whitespace e.g. {@code EOF} and {@code CTRL_Z} and a large number of other characters.
     *  See the grammar for details of exactly which characters are included as a "space" (.
     *  <pre>{@code
     *   <SPACE: [" ", "\t", "\f", "\u0085", "\u00A0", "\u1680", "\u180e", "\u2000", "\u2001", "\u2002", "\u2003", "\u2004", "\u2005",
     *       "\u2006", "\u2007", "\u2008", "\u2009", "\u200a", "\u200b", "\u200c", "\u200d", "\u2028", "\u2029", "\u202f", "\u205f", "\u2060", "\u3000", "\ufeff"]>
     *  }</pre>
     */
    @Deprecated
    public static boolean isSpaceOrTab(int kind) {
        return isWhitespaceButNotEndOfLine(kind);
    }

    public static boolean isWhitespaceButNotEndOfLine(int kind) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isComment(int kind) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int eolTokenKind(LineSeparator lineSeparator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int eolTokenKind() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int spaceTokenKind() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static JavaToken.Category getCategory(int kind) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
