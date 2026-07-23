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
package com.github.javaparser.symbolsolver.javaparsermodel.declarations;

import com.github.javaparser.ast.AccessSpecifier;
import com.github.javaparser.ast.Node;
import com.github.javaparser.ast.body.EnumDeclaration;
import com.github.javaparser.ast.type.ClassOrInterfaceType;
import com.github.javaparser.resolution.Context;
import com.github.javaparser.resolution.MethodUsage;
import com.github.javaparser.resolution.TypeSolver;
import com.github.javaparser.resolution.UnsolvedSymbolException;
import com.github.javaparser.resolution.declarations.*;
import com.github.javaparser.resolution.logic.MethodResolutionCapability;
import com.github.javaparser.resolution.model.SymbolReference;
import com.github.javaparser.resolution.model.typesystem.LazyType;
import com.github.javaparser.resolution.model.typesystem.ReferenceTypeImpl;
import com.github.javaparser.resolution.types.ResolvedArrayType;
import com.github.javaparser.resolution.types.ResolvedReferenceType;
import com.github.javaparser.resolution.types.ResolvedType;
import com.github.javaparser.resolution.types.parametrization.ResolvedTypeParametersMap;
import com.github.javaparser.symbolsolver.core.resolution.MethodUsageResolutionCapability;
import com.github.javaparser.symbolsolver.core.resolution.SymbolResolutionCapability;
import com.github.javaparser.symbolsolver.core.resolution.TypeVariableResolutionCapability;
import com.github.javaparser.symbolsolver.javaparsermodel.JavaParserFacade;
import com.github.javaparser.symbolsolver.javaparsermodel.JavaParserFactory;
import com.github.javaparser.symbolsolver.logic.AbstractTypeDeclaration;
import com.github.javaparser.symbolsolver.reflectionmodel.ReflectionFactory;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author Federico Tomassetti
 */
public class JavaParserEnumDeclaration extends AbstractTypeDeclaration implements ResolvedEnumDeclaration, MethodResolutionCapability, MethodUsageResolutionCapability, SymbolResolutionCapability {

    private static final String VALUES = "values";

    private static final String VALUE_OF = "valueOf";

    private TypeSolver typeSolver;

    private EnumDeclaration wrappedNode;

    private JavaParserTypeAdapter<com.github.javaparser.ast.body.EnumDeclaration> javaParserTypeAdapter;

    public JavaParserEnumDeclaration(com.github.javaparser.ast.body.EnumDeclaration wrappedNode, TypeSolver typeSolver) {
        this.wrappedNode = wrappedNode;
        this.typeSolver = typeSolver;
        this.javaParserTypeAdapter = new JavaParserTypeAdapter<>(wrappedNode, typeSolver);
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Set<ResolvedMethodDeclaration> getDeclaredMethods() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Context getContext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isField() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isParameter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasDirectlyAnnotation(String canonicalName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean canBeAssignedTo(ResolvedReferenceTypeDeclaration other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isInterface() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getPackageName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getClassName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getQualifiedName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isAssignableBy(ResolvedReferenceTypeDeclaration other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isAssignableBy(ResolvedType type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isTypeParameter() {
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
    public Optional<MethodUsage> solveMethodAsUsage(String name, List<ResolvedType> argumentTypes, Context invokationContext, List<ResolvedType> typeParameters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SymbolReference<ResolvedMethodDeclaration> solveMethod(String name, List<ResolvedType> argumentsTypes, boolean staticOnly) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SymbolReference<? extends ResolvedValueDeclaration> solveSymbol(String name, TypeSolver typeSolver) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<ResolvedFieldDeclaration> getAllFields() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<ResolvedReferenceType> getAncestors(boolean acceptIncompleteList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private ResolvedReferenceType toReferenceType(ClassOrInterfaceType classOrInterfaceType) {
        String className = classOrInterfaceType.getName().getId();
        if (classOrInterfaceType.getScope().isPresent()) {
            // look for the qualified name (for example class of type Rectangle2D.Double)
            className = classOrInterfaceType.getScope().get().toString() + "." + className;
        }
        SymbolReference<ResolvedTypeDeclaration> ref = solveType(className);
        if (!ref.isSolved()) {
            throw new UnsolvedSymbolException(classOrInterfaceType.getName().getId());
        }
        if (!classOrInterfaceType.getTypeArguments().isPresent()) {
            return new ReferenceTypeImpl(ref.getCorrespondingDeclaration().asReferenceType());
        }
        List<ResolvedType> superClassTypeParameters = classOrInterfaceType.getTypeArguments().get().stream().map(ta -> new LazyType(v -> JavaParserFacade.get(typeSolver).convert(ta, ta))).collect(Collectors.toList());
        return new ReferenceTypeImpl(ref.getCorrespondingDeclaration().asReferenceType(), superClassTypeParameters);
    }

    /**
     * This method is deprecated because it receives the TypesSolver as a parameter.
     * Eventually we would like to remove all usages of TypeSolver as a parameter.
     *
     * Also, resolution should move out of declarations, so that they are pure declarations and the resolution should
     * work for JavaParser, Reflection and Javassist classes in the same way and not be specific to the three
     * implementations.
     */
    @Deprecated
    public SymbolReference<ResolvedTypeDeclaration> solveType(String name) {
        if (this.wrappedNode.getName().getId().equals(name)) {
            return SymbolReference.solved(this);
        }
        SymbolReference<ResolvedTypeDeclaration> ref = javaParserTypeAdapter.solveType(name);
        if (ref.isSolved()) {
            return ref;
        }
        return getContext().getParent().orElseThrow(() -> new RuntimeException("Parent context unexpectedly empty.")).solveType(name);
    }

    @Override
    public List<ResolvedTypeParameterDeclaration> getTypeParameters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public com.github.javaparser.ast.body.EnumDeclaration getWrappedNode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<ResolvedEnumConstantDeclaration> getEnumConstants() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Needed by ContextHelper
     *
     * An implicitly declared method {@code public static E[] values()}, which returns an array containing the
     * enum constants of {@code E}, in the same order as they appear in the body of the declaration of E.
     *
     * @see <a href="https://docs.oracle.com/javase/specs/jls/se7/html/jls-8.html#jls-8.9.2">https://docs.oracle.com/javase/specs/jls/se7/html/jls-8.html#jls-8.9.2</a>
     * @see <a href="https://docs.oracle.com/javase/specs/jls/se8/html/jls-8.html#jls-8.9.3">https://docs.oracle.com/javase/specs/jls/se8/html/jls-8.html#jls-8.9.3</a>
     * @see <a href="https://docs.oracle.com/javase/specs/jls/se8/html/jls-14.html#jls-8.9.3">https://docs.oracle.com/javase/specs/jls/se8/html/jls-14.html#jls-8.9.3</a>
     */
    public static class ValuesMethod implements ResolvedMethodDeclaration, TypeVariableResolutionCapability {

        private JavaParserEnumDeclaration enumDeclaration;

        private TypeSolver typeSolver;

        public ValuesMethod(JavaParserEnumDeclaration enumDeclaration, TypeSolver typeSolver) {
            this.enumDeclaration = enumDeclaration;
            this.typeSolver = typeSolver;
        }

        @Override
        public ResolvedReferenceTypeDeclaration declaringType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ResolvedType getReturnType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int getNumberOfParams() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ResolvedParameterDeclaration getParam(int i) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public MethodUsage getUsage(Node node) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public MethodUsage resolveTypeVariables(Context context, List<ResolvedType> parameterTypes) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isAbstract() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isDefaultMethod() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isStatic() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String getName() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public List<ResolvedTypeParameterDeclaration> getTypeParameters() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public AccessSpecifier accessSpecifier() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int getNumberOfSpecifiedExceptions() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ResolvedType getSpecifiedException(int index) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Optional<Node> toAst() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String toDescriptor() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Needed by ContextHelper
     * An implicitly declared method {@code public static E valueOf(String name)}, which returns the
     * enum constant of {@code E} with the specified name.
     *
     * @see <a href="https://docs.oracle.com/javase/specs/jls/se7/html/jls-8.html#jls-8.9.2">https://docs.oracle.com/javase/specs/jls/se7/html/jls-8.html#jls-8.9.2</a>
     * @see <a href="https://docs.oracle.com/javase/specs/jls/se8/html/jls-8.html#jls-8.9.3">https://docs.oracle.com/javase/specs/jls/se8/html/jls-8.html#jls-8.9.3</a>
     * @see <a href="https://docs.oracle.com/javase/specs/jls/se8/html/jls-14.html#jls-8.9.3">https://docs.oracle.com/javase/specs/jls/se8/html/jls-14.html#jls-8.9.3</a>
     */
    public static class ValueOfMethod implements ResolvedMethodDeclaration, TypeVariableResolutionCapability {

        private JavaParserEnumDeclaration enumDeclaration;

        private TypeSolver typeSolver;

        public ValueOfMethod(JavaParserEnumDeclaration enumDeclaration, TypeSolver typeSolver) {
            this.enumDeclaration = enumDeclaration;
            this.typeSolver = typeSolver;
        }

        @Override
        public ResolvedReferenceTypeDeclaration declaringType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ResolvedType getReturnType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int getNumberOfParams() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ResolvedParameterDeclaration getParam(int i) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public MethodUsage getUsage(Node node) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public MethodUsage resolveTypeVariables(Context context, List<ResolvedType> parameterTypes) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isAbstract() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isDefaultMethod() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isStatic() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String getName() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public List<ResolvedTypeParameterDeclaration> getTypeParameters() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public AccessSpecifier accessSpecifier() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int getNumberOfSpecifiedExceptions() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ResolvedType getSpecifiedException(int index) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Optional<Node> toAst() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String toDescriptor() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    @Override
    public AccessSpecifier accessSpecifier() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Set<ResolvedReferenceTypeDeclaration> internalTypes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<ResolvedReferenceTypeDeclaration> containerType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<ResolvedConstructorDeclaration> getConstructors() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<Node> toAst() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
