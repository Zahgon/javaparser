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
package com.github.javaparser;

import com.github.javaparser.ast.CompilationUnit;
import com.github.javaparser.ast.ImportDeclaration;
import com.github.javaparser.ast.Node;
import com.github.javaparser.ast.PackageDeclaration;
import com.github.javaparser.ast.body.BodyDeclaration;
import com.github.javaparser.ast.body.MethodDeclaration;
import com.github.javaparser.ast.body.Parameter;
import com.github.javaparser.ast.body.TypeDeclaration;
import com.github.javaparser.ast.expr.*;
import com.github.javaparser.ast.modules.ModuleDeclaration;
import com.github.javaparser.ast.modules.ModuleDirective;
import com.github.javaparser.ast.stmt.BlockStmt;
import com.github.javaparser.ast.stmt.ExplicitConstructorInvocationStmt;
import com.github.javaparser.ast.stmt.Statement;
import com.github.javaparser.ast.type.ClassOrInterfaceType;
import com.github.javaparser.ast.type.Type;
import com.github.javaparser.ast.type.TypeParameter;
import com.github.javaparser.javadoc.Javadoc;
import com.github.javaparser.quality.NotNull;
import com.github.javaparser.quality.Preconditions;
import java.io.*;
import java.nio.charset.Charset;
import java.nio.file.Path;

/**
 * A simpler, static API than {@link JavaParser}.
 */
public final class StaticJavaParser {

    // use ThreadLocal to resolve possible concurrency issues.
    private static final ThreadLocal<ParserConfiguration> localConfiguration = ThreadLocal.withInitial(ParserConfiguration::new);

    /**
     * Get the configuration for the parse... methods. Deprecated method.
     *
     * @deprecated use {@link #getParserConfiguration()} instead
     */
    @Deprecated
    public static ParserConfiguration getConfiguration() {
        return getParserConfiguration();
    }

    public static ParserConfiguration getParserConfiguration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setConfiguration(@NotNull ParserConfiguration configuration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the Java code contained in the {@link InputStream} and returns a
     * {@link CompilationUnit} that represents it.
     *
     * @param in {@link InputStream} containing Java source code. It will be closed after parsing.
     * @param encoding encoding of the source code
     * @return CompilationUnit representing the Java source code
     * @throws ParseProblemException if the source code has parser errors
     * @deprecated set the encoding in the {@link ParserConfiguration}
     */
    @Deprecated
    public static CompilationUnit parse(@NotNull final InputStream in, @NotNull Charset encoding) {
        Preconditions.checkNotNull(in, "Parameter in can't be null.");
        Preconditions.checkNotNull(encoding, "Parameter encoding can't be null.");
        return handleResult(newParser().parse(in, encoding));
    }

    public static CompilationUnit parse(@NotNull final InputStream in) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the Java code contained in a {@link File} and returns a
     * {@link CompilationUnit} that represents it.
     *
     * @param file {@link File} containing Java source code. It will be closed after parsing.
     * @param encoding encoding of the source code
     * @return CompilationUnit representing the Java source code
     * @throws ParseProblemException if the source code has parser errors
     * @throws FileNotFoundException the file was not found
     * @deprecated set the encoding in the {@link ParserConfiguration}
     */
    @Deprecated
    public static CompilationUnit parse(@NotNull final File file, @NotNull final Charset encoding) throws FileNotFoundException {
        Preconditions.checkNotNull(file, "Parameter file can't be null.");
        Preconditions.checkNotNull(encoding, "Parameter encoding can't be null.");
        return handleResult(newParser().parse(file, encoding));
    }

    public static CompilationUnit parse(@NotNull final File file) throws FileNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the Java code contained in a file and returns a
     * {@link CompilationUnit} that represents it.
     *
     * @param path path to a file containing Java source code
     * @param encoding encoding of the source code
     * @return CompilationUnit representing the Java source code
     * @throws IOException the path could not be accessed
     * @throws ParseProblemException if the source code has parser errors
     * @deprecated set the encoding in the {@link ParserConfiguration}
     */
    @Deprecated
    public static CompilationUnit parse(@NotNull final Path path, @NotNull final Charset encoding) throws IOException {
        Preconditions.checkNotNull(path, "Parameter path can't be null.");
        Preconditions.checkNotNull(encoding, "Parameter encoding can't be null.");
        return handleResult(newParser().parse(path, encoding));
    }

    public static CompilationUnit parse(@NotNull final Path path) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CompilationUnit parseResource(@NotNull final String path) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the Java code contained in a resource and returns a
     * {@link CompilationUnit} that represents it.<br>
     *
     * @param path path to a resource containing Java source code. As resource is accessed through a class loader, a
     * leading "/" is not allowed in pathToResource
     * @param encoding encoding of the source code
     * @return CompilationUnit representing the Java source code
     * @throws ParseProblemException if the source code has parser errors
     * @throws IOException the path could not be accessed
     * @deprecated set the encoding in the {@link ParserConfiguration}
     */
    @Deprecated
    public static CompilationUnit parseResource(@NotNull final String path, @NotNull Charset encoding) throws IOException {
        Preconditions.checkNotNull(path, "Parameter path can't be null.");
        Preconditions.checkNotNull(encoding, "Parameter encoding can't be null.");
        return handleResult(newParser().parseResource(path, encoding));
    }

    /**
     * Parses the Java code contained in a resource and returns a
     * {@link CompilationUnit} that represents it.<br>
     *
     * @param classLoader the classLoader that is asked to load the resource
     * @param path path to a resource containing Java source code. As resource is accessed through a class loader, a
     * leading "/" is not allowed in pathToResource
     * @return CompilationUnit representing the Java source code
     * @throws ParseProblemException if the source code has parser errors
     * @throws IOException the path could not be accessed
     * @deprecated set the encoding in the {@link ParserConfiguration}
     */
    @Deprecated
    public static CompilationUnit parseResource(@NotNull final ClassLoader classLoader, @NotNull final String path, @NotNull Charset encoding) throws IOException {
        Preconditions.checkNotNull(classLoader, "Parameter classLoader can't be null.");
        Preconditions.checkNotNull(path, "Parameter path can't be null.");
        Preconditions.checkNotNull(encoding, "Parameter encoding can't be null.");
        return handleResult(newParser().parseResource(classLoader, path, encoding));
    }

    public static CompilationUnit parse(@NotNull final Reader reader) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CompilationUnit parse(@NotNull String code) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static BlockStmt parseBlock(@NotNull final String blockStatement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Statement parseStatement(@NotNull final String statement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ImportDeclaration parseImport(@NotNull final String importDeclaration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T extends Expression> T parseExpression(@NotNull final String expression) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static AnnotationExpr parseAnnotation(@NotNull final String annotation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static BodyDeclaration<?> parseAnnotationBodyDeclaration(@NotNull final String body) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static BodyDeclaration<?> parseBodyDeclaration(@NotNull String body) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClassOrInterfaceType parseClassOrInterfaceType(@NotNull String type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Type parseType(@NotNull String type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static VariableDeclarationExpr parseVariableDeclarationExpr(@NotNull String declaration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Javadoc parseJavadoc(@NotNull String content, boolean isMarkdownComment) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ExplicitConstructorInvocationStmt parseExplicitConstructorInvocationStmt(@NotNull String statement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Name parseName(@NotNull String qualifiedName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SimpleName parseSimpleName(@NotNull String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Parameter parseParameter(@NotNull String parameter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PackageDeclaration parsePackageDeclaration(@NotNull String packageDeclaration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TypeDeclaration<?> parseTypeDeclaration(@NotNull String typeDeclaration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ModuleDeclaration parseModuleDeclaration(@NotNull String moduleDeclaration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ModuleDirective parseModuleDirective(@NotNull String moduleDirective) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TypeParameter parseTypeParameter(@NotNull String typeParameter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static MethodDeclaration parseMethodDeclaration(@NotNull String methodDeclaration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ArrayInitializerExpr parseArrayInitializerExpr(@NotNull String arrayInitializerExpr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Private methods
    private static JavaParser newParser() {
        return new JavaParser(getParserConfiguration());
    }

    private static JavaParserAdapter newParserAdapted() {
        return new JavaParserAdapter(newParser());
    }

    @Deprecated
    private static <T extends Node> T handleResult(ParseResult<T> result) {
        if (result.isSuccessful()) {
            return result.getResult().get();
        }
        throw new ParseProblemException(result.getProblems());
    }

    private StaticJavaParser() {
    }
}
