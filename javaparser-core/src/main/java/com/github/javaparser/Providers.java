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
import java.io.*;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Factory for providers of source code for JavaParser. Providers that have no parameter for encoding but need it will
 * use UTF-8.
 */
public final class Providers {

    public static final Charset UTF8 = Charset.forName("utf-8");

    private Providers() {
    }

    public static Provider provider(Reader reader) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Provider provider(InputStream input, Charset encoding) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Provider provider(InputStream input) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Provider provider(File file, Charset encoding) throws FileNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Provider provider(File file) throws FileNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Provider provider(Path path, Charset encoding) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Provider provider(Path path) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Provider provider(String source) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Provider resourceProvider(ClassLoader classLoader, String pathToResource, Charset encoding) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Provider resourceProvider(String pathToResource, Charset encoding) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Provider resourceProvider(String pathToResource) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
