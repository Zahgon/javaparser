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
package com.github.javaparser.symbolsolver.resolution.typesolvers;

import com.github.javaparser.resolution.TypeSolver;
import com.github.javaparser.resolution.declarations.ResolvedReferenceTypeDeclaration;
import com.github.javaparser.resolution.model.SymbolReference;
import com.github.javaparser.symbolsolver.reflectionmodel.ReflectionFactory;
import com.github.javaparser.symbolsolver.utils.ModuleLayerHelper;
import java.util.*;

/**
 * This TypeSolver wraps a ClassLoader. It can solve all types that the given ClassLoader can load.
 * This is intended to be used with custom classloaders. To support typical cases based on reflection
 * just use the ReflectionTypeSolver
 *
 * @author Federico Tomassetti
 */
public class ClassLoaderTypeSolver implements TypeSolver {

    private TypeSolver parent;

    private ClassLoader classLoader;

    private HashMap<String, Set<String>> modulePackages;

    public ClassLoaderTypeSolver(ClassLoader classLoader) {
        this.classLoader = classLoader;
        this.modulePackages = new HashMap<>();
    }

    /**
     * Create a ClassLoaderTypeSolver with a list of module layers to check when solving types in modules. If
     * moduleLayers is empty, tryToSolveTypeInModule will always return SymbolReference.unsolved
     *
     * @param classLoader the ClassLoader that should be used for type solving
     * @param moduleLayers MUST be {@code Iterable<java.lang.ModuleLayer>}. Object is only used in the signature for
     *                     Java 8 compatibility.
     */
    public ClassLoaderTypeSolver(ClassLoader classLoader, Iterable<Object> moduleLayers) {
        this(classLoader);
        setModulePackagesFromLayers(moduleLayers);
    }

    protected void setModulePackagesFromLayers(Iterable<Object> moduleLayers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TypeSolver getParent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setParent(TypeSolver parent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean filterName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SymbolReference<ResolvedReferenceTypeDeclaration> tryToSolveTypeInModule(String qualifiedModuleName, String simpleTypeName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SymbolReference<ResolvedReferenceTypeDeclaration> tryToSolveType(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
