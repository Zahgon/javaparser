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
package com.github.javaparser.symbolsolver.resolution;

import com.github.javaparser.ast.Node;
import com.github.javaparser.ast.type.ClassOrInterfaceType;
import com.github.javaparser.ast.type.Type;
import com.github.javaparser.resolution.*;
import com.github.javaparser.resolution.declarations.ResolvedMethodDeclaration;
import com.github.javaparser.resolution.declarations.ResolvedReferenceTypeDeclaration;
import com.github.javaparser.resolution.declarations.ResolvedTypeDeclaration;
import com.github.javaparser.resolution.declarations.ResolvedValueDeclaration;
import com.github.javaparser.resolution.model.SymbolReference;
import com.github.javaparser.resolution.model.Value;
import com.github.javaparser.resolution.model.typesystem.ReferenceTypeImpl;
import com.github.javaparser.resolution.types.ResolvedPrimitiveType;
import com.github.javaparser.resolution.types.ResolvedType;
import com.github.javaparser.symbolsolver.core.resolution.SymbolResolutionCapability;
import com.github.javaparser.symbolsolver.javaparsermodel.JavaParserFactory;
import com.github.javaparser.symbolsolver.javaparsermodel.declarations.JavaParserClassDeclaration;
import com.github.javaparser.symbolsolver.javaparsermodel.declarations.JavaParserInterfaceDeclaration;
import com.github.javaparser.symbolsolver.reflectionmodel.ReflectionAnnotationDeclaration;
import com.github.javaparser.symbolsolver.reflectionmodel.ReflectionClassDeclaration;
import com.github.javaparser.symbolsolver.reflectionmodel.ReflectionEnumDeclaration;
import com.github.javaparser.symbolsolver.reflectionmodel.ReflectionInterfaceDeclaration;
import java.util.List;
import java.util.Optional;

/**
 * @author Federico Tomassetti
 */
public class SymbolSolver implements Solver {

    private final TypeSolver typeSolver;

    public SymbolSolver(TypeSolver typeSolver) {
        if (typeSolver == null) {
            throw new IllegalArgumentException("Missing Parameter - Cannot initialise a SymbolSolver, without a way to solve types.");
        }
        this.typeSolver = typeSolver;
    }

    @Override
    public SymbolReference<? extends ResolvedValueDeclaration> solveSymbol(String name, Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SymbolReference<? extends ResolvedValueDeclaration> solveSymbol(String name, Node node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<Value> solveSymbolAsValue(String name, Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<Value> solveSymbolAsValue(String name, Node node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SymbolReference<? extends ResolvedTypeDeclaration> solveType(String name, Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SymbolReference<? extends ResolvedTypeDeclaration> solveType(String name, Node node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public MethodUsage solveMethod(String methodName, List<ResolvedType> argumentsTypes, Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public MethodUsage solveMethod(String methodName, List<ResolvedType> argumentsTypes, Node node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ResolvedTypeDeclaration solveType(Type type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ResolvedType solveTypeUsage(String name, Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SymbolReference<? extends ResolvedValueDeclaration> solveSymbolInType(ResolvedTypeDeclaration typeDeclaration, String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Try to solve a symbol just in the declaration, it does not delegate to the container.
     *
     * @deprecated Similarly to solveType this should eventually disappear as the symbol resolution logic should be more general
     * and do not be specific to JavaParser classes like in this case.
     */
    @Override
    @Deprecated
    public SymbolReference<ResolvedTypeDeclaration> solveTypeInType(ResolvedTypeDeclaration typeDeclaration, String name) {
        if (typeDeclaration instanceof JavaParserClassDeclaration) {
            return ((JavaParserClassDeclaration) typeDeclaration).solveType(name);
        }
        if (typeDeclaration instanceof JavaParserInterfaceDeclaration) {
            return ((JavaParserInterfaceDeclaration) typeDeclaration).solveType(name);
        }
        return SymbolReference.unsolved();
    }

    public ResolvedType classToResolvedType(Class<?> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
