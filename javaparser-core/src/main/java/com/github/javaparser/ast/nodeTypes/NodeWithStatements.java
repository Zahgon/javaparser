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

import static com.github.javaparser.StaticJavaParser.parseStatement;
import com.github.javaparser.JavaParser;
import com.github.javaparser.ast.Node;
import com.github.javaparser.ast.NodeList;
import com.github.javaparser.ast.expr.Expression;
import com.github.javaparser.ast.expr.NameExpr;
import com.github.javaparser.ast.stmt.ExpressionStmt;
import com.github.javaparser.ast.stmt.Statement;

/**
 * A node that contains a list of statements.
 */
public interface NodeWithStatements<N extends Node> {

    NodeList<Statement> getStatements();

    default Statement getStatement(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    default N setStatement(int i, Statement statement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    N setStatements(final NodeList<Statement> statements);

    @SuppressWarnings("unchecked")
    default N addStatement(Statement statement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    default N addStatement(int index, final Statement statement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default N addStatement(Expression expr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default N addStatement(String statement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default N addStatement(int index, final Expression expr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default <A extends Statement> A addAndGetStatement(A statement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Statement addAndGetStatement(int index, final Statement statement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ExpressionStmt addAndGetStatement(Expression expr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ExpressionStmt addAndGetStatement(String statement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    default N copyStatements(NodeList<Statement> nodeList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default N copyStatements(NodeWithStatements<?> other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
