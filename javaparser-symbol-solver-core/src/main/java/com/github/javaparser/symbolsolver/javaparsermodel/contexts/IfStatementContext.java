/*
 * Copyright (C) 2013-2026 The JavaParser Team.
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
package com.github.javaparser.symbolsolver.javaparsermodel.contexts;

import com.github.javaparser.ast.Node;
import com.github.javaparser.ast.expr.Expression;
import com.github.javaparser.ast.expr.TypePatternExpr;
import com.github.javaparser.ast.stmt.IfStmt;
import com.github.javaparser.resolution.Context;
import com.github.javaparser.resolution.TypeSolver;
import com.github.javaparser.symbolsolver.javaparsermodel.NormalCompletionVisitor;
import com.github.javaparser.symbolsolver.javaparsermodel.PatternVariableResult;
import com.github.javaparser.symbolsolver.javaparsermodel.PatternVariableVisitor;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

public class IfStatementContext extends StatementContext<IfStmt> {

    public IfStatementContext(IfStmt wrappedNode, TypeSolver typeSolver) {
        super(wrappedNode, typeSolver);
    }

    @Override
    public List<TypePatternExpr> typePatternExprsExposedToChild(Node child) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<TypePatternExpr> getIntroducedTypePatterns() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean nodeContextIsChainedIfElseIf(Context parentContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean nodeContextIsImmediateChildElse(Context parentContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean nodeContextIsThenOfIfStmt(Context parentContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean nodeContextIsConditionOfIfStmt(Context parentContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
