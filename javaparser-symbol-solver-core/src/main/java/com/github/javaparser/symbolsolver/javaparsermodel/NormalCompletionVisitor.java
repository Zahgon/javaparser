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
package com.github.javaparser.symbolsolver.javaparsermodel;

import com.github.javaparser.ast.Node;
import com.github.javaparser.ast.NodeList;
import com.github.javaparser.ast.stmt.*;
import com.github.javaparser.ast.visitor.GenericVisitorWithDefaults;
import com.github.javaparser.resolution.UnsolvedSymbolException;
import com.github.javaparser.resolution.types.ResolvedReferenceType;
import com.github.javaparser.resolution.types.ResolvedType;
import java.util.List;
import java.util.Optional;

/**
 * When deciding into which scope pattern variables should be introduced, it is sometimes necessary to determine whether
 * a statement can complete normally {@see https://docs.oracle.com/javase/specs/jls/se22/html/jls-14.html#jls-14.22}.
 * The JLS specifies that a statement can complete normally only if it is reachable and specifies rules for what it
 * means for a statement to be reachable, but that part can be ignored in JavaParser since having unreachable code
 * results in a compilation error and is thus not supported. This means that all of the rules are implemented with the
 * assumption that provided nodes are reachable.
 *
 * An example of where this is needed is for the following rule regarding pattern variables introduced by if-statements.
 * 6.3.2.2. if Statements {@see https://docs.oracle.com/javase/specs/jls/se22/html/jls-6.html#jls-6.3.2.2}:
 *   The following rules apply to a statement if (e) S (§14.9.1):
 *     A pattern variable is introduced by if (e) S iff (i) it is introduced by e when false and (ii) S cannot complete
 *     normally.
 *
 * This means that in this example:
 * {@code
 *   if (!(x instanceof Foo f)) {
 *       return;
 *   }
 *   System.out.println(f);
 * }
 * f will be in scope for the println call since the block making up the then-block of the if statement (S in the rule
 * above) cannot complete normally (since the last statement, return, cannot complete normally).
 * But, in this example:
 * {@code
 *   if (!(x instanceof Foo f)) { }
 * }
 * f is not introduced by the if statement since the empty then-block can complete normally.
 */
public class NormalCompletionVisitor extends GenericVisitorWithDefaults<Boolean, Void> {

    private static String[] nonEnhancedSwitchTypes = new String[] { "java.lang.Byte", "java.lang.Character", "java.lang.Integer", "java.lang.Short", "java.lang.String" };

    @Override
    public Boolean defaultAction(Node n, Void unused) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean visit(BreakStmt breakStmt, Void unused) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean visit(ContinueStmt continueStmt, Void unused) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean visit(ReturnStmt returnStmt, Void unused) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean visit(ThrowStmt throwStmt, Void unused) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean visit(YieldStmt yieldStmt, Void unused) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean visit(BlockStmt block, Void unused) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean visit(LabeledStmt labeledStmt, Void unused) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean visit(IfStmt ifStmt, Void unused) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean visit(WhileStmt whileStmt, Void unused) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean visit(DoStmt doStmt, Void unused) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean visit(ForStmt forStmt, Void unused) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean visit(SynchronizedStmt synchronizedStmt, Void unused) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean visit(TryStmt tryStmt, Void unused) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean visit(SwitchStmt switchStmt, Void unused) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A switch statement whose switch block consists of switch rules can complete normally iff at least one of the
     *   following is true:
     * - One of the switch rules introduces a switch rule expression (which is necessarily a statement
     *   expression).
     * - One of the switch rules introduces a switch rule block that can complete normally.
     */
    private boolean switchRuleCompletesNormally(SwitchEntry switchEntry, Void unused) {
        if (switchEntry.getType().equals(SwitchEntry.Type.EXPRESSION)) {
            return true;
        }
        if (switchEntry.getStatements().getLast().isPresent() && switchEntry.getStatements().getLast().get().accept(this, unused)) {
            return true;
        }
        return false;
    }

    public static boolean containsCorrespondingBreak(Statement statement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * From https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.11.2
     *   An enhanced switch statement is one where either
     *   (i) the type of the selector expression is not char, byte, short, int, Character, Byte, Short, Integer, String,
     *       or an enum type, or
     *   (ii) there is a case pattern or null literal associated with the switch block.
     *
     * Since this relies on resolving the type of the selector expression, it might not be possible to determine whether
     * a given switch statement is enhanced or not. If this cannot be determined, assume that it is enhanced.
     */
    private static boolean isEnhanced(SwitchStmt stmt) {
        for (SwitchEntry entry : stmt.getEntries()) {
            if (entry.isDefault() || entry.getLabels().stream().anyMatch(label -> label.isNullLiteralExpr())) {
                return false;
            }
        }
        try {
            ResolvedType selectorType = stmt.getSelector().calculateResolvedType();
            if (selectorType.isPrimitive()) {
                return false;
            }
            for (String nonEnhancedTypeName : nonEnhancedSwitchTypes) {
                if (nonEnhancedTypeName.equals(selectorType.describe())) {
                    return false;
                }
            }
            if (selectorType.isReferenceType()) {
                ResolvedReferenceType selectorRefType = selectorType.asReferenceType();
                if (selectorRefType.getTypeDeclaration().isPresent() && selectorRefType.getTypeDeclaration().get().isEnum()) {
                    return false;
                }
            }
        } catch (UnsolvedSymbolException e) {
            // Assume the switch is enhanced if the selector type cannot be resolved.
            return true;
        }
        return true;
    }
}
