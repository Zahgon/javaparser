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

import static com.github.javaparser.resolution.Navigator.demandParentNode;
import static com.github.javaparser.resolution.model.SymbolReference.solved;
import static com.github.javaparser.resolution.model.SymbolReference.unsolved;
import com.github.javaparser.ast.CompilationUnit;
import com.github.javaparser.ast.DataKey;
import com.github.javaparser.ast.Node;
import com.github.javaparser.ast.NodeList;
import com.github.javaparser.ast.body.*;
import com.github.javaparser.ast.expr.*;
import com.github.javaparser.ast.stmt.ExplicitConstructorInvocationStmt;
import com.github.javaparser.ast.stmt.ForEachStmt;
import com.github.javaparser.ast.stmt.ReturnStmt;
import com.github.javaparser.ast.type.Type;
import com.github.javaparser.resolution.*;
import com.github.javaparser.resolution.declarations.*;
import com.github.javaparser.resolution.logic.ConstructorResolutionLogic;
import com.github.javaparser.resolution.logic.MethodResolutionLogic;
import com.github.javaparser.resolution.model.LambdaArgumentTypePlaceholder;
import com.github.javaparser.resolution.model.SymbolReference;
import com.github.javaparser.resolution.model.typesystem.ReferenceTypeImpl;
import com.github.javaparser.resolution.types.ResolvedReferenceType;
import com.github.javaparser.resolution.types.ResolvedType;
import com.github.javaparser.symbolsolver.JavaSymbolSolver;
import com.github.javaparser.symbolsolver.javaparsermodel.contexts.FieldAccessContext;
import com.github.javaparser.symbolsolver.javaparsermodel.declarations.JavaParserAnonymousClassDeclaration;
import com.github.javaparser.symbolsolver.javaparsermodel.declarations.JavaParserEnumDeclaration;
import com.github.javaparser.symbolsolver.resolution.SymbolSolver;
import com.github.javaparser.symbolsolver.resolution.typesolvers.ReflectionTypeSolver;
import com.github.javaparser.utils.Log;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Class to be used by final users to solve symbols for JavaParser ASTs.
 *
 * @author Federico Tomassetti
 */
public class JavaParserFacade {

    // Start of static class
    private static final DataKey<ResolvedType> TYPE_WITH_LAMBDAS_RESOLVED = new DataKey<ResolvedType>() {
    };

    private static final DataKey<ResolvedType> TYPE_WITHOUT_LAMBDAS_RESOLVED = new DataKey<ResolvedType>() {
    };

    private static final Map<TypeSolver, JavaParserFacade> instances = new WeakHashMap<>();

    private static final String JAVA_LANG_STRING = String.class.getCanonicalName();

    public static synchronized JavaParserFacade get(TypeSolver typeSolver) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void clearInstances() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // End of static class
    private final TypeSolver typeSolver;

    private final TypeExtractor typeExtractor;

    private final Solver symbolSolver;

    private final SymbolResolver symbolResolver;

    private FailureHandler failureHandler;

    private JavaParserFacade(TypeSolver typeSolver) {
        this.typeSolver = typeSolver.getRoot();
        this.symbolSolver = new SymbolSolver(typeSolver);
        this.typeExtractor = new TypeExtractor(this.typeSolver, this);
        this.failureHandler = new FailureHandler();
        this.symbolResolver = new JavaSymbolSolver(this.typeSolver);
    }

    public TypeSolver getTypeSolver() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Solver getSymbolSolver() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SymbolReference<? extends ResolvedValueDeclaration> solve(NameExpr nameExpr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SymbolReference<? extends ResolvedValueDeclaration> solve(SimpleName nameExpr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SymbolReference<? extends ResolvedValueDeclaration> solve(Expression expr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SymbolReference<ResolvedMethodDeclaration> solve(MethodCallExpr methodCallExpr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SymbolReference<ResolvedMethodDeclaration> solve(MethodReferenceExpr methodReferenceExpr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SymbolReference<ResolvedConstructorDeclaration> solve(ObjectCreationExpr objectCreationExpr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SymbolReference<ResolvedConstructorDeclaration> solve(ExplicitConstructorInvocationStmt explicitConstructorInvocationStmt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SymbolReference<ResolvedConstructorDeclaration> solve(ExplicitConstructorInvocationStmt explicitConstructorInvocationStmt, boolean solveLambdas) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SymbolReference<ResolvedTypeDeclaration> solve(ThisExpr node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SymbolReference<ResolvedConstructorDeclaration> solve(ObjectCreationExpr objectCreationExpr, boolean solveLambdas) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void solveArguments(Node node, NodeList<Expression> args, boolean solveLambdas, List<ResolvedType> argumentTypes, List<LambdaArgumentTypePlaceholder> placeholders) {
        int i = 0;
        for (Expression parameterValue : args) {
            while (parameterValue instanceof EnclosedExpr) {
                parameterValue = ((EnclosedExpr) parameterValue).getInner();
            }
            // In order to resolve a call with a lambda expr as an argument, the functional interface implemented
            // by that lambda must be determined. This is done by collecting the candidate functional methods in
            // scope and then excluding non-applicable methods if any of the following hold:
            //   1. The lambda and the candidate method do not have the same number of arguments/parameters
            //   2. The lambda has an explicit empty/void return statement `return;` in the body block, but the
            //      candidate method has a non-void return type.
            //   3. The lambda has an explicit non-void return statement, e.g. `return x;`, but the candidate
            //      method has a void return type.
            // For JavaParser to be able to perform the same filtering, we need to keep track of the number of
            // arguments to the lambda, as well as whether there is an explicit void/non-void return statement,
            // so this information is added to the `LambdaArgumentTypePlaceholder` in the block below.
            if (parameterValue.isLambdaExpr()) {
                LambdaExpr lambdaExpr = parameterValue.asLambdaExpr();
                Optional<Boolean> bodyBlockHasExplicitNonVoidReturn;
                if (!lambdaExpr.getBody().isBlockStmt()) {
                    bodyBlockHasExplicitNonVoidReturn = Optional.empty();
                } else {
                    Optional<ReturnStmt> explicitReturn = lambdaExpr.getBody().findFirst(ReturnStmt.class);
                    if (explicitReturn.isPresent()) {
                        bodyBlockHasExplicitNonVoidReturn = Optional.of(explicitReturn.get().getExpression().isPresent());
                    } else {
                        bodyBlockHasExplicitNonVoidReturn = Optional.of(false);
                    }
                }
                LambdaArgumentTypePlaceholder placeholder = new LambdaArgumentTypePlaceholder(i, lambdaExpr.getParameters().size(), bodyBlockHasExplicitNonVoidReturn);
                argumentTypes.add(placeholder);
                placeholders.add(placeholder);
            } else if (parameterValue.isMethodReferenceExpr()) {
                LambdaArgumentTypePlaceholder placeholder = new LambdaArgumentTypePlaceholder(i);
                argumentTypes.add(placeholder);
                placeholders.add(placeholder);
            } else {
                try {
                    argumentTypes.add(JavaParserFacade.get(typeSolver).getType(parameterValue, solveLambdas));
                } catch (Exception e) {
                    throw failureHandler.handle(e, String.format("Unable to calculate the type of a parameter of a method call. Method call: %s, Parameter: %s", node, parameterValue));
                }
            }
            i++;
        }
    }

    public SymbolReference<ResolvedMethodDeclaration> solve(MethodCallExpr methodCallExpr, boolean solveLambdas) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SymbolReference<ResolvedMethodDeclaration> solve(MethodReferenceExpr methodReferenceExpr, boolean solveLambdas) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SymbolReference<ResolvedAnnotationDeclaration> solve(AnnotationExpr annotationExpr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SymbolReference<ResolvedValueDeclaration> solve(FieldAccessExpr fieldAccessExpr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ResolvedType getType(Node node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
     * Returns the resolved Type of the {@code Node}. If the node is a method call
     * expression and the flag activates lambda expression resolution, the type
     * of the arguments to the expression are looked up beforehand so that the type
     * resolution is as relevant as possible.
     */
    public ResolvedType getType(Node node, boolean solveLambdas) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MethodUsage toMethodUsage(MethodReferenceExpr methodReferenceExpr, List<ResolvedType> paramTypes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ResolvedType getBinaryTypeConcrete(Node left, Node right, boolean solveLambdas, BinaryExpr.Operator operator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Should return more like a TypeApplication: a TypeDeclaration and possible typeParametersValues or array
     * modifiers.
     */
    private ResolvedType getTypeConcrete(Node node, boolean solveLambdas) {
        if (node == null)
            throw new IllegalArgumentException();
        return node.accept(typeExtractor, solveLambdas);
    }

    protected TypeDeclaration<?> findContainingTypeDecl(Node node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Node findContainingTypeDeclOrObjectCreationExpr(Node node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Node findContainingTypeDeclOrObjectCreationExpr(Node node, String className) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ResolvedType convertToUsage(Type type, Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ResolvedType convertToUsage(Type type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Optional<ForEachStmt> forEachStmtWithVariableDeclarator(VariableDeclarator variableDeclarator) {
        Optional<Node> node = variableDeclarator.getParentNode();
        if (!node.isPresent() || !(node.get() instanceof VariableDeclarationExpr)) {
            return Optional.empty();
        }
        node = node.get().getParentNode();
        if (!node.isPresent() || !(node.get() instanceof ForEachStmt)) {
            return Optional.empty();
        }
        return Optional.of((ForEachStmt) node.get());
    }

    public ResolvedType convert(Type type, Node node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ResolvedType convert(Type type, Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MethodUsage solveMethodAsUsage(MethodCallExpr call) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ResolvedReferenceTypeDeclaration getTypeDeclaration(Node node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ResolvedReferenceTypeDeclaration getTypeDeclaration(ClassOrInterfaceDeclaration classOrInterfaceDeclaration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ResolvedType getTypeOfThisIn(Node node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ResolvedReferenceTypeDeclaration getTypeDeclaration(TypeDeclaration<?> typeDeclaration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Convert a {@link Class} into the corresponding {@link ResolvedType}.
     *
     * @param clazz The class to be converted.
     *
     * @return The class resolved.
     *
     * @deprecated instead consider SymbolSolver.classToResolvedType(Class<?> clazz)
     */
    @Deprecated
    public ResolvedType classToResolvedType(Class<?> clazz) {
        Solver symbolSolver = new SymbolSolver(new ReflectionTypeSolver());
        return symbolSolver.classToResolvedType(clazz);
    }
}
