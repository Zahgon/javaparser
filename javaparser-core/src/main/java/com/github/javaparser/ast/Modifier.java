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
package com.github.javaparser.ast;

import static com.github.javaparser.ast.NodeList.toNodeList;
import static com.github.javaparser.utils.Utils.assertNotNull;
import com.github.javaparser.TokenRange;
import com.github.javaparser.ast.observer.ObservableProperty;
import com.github.javaparser.ast.visitor.CloneVisitor;
import com.github.javaparser.ast.visitor.GenericVisitor;
import com.github.javaparser.ast.visitor.VoidVisitor;
import com.github.javaparser.metamodel.JavaParserMetaModel;
import com.github.javaparser.metamodel.ModifierMetaModel;
import java.util.Arrays;

/**
 * A modifier, like private, public, or volatile.
 */
public class Modifier extends Node {

    public static Modifier publicModifier() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Modifier protectedModifier() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Modifier privateModifier() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Modifier abstractModifier() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Modifier staticModifier() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Modifier finalModifier() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Modifier transientModifier() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Modifier volatileModifier() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Modifier synchronizedModifier() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Modifier nativeModifier() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Modifier strictfpModifier() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Modifier transitiveModifier() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Modifier sealedModifier() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Modifier nonSealedModifier() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The Java modifier keywords.
     */
    public enum Keyword {

        DEFAULT("default"),
        PUBLIC("public"),
        PROTECTED("protected"),
        PRIVATE("private"),
        ABSTRACT("abstract"),
        STATIC("static"),
        FINAL("final"),
        TRANSIENT("transient"),
        VOLATILE("volatile"),
        SYNCHRONIZED("synchronized"),
        NATIVE("native"),
        STRICTFP("strictfp"),
        TRANSITIVE("transitive"),
        SEALED("sealed"),
        NON_SEALED("non-sealed");

        private final String codeRepresentation;

        Keyword(String codeRepresentation) {
            this.codeRepresentation = codeRepresentation;
        }

        public String asString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private Keyword keyword;

    public Modifier() {
        this(Keyword.PUBLIC);
    }

    @AllFieldsConstructor
    public Modifier(Keyword keyword) {
        this(null, keyword);
    }

    /**
     * This constructor is used by the parser and is considered private.
     */
    @Generated("com.github.javaparser.generator.core.node.MainConstructorGenerator")
    public Modifier(TokenRange tokenRange, Keyword keyword) {
        super(tokenRange);
        setKeyword(keyword);
        customInitialization();
    }

    @Override
    @Generated("com.github.javaparser.generator.core.node.AcceptGenerator")
    public <R, A> R accept(final GenericVisitor<R, A> v, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Generated("com.github.javaparser.generator.core.node.AcceptGenerator")
    public <A> void accept(final VoidVisitor<A> v, final A arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Generated("com.github.javaparser.generator.core.node.PropertyGenerator")
    public Keyword getKeyword() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Generated("com.github.javaparser.generator.core.node.PropertyGenerator")
    public Modifier setKeyword(final Keyword keyword) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NodeList<Modifier> createModifierList(Modifier.Keyword... modifiers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Generated("com.github.javaparser.generator.core.node.CloneGenerator")
    public Modifier clone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Generated("com.github.javaparser.generator.core.node.GetMetaModelGenerator")
    public ModifierMetaModel getMetaModel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
