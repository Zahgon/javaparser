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
package com.github.javaparser.symbolsolver.resolution.typeinference;

import com.github.javaparser.ast.Node;
import com.github.javaparser.ast.body.ConstructorDeclaration;
import com.github.javaparser.ast.body.InitializerDeclaration;
import com.github.javaparser.ast.body.MethodDeclaration;
import com.github.javaparser.ast.expr.VariableDeclarationExpr;
import com.github.javaparser.ast.stmt.*;
import com.github.javaparser.ast.visitor.GenericVisitor;
import com.github.javaparser.ast.visitor.GenericVisitorAdapter;
import java.util.List;

/**
 * Consider Control Flow to determine which statements are reachable.
 *
 * Except for the special treatment of while, do, and for statements whose condition expression has the constant value
 * true, the values of expressions are not taken into account in the flow analysis.
 *
 * See JLS 14.21
 *
 * @author Federico Tomassetti
 */
public class ControlFlowLogic {

    private static ControlFlowLogic instance = new ControlFlowLogic();

    public static ControlFlowLogic getInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private ControlFlowLogic() {
    }

    public Statement breakTarget(BreakStmt breakStmt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean exitTheStatement(BreakStmt breakStmt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean continueADoStatement(ContinueStmt continueStmt, DoStmt doStmt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean contains(Statement container, Statement contained) {
        throw new UnsupportedOperationException();
    }

    private List<TryStmt> containedTryStmts(Statement statement) {
        throw new UnsupportedOperationException();
    }

    private <P extends Node> boolean parentIs(Node node, Class<P> parentClass) {
        if (node.getParentNode().isPresent()) {
            return parentClass.isInstance(node.getParentNode().get());
        }
        return false;
    }

    // See JLS 14.21
    public boolean canCompleteNormally(Statement statement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean isReachableBecauseOfPosition(Statement statement) {
        // The first statement in a non-empty block that is not a switch block is reachable iff the block is reachable.
        // Every other statement S in a non-empty block that is not a switch block is reachable iff the statement
        // preceding S can complete normally.
        // The contained statement of a Labelled Statement is reachable iff the labeled statement is reachable.
        // The then-statement of an if-then statement is reachable iff the if-then statement is reachable.
        // The then-statement of an if-then-else  statement is reachable iff the if-then-else statement is reachable.
        // The else-statement is reachable iff the if-then-else statement is reachable.
        throw new UnsupportedOperationException();
    }

    public boolean isReachable(Statement statement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
