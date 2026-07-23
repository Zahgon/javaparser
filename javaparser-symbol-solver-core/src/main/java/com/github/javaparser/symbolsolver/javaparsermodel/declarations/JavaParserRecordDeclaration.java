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
import com.github.javaparser.ast.body.BodyDeclaration;
import com.github.javaparser.ast.body.MethodDeclaration;
import com.github.javaparser.ast.body.Parameter;
import com.github.javaparser.ast.body.RecordDeclaration;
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
import com.github.javaparser.resolution.types.ResolvedReferenceType;
import com.github.javaparser.resolution.types.ResolvedType;
import com.github.javaparser.symbolsolver.core.resolution.MethodUsageResolutionCapability;
import com.github.javaparser.symbolsolver.core.resolution.SymbolResolutionCapability;
import com.github.javaparser.symbolsolver.core.resolution.TypeVariableResolutionCapability;
import com.github.javaparser.symbolsolver.javaparsermodel.JavaParserFacade;
import com.github.javaparser.symbolsolver.javaparsermodel.JavaParserFactory;
import com.github.javaparser.symbolsolver.logic.AbstractTypeDeclaration;
import com.github.javaparser.symbolsolver.resolution.SymbolSolver;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Heavily based on JavaParserClassDeclaration
 * @author Federico Tomassetti
 */
// TODO: Check all of this
// TODO: This is mostly a copy of JavaParserClassDeclaration. Refactor to reduce code duplication.
public class JavaParserRecordDeclaration extends AbstractTypeDeclaration implements ResolvedRecordDeclaration, MethodResolutionCapability, MethodUsageResolutionCapability, SymbolResolutionCapability {

    ///
    /// Fields
    ///
    private TypeSolver typeSolver;

    private RecordDeclaration wrappedNode;

    private JavaParserTypeAdapter<RecordDeclaration> javaParserTypeAdapter;

    ///
    /// Constructors
    ///
    public JavaParserRecordDeclaration(RecordDeclaration wrappedNode, TypeSolver typeSolver) {
        this.wrappedNode = wrappedNode;
        this.typeSolver = typeSolver;
        this.javaParserTypeAdapter = new JavaParserTypeAdapter<>(wrappedNode, typeSolver);
    }

    ///
    /// Public methods: from Object
    ///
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

    ///
    /// Public methods: fields
    ///
    @Override
    public List<ResolvedFieldDeclaration> getAllFields() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ///
    /// Public methods
    ///
    public SymbolReference<ResolvedMethodDeclaration> solveMethod(String name, List<ResolvedType> parameterTypes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<MethodUsage> solveMethodAsUsage(String name, List<ResolvedType> argumentTypes, Context invocationContext, List<ResolvedType> typeParameters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * This method is deprecated because the context is an implementation detail that should not be exposed.
     * Ideally this method should become private. For this reason all further usages of this method are discouraged.
     */
    @Deprecated
    public Context getContext() {
        return JavaParserFactory.getContext(wrappedNode, typeSolver);
    }

    public ResolvedType getUsage(Node node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<ResolvedReferenceType> getSuperClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<ResolvedReferenceType> getInterfaces() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<ResolvedReferenceType> getAllSuperClasses() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<ResolvedReferenceType> getAllInterfaces() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<ResolvedConstructorDeclaration> getConstructors() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean containsCanonicalConstructor(List<ResolvedConstructorDeclaration> constructors) {
        return constructors.stream().anyMatch(constructor -> {
            if (constructor.getNumberOfParams() != wrappedNode.getParameters().size()) {
                return false;
            }
            for (int i = 0; i < constructor.getNumberOfParams(); i++) {
                if (!constructor.getParam(i).getType().equals(wrappedNode.getParameter(i).getType().resolve())) {
                    return false;
                }
            }
            return true;
        });
    }

    @Override
    public boolean hasDirectlyAnnotation(String canonicalName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
     * Returns a set of the declared annotation on this type
     */
    @Override
    public Set<ResolvedAnnotationDeclaration> getDeclaredAnnotations() {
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
    public boolean canBeAssignedTo(ResolvedReferenceTypeDeclaration other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Resolution should move out of declarations, so that they are pure declarations and the resolution should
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
        String prefix = wrappedNode.getName().asString() + ".";
        if (name.startsWith(prefix) && name.length() > prefix.length()) {
            return new JavaParserRecordDeclaration(this.wrappedNode, typeSolver).solveType(name.substring(prefix.length()));
        }
        return getContext().getParent().orElseThrow(() -> new RuntimeException("Parent context unexpectedly empty.")).solveType(name);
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
    public List<ResolvedReferenceType> getAncestors(boolean acceptIncompleteList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean isAncestor(ResolvedReferenceType candidateAncestor, String ownQualifiedName) {
        Optional<ResolvedReferenceTypeDeclaration> resolvedReferenceTypeDeclaration = candidateAncestor.getTypeDeclaration();
        if (resolvedReferenceTypeDeclaration.isPresent()) {
            ResolvedTypeDeclaration rtd = resolvedReferenceTypeDeclaration.get().asType();
            // do not consider an inner or nested class as an ancestor
            return !rtd.hasInternalType(ownQualifiedName);
        }
        return false;
    }

    @Override
    public Set<ResolvedMethodDeclaration> getDeclaredMethods() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<ResolvedTypeParameterDeclaration> getTypeParameters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RecordDeclaration getWrappedNode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public AccessSpecifier accessSpecifier() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<Node> toAst() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ///
    /// Protected methods
    ///
    @Override
    public Set<ResolvedReferenceTypeDeclaration> internalTypes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<ResolvedReferenceTypeDeclaration> containerType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ///
    /// Private methods
    ///
    private ResolvedReferenceType toReferenceType(ClassOrInterfaceType classOrInterfaceType) {
        String className = classOrInterfaceType.getName().getId();
        if (classOrInterfaceType.getScope().isPresent()) {
            // look for the qualified name (for example class of type Rectangle2D.Double)
            className = classOrInterfaceType.getScope().get().toString() + "." + className;
        }
        // Since this is used to resolve reference to "extended" and "implemented" types, and since these type
        // references
        // should not be resolved against member types of the current type, we resolve based on the context containing
        // the class declaration.
        // TODO: solveType with type arguments
        SymbolReference<ResolvedTypeDeclaration> ref = getContext().getParent().orElseThrow(() -> new RuntimeException("Parent context unexpectedly empty.")).solveType(className);
        // If unable to solve by the class name alone, attempt to qualify it.
        // TODO: solveType with type arguments
        if (!ref.isSolved()) {
            Optional<ClassOrInterfaceType> localScope = classOrInterfaceType.getScope();
            if (localScope.isPresent()) {
                String localName = localScope.get().getName().getId() + "." + classOrInterfaceType.getName().getId();
                ref = getContext().getParent().orElseThrow(() -> new RuntimeException("Parent context unexpectedly empty.")).solveType(localName);
            }
        }
        // If still unable to resolve, throw an exception.
        if (!ref.isSolved()) {
            throw new UnsolvedSymbolException(classOrInterfaceType.getName().getId());
        }
        if (!classOrInterfaceType.getTypeArguments().isPresent()) {
            return new ReferenceTypeImpl(ref.getCorrespondingDeclaration().asReferenceType());
        }
        List<ResolvedType> superClassTypeParameters = classOrInterfaceType.getTypeArguments().get().stream().map(ta -> new LazyType(v -> JavaParserFacade.get(typeSolver).convert(ta, ta))).collect(Collectors.toList());
        return new ReferenceTypeImpl(ref.getCorrespondingDeclaration().asReferenceType(), superClassTypeParameters);
    }

    public static class ImplicitGetterMethod implements ResolvedMethodDeclaration, TypeVariableResolutionCapability {

        private Parameter correspondingParameter;

        private RecordDeclaration recordDeclaration;

        private TypeSolver typeSolver;

        public ImplicitGetterMethod(Parameter correspondingParameter, RecordDeclaration recordDeclaration, TypeSolver typeSolver) {
            this.correspondingParameter = correspondingParameter;
            this.recordDeclaration = recordDeclaration;
            this.typeSolver = typeSolver;
        }

        @Override
        public AccessSpecifier accessSpecifier() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String getName() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ResolvedType getReturnType() {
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
        public String toDescriptor() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ResolvedReferenceTypeDeclaration declaringType() {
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

        @Override
        public int getNumberOfSpecifiedExceptions() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ResolvedType getSpecifiedException(int index) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public List<ResolvedTypeParameterDeclaration> getTypeParameters() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public MethodUsage resolveTypeVariables(Context context, List<ResolvedType> parameterTypes) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Optional<Node> toAst() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class CanonicalRecordConstructor implements ResolvedConstructorDeclaration {

        private RecordDeclaration recordDeclaration;

        private TypeSolver typeSolver;

        public CanonicalRecordConstructor(RecordDeclaration recordDeclaration, TypeSolver typeSolver) {
            this.recordDeclaration = recordDeclaration;
            this.typeSolver = typeSolver;
        }

        @Override
        public AccessSpecifier accessSpecifier() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ResolvedReferenceTypeDeclaration declaringType() {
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

        @Override
        public int getNumberOfSpecifiedExceptions() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ResolvedType getSpecifiedException(int index) {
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
    }
}
