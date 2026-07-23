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

import static com.github.javaparser.StaticJavaParser.parseExpression;
import static com.github.javaparser.StaticJavaParser.parseName;
import com.github.javaparser.ast.Node;
import com.github.javaparser.ast.NodeList;
import com.github.javaparser.ast.expr.*;
import java.lang.annotation.Annotation;
import java.util.Optional;

/**
 * A node that can be annotated.
 *
 * @author Federico Tomassetti
 * @since July 2014
 */
public interface NodeWithAnnotations<N extends Node> {

    NodeList<AnnotationExpr> getAnnotations();

    N setAnnotations(NodeList<AnnotationExpr> annotations);

    void tryAddImportToParentCompilationUnit(Class<?> clazz);

    default AnnotationExpr getAnnotation(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    default N setAnnotation(int i, AnnotationExpr element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    default N addAnnotation(AnnotationExpr element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    default N addAnnotation(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    default NormalAnnotationExpr addAndGetAnnotation(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default N addAnnotation(Class<? extends Annotation> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default NormalAnnotationExpr addAndGetAnnotation(Class<? extends Annotation> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    default N addMarkerAnnotation(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default N addMarkerAnnotation(Class<? extends Annotation> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    default N addSingleMemberAnnotation(String name, Expression expression) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default N addSingleMemberAnnotation(Class<? extends Annotation> clazz, Expression expression) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default N addSingleMemberAnnotation(String name, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default N addSingleMemberAnnotation(Class<? extends Annotation> clazz, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean isAnnotationPresent(String annotationName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean isAnnotationPresent(Class<? extends Annotation> annotationClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Optional<AnnotationExpr> getAnnotationByName(String annotationName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Optional<AnnotationExpr> getAnnotationByClass(Class<? extends Annotation> annotationClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
