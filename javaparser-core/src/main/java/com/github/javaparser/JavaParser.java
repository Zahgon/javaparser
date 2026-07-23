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

import static com.github.javaparser.ParseStart.*;
import static com.github.javaparser.Problem.PROBLEM_BY_BEGIN_POSITION;
import static com.github.javaparser.Providers.provider;
import static com.github.javaparser.Providers.resourceProvider;
import static com.github.javaparser.utils.Utils.assertNotNull;
import static java.util.stream.Collectors.toList;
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
import java.io.*;
import java.nio.charset.Charset;
import java.nio.file.Path;
import java.util.List;
import java.util.function.Supplier;

/**
 * Parse Java source code and creates Abstract Syntax Trees.
 *
 * @author Júlio Vilmar Gesser
 * @see StaticJavaParser
 */
public final class JavaParser {

    private final ParserConfiguration configuration;

    private GeneratedJavaParser astParser = null;

    /**
     * Instantiate the parser with default configuration. Note that parsing can also be done with the static methods {@link StaticJavaParser}.
     * Creating an instance will reduce setup time between parsing files.
     */
    public JavaParser() {
        this(new ParserConfiguration());
    }

    /**
     * Instantiate the parser. Note that parsing can also be done with the static methods {@link StaticJavaParser}.
     * Creating an instance will reduce setup time between parsing files.
     */
    public JavaParser(ParserConfiguration configuration) {
        this.configuration = configuration;
    }

    public ParserConfiguration getParserConfiguration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private GeneratedJavaParser getParserForProvider(Provider provider) {
        if (astParser == null) {
            astParser = new GeneratedJavaParser(provider);
        } else {
            astParser.reset(provider);
        }
        astParser.setTabSize(configuration.getTabSize());
        astParser.setStoreTokens(configuration.isStoreTokens());
        ParserConfiguration.LanguageLevel languageLevel = configuration.getLanguageLevel();
        if (languageLevel != null) {
            if (languageLevel.isYieldSupported()) {
                astParser.setYieldSupported();
            }
        }
        return astParser;
    }

    public <N extends Node> ParseResult<N> parse(ParseStart<N> start, Provider provider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ParseResult<CompilationUnit> parse(final InputStream in, Charset encoding) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ParseResult<CompilationUnit> parse(final InputStream in) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the Java code contained in a {@link File} and returns a
     * {@link CompilationUnit} that represents it.
     *
     * @param file {@link File} containing Java source code. It will be closed after parsing.
     * @param encoding encoding of the source code
     * @return CompilationUnit representing the Java source code
     * @throws FileNotFoundException the file was not found
     * @deprecated set the encoding in the {@link ParserConfiguration}
     */
    @Deprecated
    public ParseResult<CompilationUnit> parse(final File file, final Charset encoding) throws FileNotFoundException {
        ParseResult<CompilationUnit> result = parse(COMPILATION_UNIT, provider(file, encoding));
        result.getResult().ifPresent(cu -> cu.setStorage(file.toPath(), encoding));
        return result;
    }

    public ParseResult<CompilationUnit> parse(final File file) throws FileNotFoundException {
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
     * @deprecated set the encoding in the {@link ParserConfiguration}
     */
    @Deprecated
    public ParseResult<CompilationUnit> parse(final Path path, final Charset encoding) throws IOException {
        ParseResult<CompilationUnit> result = parse(COMPILATION_UNIT, provider(path, encoding));
        result.getResult().ifPresent(cu -> cu.setStorage(path, encoding));
        return result;
    }

    public ParseResult<CompilationUnit> parse(final Path path) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ParseResult<CompilationUnit> parseResource(final String path) throws IOException {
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
     * @throws IOException the path could not be accessed
     * @deprecated set the encoding in the {@link ParserConfiguration}
     */
    @Deprecated
    public ParseResult<CompilationUnit> parseResource(final String path, Charset encoding) throws IOException {
        return parse(COMPILATION_UNIT, resourceProvider(path, encoding));
    }

    /**
     * Parses the Java code contained in a resource and returns a
     * {@link CompilationUnit} that represents it.<br>
     *
     * @param classLoader the classLoader that is asked to load the resource
     * @param path path to a resource containing Java source code. As resource is accessed through a class loader, a
     * leading "/" is not allowed in pathToResource
     * @return CompilationUnit representing the Java source code
     * @throws IOException the path could not be accessed
     * @deprecated set the encoding in the {@link ParserConfiguration}
     */
    @Deprecated
    public ParseResult<CompilationUnit> parseResource(final ClassLoader classLoader, final String path, Charset encoding) throws IOException {
        return parse(COMPILATION_UNIT, resourceProvider(classLoader, path, encoding));
    }

    public ParseResult<CompilationUnit> parse(final Reader reader) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ParseResult<CompilationUnit> parse(String code) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ParseResult<BlockStmt> parseBlock(final String blockStatement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ParseResult<Statement> parseStatement(final String statement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ParseResult<ImportDeclaration> parseImport(final String importDeclaration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public <T extends Expression> ParseResult<T> parseExpression(final String expression) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ParseResult<AnnotationExpr> parseAnnotation(final String annotation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ParseResult<BodyDeclaration<?>> parseAnnotationBodyDeclaration(final String body) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public <T extends BodyDeclaration<?>> ParseResult<T> parseBodyDeclaration(String body) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ParseResult<ClassOrInterfaceType> parseClassOrInterfaceType(String type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ParseResult<Type> parseType(String type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ParseResult<VariableDeclarationExpr> parseVariableDeclarationExpr(String declaration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ParseResult<ExplicitConstructorInvocationStmt> parseExplicitConstructorInvocationStmt(String statement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ParseResult<Name> parseName(String qualifiedName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ParseResult<SimpleName> parseSimpleName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ParseResult<Parameter> parseParameter(String parameter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ParseResult<PackageDeclaration> parsePackageDeclaration(String packageDeclaration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ParseResult<TypeDeclaration<?>> parseTypeDeclaration(String typeDeclaration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ParseResult<ModuleDeclaration> parseModuleDeclaration(String moduleDeclaration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ParseResult<ModuleDirective> parseModuleDirective(String moduleDirective) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ParseResult<TypeParameter> parseTypeParameter(String typeParameter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ParseResult<MethodDeclaration> parseMethodDeclaration(String methodDeclaration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ParseResult<ArrayInitializerExpr> parseArrayInitializerExpr(String arrayInitializerExpr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
