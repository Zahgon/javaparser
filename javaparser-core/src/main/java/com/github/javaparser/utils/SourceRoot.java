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
package com.github.javaparser.utils;

import static com.github.javaparser.utils.CodeGenerationUtils.*;
import static com.github.javaparser.utils.Utils.assertNotNull;
import static java.nio.file.FileVisitResult.*;
import com.github.javaparser.JavaParser;
import com.github.javaparser.ParseProblemException;
import com.github.javaparser.ParseResult;
import com.github.javaparser.ParserConfiguration;
import com.github.javaparser.ast.CompilationUnit;
import com.github.javaparser.printer.DefaultPrettyPrinter;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RecursiveAction;
import java.util.function.Function;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 * A collection of Java source files located in one directory and its subdirectories on the file system. The root directory
 * corresponds to the root of the package structure of the source files within. Files can be parsed and written back one
 * by one or all together. <b>Note that</b> the internal cache used is thread-safe.
 * <ul>
 * <li>methods called "tryToParse..." will return their result inside a "ParseResult", which supports parse successes and failures.</li>
 * <li>methods called "parse..." will return "CompilationUnit"s. If a file fails to parse, an exception is thrown.</li>
 * <li>methods ending in "...Parallelized" will speed up parsing by using multiple threads.</li>
 * </ul>
 */
public class SourceRoot {

    @FunctionalInterface
    public interface Callback {

        enum Result {

            SAVE, DONT_SAVE, TERMINATE
        }

        /**
         * @param localPath the path to the file that was parsed, relative to the source root path.
         * @param absolutePath the absolute path to the file that was parsed.
         * @param result the result of parsing the file.
         */
        Result process(Path localPath, Path absolutePath, ParseResult<CompilationUnit> result);
    }

    private final Path root;

    private final Map<Path, ParseResult<CompilationUnit>> cache = new ConcurrentHashMap<>();

    private ParserConfiguration parserConfiguration = new ParserConfiguration();

    private Function<CompilationUnit, String> printer = new DefaultPrettyPrinter()::print;

    private static final Pattern JAVA_IDENTIFIER = Pattern.compile("\\p{javaJavaIdentifierStart}\\p{javaJavaIdentifierPart}*");

    /**
     * @param root the root directory of a set of source files. It corresponds to the root of the package structure of the
     * source files within, like "javaparser/javaparser-core/src/main/java"
     */
    public SourceRoot(Path root) {
        assertNotNull(root);
        if (!Files.isDirectory(root)) {
            throw new IllegalArgumentException("Only directories are allowed as root path: " + root);
        }
        this.root = root.normalize();
        Log.info("New source root at \"%s\"", () -> this.root);
    }

    /**
     * @param root the root directory of a set of source files. It corresponds to the root of the package structure of the
     * source files within, like "javaparser/javaparser-core/src/main/java"
     */
    public SourceRoot(Path root, ParserConfiguration parserConfiguration) {
        this(root);
        setParserConfiguration(parserConfiguration);
    }

    public ParseResult<CompilationUnit> tryToParse(String startPackage, String filename, ParserConfiguration configuration) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ParseResult<CompilationUnit> tryToParse(String startPackage, String filename) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<ParseResult<CompilationUnit>> tryToParse(String startPackage) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean isSensibleDirectoryToEnter(Path dir) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<ParseResult<CompilationUnit>> tryToParse() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<ParseResult<CompilationUnit>> tryToParseParallelized(String startPackage) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<ParseResult<CompilationUnit>> tryToParseParallelized() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CompilationUnit parse(String startPackage, String filename) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private FileVisitResult callback(Path absolutePath, ParserConfiguration configuration, Callback callback) throws IOException {
        Path localPath = root.relativize(absolutePath);
        Log.trace("Parsing %s", () -> localPath);
        ParseResult<CompilationUnit> result = new JavaParser(configuration).parse(absolutePath);
        switch(callback.process(localPath, absolutePath, result)) {
            case SAVE:
                result.getResult().ifPresent(cu -> save(cu, absolutePath));
            case DONT_SAVE:
                return CONTINUE;
            case TERMINATE:
                return TERMINATE;
            default:
                throw new AssertionError("Return an enum defined in SourceRoot.Callback.Result");
        }
    }

    public SourceRoot parse(String startPackage, String filename, ParserConfiguration configuration, Callback callback) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SourceRoot parse(String startPackage, String filename, Callback callback) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SourceRoot parse(String startPackage, ParserConfiguration configuration, Callback callback) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SourceRoot parse(String startPackage, Callback callback) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void logPackage(String startPackage) {
        if (startPackage.isEmpty()) {
            return;
        }
        Log.info("Parsing package \"%s\"", () -> startPackage);
    }

    public SourceRoot parseParallelized(String startPackage, ParserConfiguration configuration, Callback callback) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SourceRoot parseParallelized(String startPackage, Callback callback) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SourceRoot parseParallelized(Callback callback) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SourceRoot add(String startPackage, String filename, CompilationUnit compilationUnit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SourceRoot add(CompilationUnit compilationUnit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Save the given compilation unit to the given path.
     * @param cu the compilation unit
     * @param path the path of the java file
     */
    private SourceRoot save(CompilationUnit cu, Path path) {
        return save(cu, path, parserConfiguration.getCharacterEncoding());
    }

    /**
     * Save the given compilation unit to the given path.
     * @param cu the compilation unit
     * @param path the path of the java file
     * @param encoding  the encoding to use while saving the file
     */
    private SourceRoot save(CompilationUnit cu, Path path, Charset encoding) {
        assertNotNull(cu);
        assertNotNull(path);
        cu.setStorage(path, encoding);
        cu.getStorage().get().save(printer);
        return this;
    }

    public SourceRoot saveAll(Path root, Charset encoding) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Path resolvePath(Path newRoot, Path cachedPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SourceRoot saveAll(Path root) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SourceRoot saveAll() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SourceRoot saveAll(Charset encoding) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<ParseResult<CompilationUnit>> getCache() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<CompilationUnit> getCompilationUnits() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Path getRoot() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ParserConfiguration getParserConfiguration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SourceRoot setParserConfiguration(ParserConfiguration parserConfiguration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SourceRoot setPrinter(Function<CompilationUnit, String> printer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Function<CompilationUnit, String> getPrinter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Executes a recursive file tree walk using threads. A new thread is invoked for each new directory discovered
     * during the walk. For each file visited, the user-provided {@link VisitFileCallback} is called with the current
     * path and file attributes. Any shared resources accessed in a {@link VisitFileCallback} should be made
     * thread-safe.
     */
    private static class ParallelParse extends RecursiveAction {

        private static final long serialVersionUID = 1L;

        private final SourceRoot root;

        private final VisitFileCallback callback;

        ParallelParse(Path path, VisitFileCallback callback) {
            this.root = new SourceRoot(path);
            this.callback = callback;
        }

        @Override
        protected void compute() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        interface VisitFileCallback {

            FileVisitResult process(Path file, BasicFileAttributes attrs);
        }
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
