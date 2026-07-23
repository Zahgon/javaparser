/*
 * Copyright (C) 2015-2016 Federico Tomassetti
 * Copyright (C) 2017-2026 The JavaParser Team.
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
package com.github.javaparser.symbolsolver.resolution.typesolvers;

import static com.google.common.base.Preconditions.checkNotNull;
import com.github.javaparser.resolution.TypeSolver;
import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import org.checkerframework.checker.nullness.qual.NonNull;

/**
 * TypeSolverBuilder was created with the objective of simplifying
 * the process of creating new type solved. Instead of invoking the
 * constructor directly, the user can build it using the builder pattern.
 *
 * <p/>
 *
 * <b>Example 1:</b>
 * Solve JRE types:
 * <br>
 * <pre>
 *     new TypeSolverBuilder()
 *          .withCurrentJRE()
 *          .build()
 * </pre>
 *
 * <p/>
 *
 * <b>Example 2:</b>
 * Solve JRE and types defined in foo.jar:
 * <br>
 * <pre>
 *     new TypeSolverBuilder()
 *          .withCurrentJRE()
 *          .withJAR("foo.jar")
 *          .build()
 * </pre>
 *
 * @author 4everTheOne
 */
public class TypeSolverBuilder {

    private final List<TypeSolver> typeSolvers = new ArrayList<>();

    public TypeSolverBuilder with(@NonNull TypeSolver typeSolver) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Builders for Reflection
    public TypeSolverBuilder withCurrentJRE() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TypeSolverBuilder withCurrentClassloader() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Builders for JARS
    public TypeSolverBuilder withJAR(@NonNull Path pathToJar) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TypeSolverBuilder withJAR(@NonNull File pathToJar) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TypeSolverBuilder withJAR(@NonNull String pathToJar) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Builders for AarTypeSolver
    public TypeSolverBuilder withAAR(@NonNull Path pathToAar) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TypeSolverBuilder withAAR(@NonNull File pathToAar) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TypeSolverBuilder withAAR(@NonNull String pathToAar) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Builders for JavaParserTypeSolver
    public TypeSolverBuilder withSourceCode(@NonNull Path pathToSourceCode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TypeSolverBuilder withSourceCode(@NonNull File pathToSourceCode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TypeSolverBuilder withSourceCode(@NonNull String pathToSourceCode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Builders for ClassLoaderTypeSolver
    public TypeSolverBuilder withClassLoader(@NonNull ClassLoader classLoader) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // build
    public TypeSolver build() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
