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

import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

/**
 * Constraint formulas are assertions of compatibility or subtyping that may involve inference variables.
 *
 * @author Federico Tomassetti
 */
public abstract class ConstraintFormula {

    public static class ReductionResult {

        private BoundSet boundSet;

        private List<ConstraintFormula> constraintFormulas;

        public BoundSet getBoundSet() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public List<ConstraintFormula> getConstraintFormulas() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static ReductionResult empty() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public ReductionResult withConstraint(ConstraintFormula constraintFormula) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public ReductionResult withBound(Bound bound) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private ReductionResult() {
            this.boundSet = BoundSet.empty();
            this.constraintFormulas = new LinkedList<>();
        }

        public static ReductionResult trueResult() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static ReductionResult falseResult() {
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

        public ConstraintFormula getConstraint(int index) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static ReductionResult oneConstraint(ConstraintFormula constraintFormula) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static ReductionResult withConstraints(ConstraintFormula... constraints) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static ReductionResult oneBound(Bound bound) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static ReductionResult withConstraints(List<ConstraintFormula> constraints) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static ReductionResult bounds(BoundSet bounds) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * A formula is reduced to one or both of:
     * i) A bound or bound set, which is to be incorporated with the "current" bound set. Initially, the current bound
     *    set is empty.
     * ii) Further constraint formulas, which are to be reduced recursively.
     */
    public abstract ReductionResult reduce(BoundSet currentBoundSet);
}
