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
package com.github.javaparser.ast.type;

import static com.github.javaparser.StaticJavaParser.parseClassOrInterfaceType;
import static com.github.javaparser.utils.Utils.assertNotNull;
import com.github.javaparser.TokenRange;
import com.github.javaparser.ast.AllFieldsConstructor;
import com.github.javaparser.ast.Generated;
import com.github.javaparser.ast.NodeList;
import com.github.javaparser.ast.expr.AnnotationExpr;
import com.github.javaparser.ast.nodeTypes.NodeWithAnnotations;
import com.github.javaparser.ast.observer.ObservableProperty;
import com.github.javaparser.ast.visitor.CloneVisitor;
import com.github.javaparser.ast.visitor.GenericVisitor;
import com.github.javaparser.ast.visitor.VoidVisitor;
import com.github.javaparser.metamodel.JavaParserMetaModel;
import com.github.javaparser.metamodel.PrimitiveTypeMetaModel;
import com.github.javaparser.printer.Stringable;
import com.github.javaparser.resolution.Context;
import com.github.javaparser.resolution.types.ResolvedPrimitiveType;
import com.github.javaparser.resolution.types.ResolvedType;
import java.util.HashMap;
import java.util.Optional;
import java.util.function.Consumer;

/**
 * A primitive type.
 * <br>{@code int}
 * <br>{@code boolean}
 * <br>{@code short}
 *
 * @author Julio Vilmar Gesser
 */
public class PrimitiveType extends Type implements NodeWithAnnotations<PrimitiveType> {

    public static PrimitiveType booleanType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PrimitiveType charType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PrimitiveType byteType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PrimitiveType shortType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PrimitiveType intType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PrimitiveType longType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PrimitiveType floatType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PrimitiveType doubleType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public enum Primitive implements Stringable {

        BOOLEAN("Boolean", "Z"),
        CHAR("Character", "C"),
        BYTE("Byte", "B"),
        SHORT("Short", "S"),
        INT("Integer", "I"),
        LONG("Long", "J"),
        FLOAT("Float", "F"),
        DOUBLE("Double", "D");

        final String nameOfBoxedType;

        final String descriptor;

        private String codeRepresentation;

        /*
         * Returns the Primitive constant corresponding to the specified type name (e.g. "boolean", "int",
         * "long").
         */
        public static Optional<Primitive> byTypeName(String name) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /*
         * Returns the Primitive constant corresponding to the specified boxed type name (e.g. "Boolean", "Integer",
         * "Long").
         */
        public static Optional<Primitive> byBoxedTypeName(String simpleName) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public ClassOrInterfaceType toBoxedType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String asString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String toDescriptor() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        Primitive(String nameOfBoxedType, String descriptor) {
            this.nameOfBoxedType = nameOfBoxedType;
            this.codeRepresentation = name().toLowerCase();
            this.descriptor = descriptor;
        }
    }

    static final HashMap<String, Primitive> unboxMap = new HashMap<>();

    static {
        for (Primitive unboxedType : Primitive.values()) {
            unboxMap.put(unboxedType.nameOfBoxedType, unboxedType);
        }
    }

    private Primitive type;

    public PrimitiveType() {
        this(null, Primitive.INT, new NodeList<>());
    }

    public PrimitiveType(final Primitive type) {
        this(null, type, new NodeList<>());
    }

    @AllFieldsConstructor
    public PrimitiveType(final Primitive type, NodeList<AnnotationExpr> annotations) {
        this(null, type, annotations);
    }

    /**
     * This constructor is used by the parser and is considered private.
     */
    @Generated("com.github.javaparser.generator.core.node.MainConstructorGenerator")
    public PrimitiveType(TokenRange tokenRange, Primitive type, NodeList<AnnotationExpr> annotations) {
        super(tokenRange, annotations);
        setType(type);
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
    public Primitive getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClassOrInterfaceType toBoxedType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toDescriptor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Generated("com.github.javaparser.generator.core.node.PropertyGenerator")
    public PrimitiveType setType(final Primitive type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String asString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PrimitiveType setAnnotations(NodeList<AnnotationExpr> annotations) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Generated("com.github.javaparser.generator.core.node.CloneGenerator")
    public PrimitiveType clone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Generated("com.github.javaparser.generator.core.node.GetMetaModelGenerator")
    public PrimitiveTypeMetaModel getMetaModel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Generated("com.github.javaparser.generator.core.node.TypeCastingGenerator")
    public boolean isPrimitiveType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Generated("com.github.javaparser.generator.core.node.TypeCastingGenerator")
    public PrimitiveType asPrimitiveType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Generated("com.github.javaparser.generator.core.node.TypeCastingGenerator")
    public void ifPrimitiveType(Consumer<PrimitiveType> action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ResolvedPrimitiveType resolve() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Generated("com.github.javaparser.generator.core.node.TypeCastingGenerator")
    public Optional<PrimitiveType> toPrimitiveType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ResolvedType convertToUsage(Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
