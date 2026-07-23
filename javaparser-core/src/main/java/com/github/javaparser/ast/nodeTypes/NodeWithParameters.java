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
package com.github.javaparser.ast.nodeTypes;

import static com.github.javaparser.StaticJavaParser.parseType;
import static java.util.stream.Collectors.toList;
import com.github.javaparser.ast.Node;
import com.github.javaparser.ast.NodeList;
import com.github.javaparser.ast.body.Parameter;
import com.github.javaparser.ast.type.Type;
import java.util.Arrays;
import java.util.Optional;
import java.util.stream.Stream;

public interface NodeWithParameters<N extends Node> {

    NodeList<Parameter> getParameters();

    default Parameter getParameter(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void tryAddImportToParentCompilationUnit(Class<?> clazz);

    @SuppressWarnings("unchecked")
    default N setParameter(int i, Parameter parameter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    N setParameters(NodeList<Parameter> parameters);

    default N addParameter(Type type, String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default N addParameter(Class<?> paramClass, String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default N addParameter(String className, String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    default N addParameter(Parameter parameter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Parameter addAndGetParameter(Type type, String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Parameter addAndGetParameter(Class<?> paramClass, String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Parameter addAndGetParameter(String className, String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Parameter addAndGetParameter(Parameter parameter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Optional<Parameter> getParameterByName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Optional<Parameter> getParameterByType(String type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Optional<Parameter> getParameterByType(Class<?> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean hasParametersOfType(String... paramTypes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean hasParametersOfType(Class<?>... paramTypes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
