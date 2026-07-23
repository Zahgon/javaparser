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
package com.github.javaparser.symbolsolver;

import static com.github.javaparser.resolution.Navigator.demandParentNode;
import com.github.javaparser.ast.CompilationUnit;
import com.github.javaparser.ast.Node;
import com.github.javaparser.ast.body.*;
import com.github.javaparser.ast.expr.*;
import com.github.javaparser.ast.stmt.CatchClause;
import com.github.javaparser.ast.stmt.ExplicitConstructorInvocationStmt;
import com.github.javaparser.ast.type.Type;
import com.github.javaparser.ast.type.TypeParameter;
import com.github.javaparser.quality.NotNull;
import com.github.javaparser.resolution.SymbolResolver;
import com.github.javaparser.resolution.TypeSolver;
import com.github.javaparser.resolution.UnsolvedSymbolException;
import com.github.javaparser.resolution.declarations.*;
import com.github.javaparser.resolution.model.SymbolReference;
import com.github.javaparser.resolution.model.Value;
import com.github.javaparser.resolution.types.ResolvedPrimitiveType;
import com.github.javaparser.resolution.types.ResolvedType;
import com.github.javaparser.symbolsolver.javaparsermodel.JavaParserFacade;
import com.github.javaparser.symbolsolver.javaparsermodel.JavaParserFactory;
import com.github.javaparser.symbolsolver.javaparsermodel.declarations.*;
import java.util.Optional;

/**
 * This implementation of the SymbolResolver wraps the functionality of the library to make them easily usable
 * from JavaParser nodes.
 * <p>
 * An instance of this class should be created once and then injected in all the CompilationUnit for which we
 * want to enable symbol resolution. To do so the method inject can be used, or you can use
 * {@link com.github.javaparser.ParserConfiguration#setSymbolResolver(SymbolResolver)} and the parser will do the
 * injection for you.
 *
 * @author Federico Tomassetti
 */
public class JavaSymbolSolver implements SymbolResolver {

    /*
     * add possibility to resolve array.length #1695
     */
    private static class ArrayLengthValueDeclaration implements ResolvedValueDeclaration {

        private static final ArrayLengthValueDeclaration INSTANCE = new ArrayLengthValueDeclaration();

        private ArrayLengthValueDeclaration() {
        }

        @Override
        public String getName() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ResolvedType getType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isArrayLength() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private TypeSolver typeSolver;

    public JavaSymbolSolver(@NotNull TypeSolver typeSolver) {
        this.typeSolver = typeSolver;
    }

    public void inject(CompilationUnit destination) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> T resolveDeclaration(Node node, Class<T> resultClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
     * Resolves constructor or method parameter
     */
    private Optional<ResolvedParameterDeclaration> resolveParameterDeclaration(ResolvedMethodLikeDeclaration resolvedMethodLikeDeclaration, Parameter parameter) {
        for (int i = 0; i < resolvedMethodLikeDeclaration.getNumberOfParams(); i++) {
            if (resolvedMethodLikeDeclaration.getParam(i).getName().equals(parameter.getNameAsString())) {
                return Optional.of(resolvedMethodLikeDeclaration.getParam(i));
            }
        }
        return Optional.empty();
    }

    /*
     * Resolves record parameter
     */
    private Optional<ResolvedParameterDeclaration> resolveParameterDeclaration(ResolvedReferenceTypeDeclaration resolvedReferenceTypeDeclaration, Parameter parameter) {
        ResolvedFieldDeclaration rfd = resolvedReferenceTypeDeclaration.getField(parameter.getNameAsString());
        if (rfd == null)
            return Optional.empty();
        ResolvedParameterDeclaration resolvedParameterDeclaration = new ResolvedParameterDeclaration() {

            @Override
            public ResolvedType getType() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public String getName() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public boolean isVariadic() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        };
        return Optional.of(resolvedParameterDeclaration);
    }

    /*
     * Resolves lambda expression parameters and catch clause parameters
     */
    private Optional<ResolvedParameterDeclaration> resolveParameterDeclaration(Parameter parameter) {
        ResolvedParameterDeclaration resolvedParameterDeclaration = new ResolvedParameterDeclaration() {

            @Override
            public ResolvedType getType() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public String getName() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public boolean isVariadic() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        };
        return Optional.of(resolvedParameterDeclaration);
    }

    @Override
    public <T> T toResolvedType(Type javaparserType, Class<T> resultClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ResolvedType calculateType(Expression expression) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ResolvedReferenceTypeDeclaration toTypeDeclaration(Node node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
