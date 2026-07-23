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
package com.github.javaparser.metamodel;

import static com.github.javaparser.utils.CodeGenerationUtils.getterName;
import static com.github.javaparser.utils.CodeGenerationUtils.setterName;
import com.github.javaparser.ast.Node;
import java.lang.reflect.Field;
import java.util.Optional;

/**
 * Meta-data about a property of a node in the AST.
 */
public class PropertyMetaModel {

    private final BaseNodeMetaModel containingNodeMetaModel;

    private final String name;

    private final Class<?> type;

    private final Optional<BaseNodeMetaModel> nodeReference;

    private final boolean isOptional;

    private final boolean isNonEmpty;

    private final boolean isNodeList;

    private final boolean hasWildcard;

    public PropertyMetaModel(BaseNodeMetaModel containingNodeMetaModel, String name, Class<?> type, Optional<BaseNodeMetaModel> nodeReference, boolean isOptional, boolean isNonEmpty, boolean isNodeList, boolean hasWildcard) {
        this.containingNodeMetaModel = containingNodeMetaModel;
        this.name = name;
        this.type = type;
        this.nodeReference = nodeReference;
        this.isOptional = isOptional;
        this.isNonEmpty = isNonEmpty;
        this.isNodeList = isNodeList;
        this.hasWildcard = hasWildcard;
    }

    public boolean is(Class<? extends Node> c, String fieldName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean is(String fieldName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getSetterMethodName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getGetterMethodName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BaseNodeMetaModel getContainingNodeMetaModel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isNonEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Class<?> getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<BaseNodeMetaModel> getNodeReference() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isOptional() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isRequired() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isNodeList() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasWildcard() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isSingular() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTypeNameGenerified() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTypeName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTypeNameForGetter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTypeNameForSetter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isNode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getMetaModelFieldName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isAttribute() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object getValue(Node node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
