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
package com.github.javaparser.javadoc;

import com.github.javaparser.ast.comments.JavadocComment;
import com.github.javaparser.ast.comments.MarkdownComment;
import com.github.javaparser.ast.comments.TraditionalJavadocComment;
import com.github.javaparser.javadoc.description.JavadocDescription;
import com.github.javaparser.utils.LineSeparator;
import java.util.LinkedList;
import java.util.List;

/**
 * The structured content of a single Javadoc comment.
 * <p>
 * It is composed by a description and a list of block tags.
 * <p>
 * An example would be the text contained in this very Javadoc comment. At the moment
 * of this writing this comment does not contain any block tags (such as {@code @see AnotherClass})
 */
public class Javadoc {

    private JavadocDescription description;

    private List<JavadocBlockTag> blockTags;

    private boolean isMarkdownComment;

    public Javadoc(JavadocDescription description) {
        this.description = description;
        this.blockTags = new LinkedList<>();
    }

    public Javadoc(JavadocDescription description, boolean isMarkdownComment) {
        this(description);
        this.isMarkdownComment = isMarkdownComment;
    }

    public Javadoc addBlockTag(JavadocBlockTag blockTag) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Javadoc addBlockTag(String tagName, String content) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Javadoc addBlockTag(String tagName, String parameter, String content) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Javadoc addBlockTag(String tagName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toText() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JavadocComment toComment() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JavadocComment toComment(String indentation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JavadocDescription getDescription() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<JavadocBlockTag> getBlockTags() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
