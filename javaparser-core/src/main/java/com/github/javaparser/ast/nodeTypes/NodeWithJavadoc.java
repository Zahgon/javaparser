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

import com.github.javaparser.ast.Node;
import com.github.javaparser.ast.comments.Comment;
import com.github.javaparser.ast.comments.JavadocComment;
import com.github.javaparser.ast.comments.MarkdownComment;
import com.github.javaparser.ast.comments.TraditionalJavadocComment;
import com.github.javaparser.javadoc.Javadoc;
import java.util.Optional;

/**
 * A node that can be documented with a Javadoc comment.
 */
public interface NodeWithJavadoc<N extends Node> {

    Optional<Comment> getComment();

    Node setComment(Comment comment);

    default Optional<JavadocComment> getJavadocComment() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Optional<Javadoc> getJavadoc() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    default N setJavadocComment(String comment, boolean isMarkdownComment) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default N setJavadocComment(String comment) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default N setJavadocComment(JavadocComment comment) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default N setJavadocComment(String indentation, Javadoc javadoc) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default N setJavadocComment(Javadoc javadoc) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean removeJavaDocComment() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean hasJavaDocComment() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
