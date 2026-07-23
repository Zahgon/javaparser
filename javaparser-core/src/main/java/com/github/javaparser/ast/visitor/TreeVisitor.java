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
package com.github.javaparser.ast.visitor;

import com.github.javaparser.ast.Node;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

/**
 * Iterate over all the nodes in (a part of) the AST. In contrast to the visit methods in Node, these methods are
 * implemented in a simple recursive way which should be more efficient. A disadvantage is that they cannot be quit in
 * the middle of their traversal.
 */
public abstract class TreeVisitor {

    public void visitLeavesFirst(Node node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void visitPreOrder(Node node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void visitPostOrder(Node node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void visitBreadthFirst(Node node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Process the given node.
     *
     * @param node The current node to process.
     */
    public abstract void process(Node node);

    public void visitDirectChildren(Node node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
