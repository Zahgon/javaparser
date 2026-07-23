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

import com.github.javaparser.symbolsolver.resolution.typeinference.bounds.FalseBound;
import java.util.Optional;
import java.util.Set;

/**
 * Bounds are defined for Inference Variables.
 *
 * @author Federico Tomassetti
 */
public abstract class Bound {

    ///
    /// Creation of bounds
    ///
    static Bound falseBound() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ///
    /// Satisfiability
    ///
    /**
     * A bound is satisfied by an inference variable substitution if, after applying the substitution,
     * the assertion is true.
     */
    public abstract boolean isSatisfied(InferenceVariableSubstitution inferenceVariableSubstitution);

    ///
    /// Classification of bounds
    ///
    public Optional<Instantiation> isAnInstantiation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean isAnInstantiationFor(InferenceVariable v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<ProperUpperBound> isProperUpperBound() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<ProperLowerBound> isProperLowerBound() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Optional<ProperLowerBound> isProperLowerBoundFor(InferenceVariable inferenceVariable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Optional<ProperUpperBound> isProperUpperBoundFor(InferenceVariable inferenceVariable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isADependency() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean isThrowsBoundOn(InferenceVariable inferenceVariable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ///
    /// Other methods
    ///
    public abstract Set<InferenceVariable> usedInferenceVariables();
}
