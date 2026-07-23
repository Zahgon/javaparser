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
package com.github.javaparser.ast.comments;

import static com.github.javaparser.ast.Node.NODE_BY_BEGIN_POSITION;
import com.github.javaparser.Range;
import java.util.Collection;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Collectors;

/**
 * The comments contained in a certain parsed piece of source code.
 */
public class CommentsCollection {

    private final TreeSet<Comment> comments = new TreeSet<>(NODE_BY_BEGIN_POSITION);

    public CommentsCollection() {
    }

    public CommentsCollection(Collection<Comment> commentsToCopy) {
        comments.addAll(commentsToCopy);
    }

    public Set<LineComment> getLineComments() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Set<BlockComment> getBlockComments() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Set<JavadocComment> getJavadocComments() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addComment(Comment comment) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean contains(Comment comment) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TreeSet<Comment> getComments() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CommentsCollection minus(CommentsCollection other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CommentsCollection copy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
