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

import static com.github.javaparser.utils.Utils.decapitalize;
import com.github.javaparser.ast.AllFieldsConstructor;
import com.github.javaparser.ast.Node;
import com.github.javaparser.ast.NodeList;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Meta-data about all classes in the AST. These are all Nodes, except NodeList.
 */
public abstract class BaseNodeMetaModel {

    private final Optional<BaseNodeMetaModel> superNodeMetaModel;

    private final List<PropertyMetaModel> declaredPropertyMetaModels = new ArrayList<>();

    private final List<PropertyMetaModel> derivedPropertyMetaModels = new ArrayList<>();

    private final List<PropertyMetaModel> constructorParameters = new ArrayList<>();

    private final Class<? extends Node> type;

    private final String name;

    private final String packageName;

    private final boolean isAbstract;

    private final boolean hasWildcard;

    public BaseNodeMetaModel(Optional<BaseNodeMetaModel> superNodeMetaModel, Class<? extends Node> type, String name, String packageName, boolean isAbstract, boolean hasWildcard) {
        this.superNodeMetaModel = superNodeMetaModel;
        this.type = type;
        this.name = name;
        this.packageName = packageName;
        this.isAbstract = isAbstract;
        this.hasWildcard = hasWildcard;
    }

    public boolean is(Class<? extends Node> c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getQualifiedClassName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<BaseNodeMetaModel> getSuperNodeMetaModel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<PropertyMetaModel> getDeclaredPropertyMetaModels() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<PropertyMetaModel> getDerivedPropertyMetaModels() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<PropertyMetaModel> getConstructorParameters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<PropertyMetaModel> getAllPropertyMetaModels() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isInstanceOfMetaModel(BaseNodeMetaModel baseMetaModel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Class<? extends Node> getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getPackageName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isAbstract() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasWildcard() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isRootNode() {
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

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTypeNameGenerified() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTypeName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getMetaModelFieldName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Node construct(Map<String, Object> parameters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
