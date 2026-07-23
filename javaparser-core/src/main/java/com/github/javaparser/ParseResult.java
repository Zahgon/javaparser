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

import com.github.javaparser.ast.comments.CommentsCollection;
import com.github.javaparser.utils.LineSeparator;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;

/**
 * The results given when parsing with an instance of JavaParser.
 */
public class ParseResult<T> {

    private final T result;

    private final List<Problem> problems;

    private final CommentsCollection commentsCollection;

    /**
     * Optional source path associated with this parse operation. This may be set by higher-level utilities
     * (e.g., {@code SourceRoot}) to allow callers to correlate parse problems with the originating file path
     * even when no {@code CompilationUnit} is produced.
     * <p>
     * Contract:
     * - If present, it's expected to be an absolute {@link Path} to the source input used for this parse.
     * - This value should be set immediately after parsing is performed and treated as effectively immutable thereafter.
     */
    private Path sourcePath;

    /**
     * General constructor.
     *
     * @param result the AST, or empty if it wasn't created.
     * @param problems a list of encountered parsing problems.
     */
    public ParseResult(T result, List<Problem> problems, CommentsCollection commentsCollection) {
        this.commentsCollection = commentsCollection;
        this.result = result;
        this.problems = problems;
    }

    public boolean isSuccessful() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void ifSuccessful(Consumer<T> consumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ParseResult<T> setSourcePath(Path sourcePath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Problem> getProblems() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Problem getProblem(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<CommentsCollection> getCommentsCollection() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<T> getResult() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<Path> getSourcePath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
