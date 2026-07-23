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

import static com.github.javaparser.JavaToken.Kind.EOF;
import static com.github.javaparser.Providers.UTF8;
import static com.github.javaparser.Providers.provider;
import static com.github.javaparser.Range.range;
import static com.github.javaparser.StaticJavaParser.parseName;
import static com.github.javaparser.ast.Modifier.createModifierList;
import static com.github.javaparser.utils.CodeGenerationUtils.subtractPaths;
import static com.github.javaparser.utils.Utils.assertNotNull;
import com.github.javaparser.*;
import com.github.javaparser.ast.body.*;
import com.github.javaparser.ast.comments.Comment;
import com.github.javaparser.ast.comments.TraditionalJavadocComment;
import com.github.javaparser.ast.expr.Name;
import com.github.javaparser.ast.modules.ModuleDeclaration;
import com.github.javaparser.ast.nodeTypes.NodeWithName;
import com.github.javaparser.ast.observer.ObservableProperty;
import com.github.javaparser.ast.visitor.CloneVisitor;
import com.github.javaparser.ast.visitor.GenericVisitor;
import com.github.javaparser.ast.visitor.VoidVisitor;
import com.github.javaparser.metamodel.CompilationUnitMetaModel;
import com.github.javaparser.metamodel.InternalProperty;
import com.github.javaparser.metamodel.JavaParserMetaModel;
import com.github.javaparser.metamodel.OptionalProperty;
import com.github.javaparser.printer.ConfigurablePrinter;
import com.github.javaparser.printer.Printer;
import com.github.javaparser.printer.configuration.PrinterConfiguration;
import com.github.javaparser.utils.ClassUtils;
import com.github.javaparser.utils.CodeGenerationUtils;
import com.github.javaparser.utils.Utils;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * This class represents the entire compilation unit. Each java file denotes a
 * compilation unit.
 * </p>
 * A compilation unit start with an optional package declaration,
 * followed by zero or more import declarations,
 * followed by zero or more type declarations.
 *
 * @author Julio Vilmar Gesser
 * @see PackageDeclaration
 * @see ImportDeclaration
 * @see TypeDeclaration
 * @see Storage
 */
public class CompilationUnit extends Node {

    private static final String JAVA_LANG = "java.lang";

    @OptionalProperty
    private PackageDeclaration packageDeclaration;

    private NodeList<ImportDeclaration> imports;

    private NodeList<TypeDeclaration<?>> types;

    @OptionalProperty
    private ModuleDeclaration module;

    @InternalProperty
    private Storage storage;

    public CompilationUnit() {
        this(null, null, new NodeList<>(), new NodeList<>(), null);
    }

    public CompilationUnit(String packageDeclaration) {
        this(null, new PackageDeclaration(new Name(packageDeclaration)), new NodeList<>(), new NodeList<>(), null);
    }

    @AllFieldsConstructor
    public CompilationUnit(PackageDeclaration packageDeclaration, NodeList<ImportDeclaration> imports, NodeList<TypeDeclaration<?>> types, ModuleDeclaration module) {
        this(null, packageDeclaration, imports, types, module);
    }

    /**
     * This constructor is used by the parser and is considered private.
     */
    @Generated("com.github.javaparser.generator.core.node.MainConstructorGenerator")
    public CompilationUnit(TokenRange tokenRange, PackageDeclaration packageDeclaration, NodeList<ImportDeclaration> imports, NodeList<TypeDeclaration<?>> types, ModuleDeclaration module) {
        super(tokenRange);
        setPackageDeclaration(packageDeclaration);
        setImports(imports);
        setTypes(types);
        setModule(module);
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

    public CompilationUnit printer(Printer printer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
     * If there is no declared printer, returns a new default printer else returns a new printer with the current configuration
     */
    @Override
    protected Printer getPrinter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
     * Return the printer initialized with the specified configuration
     */
    @Override
    protected Printer getPrinter(PrinterConfiguration config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @deprecated getComments was a too generic name and it could be confused with getComment
     * or getAllContainedComments
     * Use {@link #getAllComments()} instead
     */
    @Deprecated
    public List<Comment> getComments() {
        List<Comment> comments = this.getAllContainedComments();
        this.getComment().ifPresent(comments::add);
        return comments;
    }

    public List<Comment> getAllComments() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Generated("com.github.javaparser.generator.core.node.PropertyGenerator")
    public NodeList<ImportDeclaration> getImports() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ImportDeclaration getImport(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Generated("com.github.javaparser.generator.core.node.PropertyGenerator")
    public Optional<PackageDeclaration> getPackageDeclaration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Generated("com.github.javaparser.generator.core.node.PropertyGenerator")
    public NodeList<TypeDeclaration<?>> getTypes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TypeDeclaration<?> getType(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Generated("com.github.javaparser.generator.core.node.PropertyGenerator")
    public CompilationUnit setImports(final NodeList<ImportDeclaration> imports) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CompilationUnit setImport(int i, ImportDeclaration imports) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CompilationUnit addImport(ImportDeclaration importDeclaration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param importDeclaration
     * @return {@code true}, if the import is implicit
     */
    private boolean isImplicitImport(ImportDeclaration importDeclaration) {
        Optional<Name> importPackageName = getImportPackageName(importDeclaration);
        if (importPackageName.isPresent()) {
            if (parseName(JAVA_LANG).equals(importPackageName.get())) {
                // java.lang is implicitly imported
                return true;
            }
            if (packageDeclaration != null) {
                // the import is within the same package
                Name currentPackageName = packageDeclaration.getName();
                return currentPackageName.equals(importPackageName.get());
            }
            return false;
        }
        return true;
    }

    private static Optional<Name> getImportPackageName(ImportDeclaration importDeclaration) {
        return (importDeclaration.isAsterisk() ? new Name(importDeclaration.getName(), "*") : importDeclaration.getName()).getQualifier();
    }

    @Generated("com.github.javaparser.generator.core.node.PropertyGenerator")
    public CompilationUnit setPackageDeclaration(final PackageDeclaration packageDeclaration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Generated("com.github.javaparser.generator.core.node.PropertyGenerator")
    public CompilationUnit setTypes(final NodeList<TypeDeclaration<?>> types) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CompilationUnit setType(int i, TypeDeclaration<?> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CompilationUnit addType(TypeDeclaration<?> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CompilationUnit setPackageDeclaration(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CompilationUnit addImport(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CompilationUnit addImport(Class<?> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CompilationUnit addImport(String name, boolean isStatic, boolean isAsterisk) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CompilationUnit addImport(String name, boolean isStatic, boolean isAsterisk, boolean isModule) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClassOrInterfaceDeclaration addClass(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClassOrInterfaceDeclaration addClass(String name, Modifier.Keyword... modifiers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClassOrInterfaceDeclaration addInterface(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClassOrInterfaceDeclaration addInterface(String name, Modifier.Keyword... modifiers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public EnumDeclaration addEnum(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public EnumDeclaration addEnum(String name, Modifier.Keyword... modifiers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AnnotationDeclaration addAnnotationDeclaration(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AnnotationDeclaration addAnnotationDeclaration(String name, Modifier.Keyword... modifiers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<ClassOrInterfaceDeclaration> getClassByName(String className) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<ClassOrInterfaceDeclaration> getLocalDeclarationFromClassname(String className) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<ClassOrInterfaceDeclaration> getInterfaceByName(String interfaceName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<EnumDeclaration> getEnumByName(String enumName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<String> getPrimaryTypeName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<TypeDeclaration<?>> getPrimaryType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<AnnotationDeclaration> getAnnotationDeclarationByName(String annotationName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<RecordDeclaration> getRecordByName(String recordName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Generated("com.github.javaparser.generator.core.node.RemoveMethodGenerator")
    public boolean remove(Node node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Generated("com.github.javaparser.generator.core.node.RemoveMethodGenerator")
    public CompilationUnit removePackageDeclaration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Generated("com.github.javaparser.generator.core.node.PropertyGenerator")
    public Optional<ModuleDeclaration> getModule() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Generated("com.github.javaparser.generator.core.node.PropertyGenerator")
    public CompilationUnit setModule(final ModuleDeclaration module) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Generated("com.github.javaparser.generator.core.node.RemoveMethodGenerator")
    public CompilationUnit removeModule() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<Storage> getStorage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CompilationUnit setStorage(Path path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CompilationUnit setStorage(Path path, Charset charset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ModuleDeclaration setModule(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void recalculatePositions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Information about where this compilation unit was loaded from.
     * This class only stores the absolute location.
     * For more flexibility use SourceRoot.
     */
    public static class Storage {

        private final CompilationUnit compilationUnit;

        private final Path path;

        private final Charset encoding;

        private Storage(CompilationUnit compilationUnit, Path path) {
            this(compilationUnit, path, UTF8);
        }

        private Storage(CompilationUnit compilationUnit, Path path, Charset encoding) {
            this.compilationUnit = compilationUnit;
            this.path = path.toAbsolutePath();
            this.encoding = encoding;
        }

        public Path getPath() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public CompilationUnit getCompilationUnit() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Charset getEncoding() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Path getSourceRoot() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String getFileName() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Path getDirectory() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void save() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void save(Function<CompilationUnit, String> makeOutput) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void save(Function<CompilationUnit, String> makeOutput, Charset encoding) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public ParseResult<CompilationUnit> reparse(JavaParser javaParser) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    @Override
    @Generated("com.github.javaparser.generator.core.node.CloneGenerator")
    public CompilationUnit clone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Generated("com.github.javaparser.generator.core.node.GetMetaModelGenerator")
    public CompilationUnitMetaModel getMetaModel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Generated("com.github.javaparser.generator.core.node.ReplaceMethodGenerator")
    public boolean replace(Node node, Node replacementNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
