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

import static com.github.javaparser.ParserConfiguration.LanguageLevel.POPULAR;
import com.github.javaparser.UnicodeEscapeProcessingProvider.PositionMapping;
import com.github.javaparser.ast.CompilationUnit;
import com.github.javaparser.ast.Node;
import com.github.javaparser.ast.validator.ProblemReporter;
import com.github.javaparser.ast.validator.Validator;
import com.github.javaparser.ast.validator.language_level_validations.*;
import com.github.javaparser.ast.validator.postprocessors.*;
import com.github.javaparser.printer.lexicalpreservation.DefaultLexicalPreservingPrinter;
import com.github.javaparser.printer.lexicalpreservation.LexicalPreservingPrinter;
import com.github.javaparser.resolution.SymbolResolver;
import com.github.javaparser.utils.LineSeparator;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.function.Supplier;

/**
 * The configuration that is used by the parser.
 * Note that this can be changed even when reusing the same JavaParser instance.
 * It will pick up the changes.
 */
public class ParserConfiguration {

    public enum LanguageLevel {

        /**
         * Java 1.0
         */
        JAVA_1_0(new Java1_0Validator(), null),
        /**
         * Java 1.1
         */
        JAVA_1_1(new Java1_1Validator(), null),
        /**
         * Java 1.2
         */
        JAVA_1_2(new Java1_2Validator(), null),
        /**
         * Java 1.3
         */
        JAVA_1_3(new Java1_3Validator(), null),
        /**
         * Java 1.4
         */
        JAVA_1_4(new Java1_4Validator(), null),
        /**
         * Java 5
         */
        JAVA_5(new Java5Validator(), null),
        /**
         * Java 6
         */
        JAVA_6(new Java6Validator(), null),
        /**
         * Java 7
         */
        JAVA_7(new Java7Validator(), null),
        /**
         * Java 8
         */
        JAVA_8(new Java8Validator(), null),
        /**
         * Java 9
         */
        JAVA_9(new Java9Validator(), null),
        /**
         * Java 10
         */
        JAVA_10(new Java10Validator(), new Java10PostProcessor()),
        /**
         * Java 10 -- including incubator/preview/second preview features.
         * Note that preview features, unless otherwise specified, follow the grammar and behaviour of the latest released JEP for that feature.
         */
        JAVA_10_PREVIEW(new Java10PreviewValidator(), new Java10PostProcessor()),
        /**
         * Java 11
         */
        JAVA_11(new Java11Validator(), new Java11PostProcessor()),
        /**
         * Java 11 -- including incubator/preview/second preview features.
         * Note that preview features, unless otherwise specified, follow the grammar and behaviour of the latest released JEP for that feature.
         */
        JAVA_11_PREVIEW(new Java11PreviewValidator(), new Java11PostProcessor()),
        /**
         * Java 12
         */
        JAVA_12(new Java12Validator(), new Java12PostProcessor()),
        /**
         * Java 12 -- including incubator/preview/second preview features.
         * Note that preview features, unless otherwise specified, follow the grammar and behaviour of the latest released JEP for that feature.
         * <ul>
         *     <li>Switch expressions are permitted, with a single label only and no yield.</li>
         * </ul>
         */
        JAVA_12_PREVIEW(new Java12PreviewValidator(), new Java12PostProcessor()),
        /**
         * Java 13
         */
        JAVA_13(new Java13Validator(), new Java13PostProcessor()),
        /**
         * Java 13 -- including incubator/preview/second preview features.
         * Note that preview features, unless otherwise specified, follow the grammar and behaviour of the latest released JEP for that feature.
         * <ul>
         *     <li>Switch expressions are permitted, with a single label only.</li>
         * </ul>
         */
        JAVA_13_PREVIEW(new Java13PreviewValidator(), new Java13PostProcessor()),
        /**
         * Java 14
         */
        JAVA_14(new Java14Validator(), new Java14PostProcessor()),
        /**
         * Java 14 -- including incubator/preview/second preview features.
         * Note that preview features, unless otherwise specified, follow the grammar and behaviour of the latest released JEP for that feature.
         */
        JAVA_14_PREVIEW(new Java14PreviewValidator(), new Java14PostProcessor()),
        /**
         * Java 15
         */
        JAVA_15(new Java15Validator(), new Java15PostProcessor()),
        /**
         * Java 15 -- including incubator/preview/second preview features.
         * Note that preview features, unless otherwise specified, follow the grammar and behaviour of the latest released JEP for that feature.
         */
        JAVA_15_PREVIEW(new Java15PreviewValidator(), new Java15PostProcessor()),
        /**
         * Java 16
         */
        JAVA_16(new Java16Validator(), new Java16PostProcessor()),
        /**
         * Java 16 -- including incubator/preview/second preview features.
         * Note that preview features, unless otherwise specified, follow the grammar and behaviour of the latest released JEP for that feature.
         */
        JAVA_16_PREVIEW(new Java16PreviewValidator(), new Java16PostProcessor()),
        /**
         * Java 17
         */
        JAVA_17(new Java17Validator(), new Java17PostProcessor()),
        /**
         * Java 17 -- including incubator/preview/second preview features.
         * Note that preview features, unless otherwise specified, follow the grammar and behaviour of the latest released JEP for that feature.
         */
        JAVA_17_PREVIEW(new Java17PreviewValidator(), new Java17PostProcessor()),
        /**
         * Java 18
         */
        JAVA_18(new Java18Validator(), new Java18PostProcessor()),
        /**
         * Java 19
         */
        JAVA_19(new Java19Validator(), new Java19PostProcessor()),
        /**
         * Java 20
         */
        JAVA_20(new Java20Validator(), new Java20PostProcessor()),
        /**
         * Java 21
         */
        JAVA_21(new Java21Validator(), new Java21PostProcessor()),
        /**
         * Java 22
         */
        JAVA_22(new Java22Validator(), new Java22PostProcessor()),
        /**
         * Java 23
         */
        JAVA_23(new Java23Validator(), new Java23PostProcessor()),
        /**
         * Java 24
         */
        JAVA_24(new Java24Validator(), new Java24PostProcessor()),
        /**
         * Java 25
         */
        JAVA_25(new Java25Validator(), new Java25PostProcessor()),
        /**
         * Java 26
         */
        JAVA_26(new Java26Validator(), new Java26PostProcessor());

        /**
         * Does no post processing or validation. Only for people wanting the fastest parsing.
         * Using the RAW language level can lead to parsing errors for features introduced in a specific version of Java
         * (see issue https://github.com/javaparser/javaparser/issues/4813).
         */
        public static LanguageLevel RAW = null;

        /**
         * The most used Java version.
         */
        public static LanguageLevel POPULAR = JAVA_11;

        /**
         * The latest Java version that is available.
         */
        public static LanguageLevel CURRENT = JAVA_26;

        /**
         * The newest Java features supported.
         */
        public static LanguageLevel BLEEDING_EDGE = JAVA_26;

        final Validator validator;

        final PostProcessors postProcessor;

        private static final LanguageLevel[] yieldSupport = new LanguageLevel[] { JAVA_13, JAVA_13_PREVIEW, JAVA_14, JAVA_14_PREVIEW, JAVA_15, JAVA_15_PREVIEW, JAVA_16, JAVA_16_PREVIEW, JAVA_17, JAVA_17_PREVIEW, JAVA_18, JAVA_19, JAVA_20, JAVA_21, JAVA_22, JAVA_23, JAVA_24, JAVA_25, JAVA_26 };

        LanguageLevel(Validator validator, PostProcessors postProcessor) {
            this.validator = validator;
            this.postProcessor = postProcessor;
        }

        public boolean isYieldSupported() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    // TODO: Add a configurable option e.g. setDesiredLineEnding(...) to replace/swap out existing line endings
    private boolean detectOriginalLineSeparator = true;

    private boolean storeTokens = true;

    private boolean attributeComments = true;

    private boolean doNotAssignCommentsPrecedingEmptyLines = true;

    private boolean ignoreAnnotationsWhenAttributingComments = false;

    private boolean lexicalPreservationEnabled = false;

    private boolean preprocessUnicodeEscapes = false;

    private SymbolResolver symbolResolver = null;

    private int tabSize = 1;

    private LanguageLevel languageLevel = POPULAR;

    private Charset characterEncoding = Providers.UTF8;

    private final List<Supplier<Processor>> processors = new ArrayList<>();

    private class UnicodeEscapeProcessor extends Processor {

        private UnicodeEscapeProcessingProvider _unicodeDecoder;

        @Override
        public Provider preProcess(Provider innerProvider) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void postProcess(ParseResult<? extends Node> result, ParserConfiguration configuration) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private class LineEndingProcessor extends Processor {

        private LineEndingProcessingProvider _lineEndingProcessingProvider;

        @Override
        public Provider preProcess(Provider innerProvider) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void postProcess(ParseResult<? extends Node> result, ParserConfiguration configuration) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public ParserConfiguration() {
        processors.add(() -> ParserConfiguration.this.new UnicodeEscapeProcessor());
        processors.add(() -> ParserConfiguration.this.new LineEndingProcessor());
        processors.add(() -> new Processor() {

            @Override
            public void postProcess(ParseResult<? extends Node> result, ParserConfiguration configuration) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
        processors.add(() -> new Processor() {

            @Override
            public void postProcess(ParseResult<? extends Node> result, ParserConfiguration configuration) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
        processors.add(() -> new Processor() {

            @Override
            public void postProcess(ParseResult<? extends Node> result, ParserConfiguration configuration) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
        processors.add(() -> new Processor() {

            @Override
            public void postProcess(ParseResult<? extends Node> result, ParserConfiguration configuration) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
    }

    public boolean isAttributeComments() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ParserConfiguration setAttributeComments(boolean attributeComments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isDoNotAssignCommentsPrecedingEmptyLines() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ParserConfiguration setDoNotAssignCommentsPrecedingEmptyLines(boolean doNotAssignCommentsPrecedingEmptyLines) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isIgnoreAnnotationsWhenAttributingComments() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ParserConfiguration setIgnoreAnnotationsWhenAttributingComments(boolean ignoreAnnotationsWhenAttributingComments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ParserConfiguration setStoreTokens(boolean storeTokens) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isStoreTokens() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getTabSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ParserConfiguration setTabSize(int tabSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ParserConfiguration setLexicalPreservationEnabled(boolean lexicalPreservationEnabled) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isLexicalPreservationEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<SymbolResolver> getSymbolResolver() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ParserConfiguration setSymbolResolver(SymbolResolver symbolResolver) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Supplier<Processor>> getProcessors() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ParserConfiguration setLanguageLevel(LanguageLevel languageLevel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LanguageLevel getLanguageLevel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ParserConfiguration setPreprocessUnicodeEscapes(boolean preprocessUnicodeEscapes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isPreprocessUnicodeEscapes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ParserConfiguration setDetectOriginalLineSeparator(boolean detectOriginalLineSeparator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isDetectOriginalLineSeparator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Charset getCharacterEncoding() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ParserConfiguration setCharacterEncoding(Charset characterEncoding) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
