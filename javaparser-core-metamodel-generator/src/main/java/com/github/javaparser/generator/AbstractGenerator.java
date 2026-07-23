/*
 * Copyright (C) 2007-2010 Júlio Vilmar Gesser.
 * Copyright (C) 2011, 2013-2026 The JavaParser Team.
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
package com.github.javaparser.generator;

import static com.github.javaparser.ast.NodeList.toNodeList;
import static com.github.javaparser.utils.CodeGenerationUtils.f;
import com.github.javaparser.ParseResult;
import com.github.javaparser.Problem;
import com.github.javaparser.StaticJavaParser;
import com.github.javaparser.ast.CompilationUnit;
import com.github.javaparser.ast.Generated;
import com.github.javaparser.ast.Node;
import com.github.javaparser.ast.NodeList;
import com.github.javaparser.ast.body.*;
import com.github.javaparser.ast.comments.Comment;
import com.github.javaparser.ast.comments.JavadocComment;
import com.github.javaparser.ast.expr.AnnotationExpr;
import com.github.javaparser.ast.expr.Expression;
import com.github.javaparser.ast.expr.StringLiteralExpr;
import com.github.javaparser.ast.nodeTypes.NodeWithAnnotations;
import com.github.javaparser.ast.stmt.Statement;
import com.github.javaparser.ast.stmt.SwitchStmt;
import com.github.javaparser.printer.lexicalpreservation.LexicalPreservingPrinter;
import com.github.javaparser.utils.Log;
import com.github.javaparser.utils.SourceRoot;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * A general pattern that the generators in this module will follow.
 */
public abstract class AbstractGenerator {

    protected static final String COPYRIGHT_NOTICE_JP_CORE = "\n" + " * Copyright (C) 2007-2010 Júlio Vilmar Gesser.\n" + " * Copyright (C) 2011, 2013-2026 The JavaParser Team.\n" + " *\n" + " * This file is part of JavaParser.\n" + " *\n" + " * JavaParser can be used either under the terms of\n" + " * a) the GNU Lesser General Public License as published by\n" + " *     the Free Software Foundation, either version 3 of the License, or\n" + " *     (at your option) any later version.\n" + " * b) the terms of the Apache License\n" + " *\n" + " * You should have received a copy of both licenses in LICENCE.LGPL and\n" + " * LICENCE.APACHE. Please refer to those files for details.\n" + " *\n" + " * JavaParser is distributed in the hope that it will be useful,\n" + " * but WITHOUT ANY WARRANTY; without even the implied warranty of\n" + " * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the\n" + " * GNU Lesser General Public License for more details.\n" + " ";

    protected static final String COPYRIGHT_NOTICE_JP_SS = "\n" + " * Copyright (C) 2015-2016 Federico Tomassetti\n" + " * Copyright (C) 2017-2026 The JavaParser Team.\n" + " *\n" + " * This file is part of JavaParser.\n" + " *\n" + " * JavaParser can be used either under the terms of\n" + " * a) the GNU Lesser General Public License as published by\n" + " *     the Free Software Foundation, either version 3 of the License, or\n" + " *     (at your option) any later version.\n" + " * b) the terms of the Apache License\n" + " *\n" + " * You should have received a copy of both licenses in LICENCE.LGPL and\n" + " * LICENCE.APACHE. Please refer to those files for details.\n" + " *\n" + " * JavaParser is distributed in the hope that it will be useful,\n" + " * but WITHOUT ANY WARRANTY; without even the implied warranty of\n" + " * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the\n" + " * GNU Lesser General Public License for more details.\n" + " ";

    protected final SourceRoot sourceRoot;

    protected AbstractGenerator(SourceRoot sourceRoot) {
        this.sourceRoot = sourceRoot;
    }

    private void addOrReplaceMethod(ClassOrInterfaceDeclaration containingClassOrInterface, CallableDeclaration<?> callable, Runnable onNoExistingMethod) {
        List<CallableDeclaration<?>> existingMatchingCallables = containingClassOrInterface.getCallablesWithSignature(callable.getSignature());
        if (existingMatchingCallables.isEmpty()) {
            // A matching callable exists -- will now normally add/insert.
            onNoExistingMethod.run();
        } else {
            // A matching callable doe NOT exist -- will now normally replace.
            if (existingMatchingCallables.size() > 1) {
                throw new AssertionError(f("Wanted to regenerate a method with signature %s in %s, but found more than one, and unable to disambiguate.", callable.getSignature(), containingClassOrInterface.getNameAsString()));
            }
            final CallableDeclaration<?> existingCallable = existingMatchingCallables.get(0);
            // Attempt to retain any existing javadoc.
            // TODO: Confirm what is done with normal comments...
            Optional<JavadocComment> callableJavadocComment = callable.getJavadocComment();
            Optional<JavadocComment> existingCallableJavadocComment = existingCallable.getJavadocComment();
            Optional<Comment> callableComment = callable.getComment();
            Optional<Comment> existingCallableComment = existingCallable.getComment();
            callable.setComment(callableComment.orElseGet(() -> existingCallable.getComment().orElse(null)));
            //
            // callable.setJavadocComment(callableJavadocComment.orElse(existingCallableJavadocComment.orElse(null)));
            // Mark the method as having been fully/partially generated.
            annotateGenerated(callable);
            if (callable.isMethodDeclaration()) {
                // We want the methods that we generate/insert to be pretty printed.
                MethodDeclaration prettyMethodDeclaration = prettyPrint(callable.asMethodDeclaration(), "    ");
                // Do the replacement.
                containingClassOrInterface.getMembers().replace(existingCallable, prettyMethodDeclaration);
            } else {
                // TODO: Unable to parse a constructor directly...?
                // Do the replacement.
                containingClassOrInterface.getMembers().replace(existingCallable, callable);
            }
        }
    }

    protected void addOrReplaceWhenSameSignature(ClassOrInterfaceDeclaration containingClassOrInterface, CallableDeclaration<?> callable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void after() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param node       The node to which the annotation will be added.
     * @param annotation The annotation to be added to the given node.
     * @param content    Where an annotation has content, it is passed here (otherwise null).
     * @param <T>        Only accept nodes which accept annotations.
     */
    private <T extends NodeWithAnnotations<?>> void annotate(T node, Class<?> annotation, Expression content) {
        NodeList<AnnotationExpr> annotations = node.getAnnotations().stream().filter(a -> !a.getNameAsString().equals(annotation.getSimpleName())).collect(toNodeList());
        node.setAnnotations(annotations);
        if (content != null) {
            node.addSingleMemberAnnotation(annotation.getSimpleName(), content);
        } else {
            node.addMarkerAnnotation(annotation.getSimpleName());
        }
        // The annotation class will normally need to be imported.
        node.tryAddImportToParentCompilationUnit(annotation);
    }

    protected <T extends Node & NodeWithAnnotations<?>> void annotateGenerated(T node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected <T extends Node & NodeWithAnnotations<?>> void removeAnnotation(T node, Class<?> annotation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected <T extends Node & NodeWithAnnotations<?>> void removeGenerated(T node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void removeAnnotationImportIfUnused(CompilationUnit compilationUnit, Class<?> annotation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void annotateOverridden(MethodDeclaration method) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected <T extends NodeWithAnnotations<?>> void annotateSuppressWarnings(T node, String warningType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void removeMethodWithSameSignature(ClassOrInterfaceDeclaration containingClassOrInterface, CallableDeclaration<?> callable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void replaceWhenSameSignature(ClassOrInterfaceDeclaration containingClassOrInterface, CallableDeclaration<?> callable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected List<CompilationUnit> getParsedCompilationUnitsFromSourceRoot(SourceRoot sourceRoot) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected MethodDeclaration prettyPrint(MethodDeclaration methodDeclaration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected MethodDeclaration prettyPrint(MethodDeclaration methodDeclaration, String indent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected EnumDeclaration prettyPrint(EnumDeclaration enumDeclaration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected EnumDeclaration prettyPrint(EnumDeclaration enumDeclaration, String indent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected SwitchStmt prettyPrint(SwitchStmt switchStmt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected SwitchStmt prettyPrint(SwitchStmt switchStmt, String indent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
