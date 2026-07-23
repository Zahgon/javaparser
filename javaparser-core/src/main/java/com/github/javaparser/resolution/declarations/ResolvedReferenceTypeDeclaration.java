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
package com.github.javaparser.resolution.declarations;

import com.github.javaparser.ast.AccessSpecifier;
import com.github.javaparser.resolution.MethodUsage;
import com.github.javaparser.resolution.UnsolvedSymbolException;
import com.github.javaparser.resolution.types.ResolvedReferenceType;
import com.github.javaparser.resolution.types.ResolvedType;
import java.io.Serializable;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * @author Federico Tomassetti
 */
public interface ResolvedReferenceTypeDeclaration extends ResolvedTypeDeclaration, ResolvedTypeParametrizable {

    String JAVA_LANG_ENUM = java.lang.Enum.class.getCanonicalName();

    String JAVA_LANG_COMPARABLE = java.lang.Comparable.class.getCanonicalName();

    String JAVA_IO_SERIALIZABLE = Serializable.class.getCanonicalName();

    String JAVA_LANG_OBJECT = java.lang.Object.class.getCanonicalName();

    // Can't use java.lang.Record.class.getCanonicalName() since records were only added in Java 14.
    String JAVA_LANG_RECORD = "java.lang.Record";

    @Override
    default ResolvedReferenceTypeDeclaration asReferenceType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default boolean isReferenceType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // /
    // / Ancestors
    // /
    default List<ResolvedReferenceType> getAncestors() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Resolves the types of all direct ancestors (i.e., the directly extended class and the directly implemented
     * interfaces) and returns the list of ancestors as a list of resolved reference types.
     * <p>
     * If {@code acceptIncompleteList} is {@code false}, then an {@code UnsolvedSymbolException} is thrown if any
     * ancestor cannot be resolved. Otherwise, a list of only the resolvable direct ancestors is returned.
     *
     * @param acceptIncompleteList When set to {@code false}, this method throws an {@link UnsolvedSymbolException} if
     *                             one or more ancestor could not be resolved. When set to {@code true}, this method
     *                             does not throw an {@link UnsolvedSymbolException}, but the list of returned ancestors
     *                             may be incomplete in case one or more ancestor could not be resolved.
     * @return The list of resolved ancestors.
     * @throws UnsolvedSymbolException if some ancestor could not be resolved and {@code acceptIncompleteList} is set to
     *                                 {@code false}.
     */
    List<ResolvedReferenceType> getAncestors(boolean acceptIncompleteList);

    default List<ResolvedReferenceType> getAllAncestors() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default List<ResolvedReferenceType> getAllAncestors(Function<ResolvedReferenceTypeDeclaration, List<ResolvedReferenceType>> traverser) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
     * depth first search all ancestors
     * In the example above, this method returns B,C,E,D
     */
    Function<ResolvedReferenceTypeDeclaration, List<ResolvedReferenceType>> depthFirstFunc = (rrtd) -> {
        List<ResolvedReferenceType> ancestors = new ArrayList<>();
        // We want to avoid infinite recursion in case of Object having Object as ancestor
        if (!rrtd.isJavaLangObject()) {
            for (ResolvedReferenceType ancestor : rrtd.getAncestors()) {
                ancestors.add(ancestor);
                for (ResolvedReferenceType inheritedAncestor : ancestor.getAllAncestors()) {
                    if (!ancestors.contains(inheritedAncestor)) {
                        ancestors.add(inheritedAncestor);
                    }
                }
            }
        }
        return ancestors;
    };

    /*
     * breadth first search all ancestors
     * In the example above, this method returns B,C,D,E
     */
    Function<ResolvedReferenceTypeDeclaration, List<ResolvedReferenceType>> breadthFirstFunc = (rrtd) -> {
        List<ResolvedReferenceType> ancestors = new ArrayList<>();
        // We want to avoid infinite recursion in case of Object having Object as ancestor
        if (!rrtd.isJavaLangObject()) {
            // init direct ancestors
            Deque<ResolvedReferenceType> queuedAncestors = new LinkedList<>(rrtd.getAncestors());
            ancestors.addAll(queuedAncestors);
            while (!queuedAncestors.isEmpty()) {
                ResolvedReferenceType queuedAncestor = queuedAncestors.removeFirst();
                queuedAncestor.getTypeDeclaration().ifPresent(rtd -> new LinkedHashSet<>(queuedAncestor.getDirectAncestors()).stream().forEach(ancestor -> {
                    // add this ancestor to the queue (for a deferred search)
                    queuedAncestors.add(ancestor);
                    // add this ancestor to the list of ancestors
                    if (!ancestors.contains(ancestor)) {
                        ancestors.add(ancestor);
                    }
                }));
            }
        }
        return ancestors;
    };

    // /
    // / Fields
    // /
    default ResolvedFieldDeclaration getField(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ResolvedFieldDeclaration getVisibleField(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean hasField(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean hasVisibleField(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Return a list of all fields, either declared in this declaration or inherited.
     */
    List<ResolvedFieldDeclaration> getAllFields();

    default List<ResolvedFieldDeclaration> getVisibleFields() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default List<ResolvedFieldDeclaration> getAllNonStaticFields() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default List<ResolvedFieldDeclaration> getAllStaticFields() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default List<ResolvedFieldDeclaration> getDeclaredFields() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // /
    // / Methods
    // /
    /**
     * Return a list of all the methods declared in this type declaration.
     */
    Set<ResolvedMethodDeclaration> getDeclaredMethods();

    /**
     * Return a list of all the methods declared of this type declaration, either declared or inherited.
     * Note that it should not include overridden methods.
     */
    Set<MethodUsage> getAllMethods();

    // /
    // / Assignability
    // /
    /**
     * Can we assign instances of the given type to variables having the type defined
     * by this declaration?
     */
    boolean isAssignableBy(ResolvedType type);

    default boolean canBeAssignedTo(ResolvedReferenceTypeDeclaration other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Can we assign instances of the given type to variables having the type defined
     * by this declaration?
     */
    boolean isAssignableBy(ResolvedReferenceTypeDeclaration other);

    // /
    // / Annotations
    // /
    /**
     * Has the type at least one annotation declared having the specified qualified name?
     */
    boolean hasDirectlyAnnotation(String qualifiedName);

    default boolean hasAnnotation(String qualifiedName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean isInheritedAnnotation(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Optional<ResolvedAnnotationDeclaration> getDeclaredAnnotation(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Set<ResolvedAnnotationDeclaration> getDeclaredAnnotations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * This means that the type has a functional method. Conceptually, a functional interface has exactly one abstract method.
     * Typically these classes has the FunctionInterface annotation but this is not mandatory.
     */
    boolean isFunctionalInterface();

    // /
    // / Type parameters
    // /
    @Override
    default Optional<ResolvedTypeParameterDeclaration> findTypeParameter(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    List<ResolvedConstructorDeclaration> getConstructors();

    default boolean isJavaLangObject() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean isJavaLangEnum() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean isJavaLangRecord() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
