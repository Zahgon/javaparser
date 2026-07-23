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
package com.github.javaparser.printer.configuration;

import static com.github.javaparser.utils.Utils.*;
import com.github.javaparser.printer.PrettyPrinter;
import com.github.javaparser.printer.configuration.DefaultPrinterConfiguration.ConfigOption;
import com.github.javaparser.printer.configuration.Indentation.IndentType;
import java.util.Optional;
import java.util.Set;

/**
 * Configuration options for the {@link PrettyPrinter}.
 * This class is no longer acceptable to use because it is not sufficiently configurable and it is too tied to a specific implementation
 * <p> Use {@link PrinterConfiguration interface or DefaultPrinterConfiguration default implementation } instead.
 * @deprecated This class could be removed in a future version. Use default DefaultPrinterConfiguration.
 */
@Deprecated
public class PrettyPrinterConfiguration implements PrinterConfiguration {

    PrinterConfiguration wrappedConfiguration;

    /*
     * Default constructor
     */
    public PrettyPrinterConfiguration() {
        this.wrappedConfiguration = new DefaultPrinterConfiguration();
    }

    /*
     * returns the indentation parameters
     */
    public Indentation getIndentation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PrettyPrinterConfiguration setIndentation(Indentation indentation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return the string that will be used to indent.
     * @deprecated (@see Indentation.getIndent())
     */
    @Deprecated
    public String getIndent() {
        return getIndentation().getIndent();
    }

    /**
     * @return the indentation size.
     * @deprecated (@see Indentation.size)
     */
    @Deprecated
    public int getIndentSize() {
        return getIndentation().getSize();
    }

    /**
     * Set the size of the indent in characters.
     * @deprecated (@see Indentation.size())
     */
    @Deprecated
    public PrettyPrinterConfiguration setIndentSize(int indentSize) {
        Indentation indentation = getIndentation().setSize(assertNonNegative(indentSize));
        setIndentation(indentation);
        return this;
    }

    /**
     * Get the type of indent to produce.
     * @deprecated (@see Indentation.type)
     */
    @Deprecated
    public IndentType getIndentType() {
        return getIndentation().getType();
    }

    /**
     * Set the type of indent to produce.
     * @deprecated (@see Indentation.type())
     */
    @Deprecated
    public PrettyPrinterConfiguration setIndentType(IndentType indentType) {
        Indentation indentation = getIndentation().setType(assertNotNull(indentType));
        setIndentation(indentation);
        return this;
    }

    /**
     * Get the tab width for pretty aligning.
     * @deprecated (@see Indentation.size)
     */
    @Deprecated
    public int getTabWidth() {
        return getIndentation().getSize();
    }

    /**
     * Set the tab width for pretty aligning.
     * @deprecated (@see Indentation.size)
     */
    @Deprecated
    public PrettyPrinterConfiguration setTabWidth(int tabWidth) {
        setIndentSize(assertPositive(tabWidth));
        return this;
    }

    public boolean isOrderImports() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isPrintComments() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isIgnoreComments() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isSpaceAroundOperators() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isPrintJavadoc() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isColumnAlignParameters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isColumnAlignFirstMethodChain() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isIndentCaseInSwitch() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PrettyPrinterConfiguration setPrintComments(boolean printComments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PrettyPrinterConfiguration setPrintJavadoc(boolean printJavadoc) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PrettyPrinterConfiguration setSpaceAroundOperators(boolean spaceAroundOperators) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PrettyPrinterConfiguration setColumnAlignParameters(boolean columnAlignParameters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PrettyPrinterConfiguration setColumnAlignFirstMethodChain(boolean columnAlignFirstMethodChain) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PrettyPrinterConfiguration setIndentCaseInSwitch(boolean indentInSwitch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getEndOfLineCharacter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PrettyPrinterConfiguration setEndOfLineCharacter(String endOfLineCharacter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PrettyPrinterConfiguration setOrderImports(boolean orderImports) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMaxEnumConstantsToAlignHorizontally() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PrettyPrinterConfiguration setMaxEnumConstantsToAlignHorizontally(int maxEnumConstantsToAlignHorizontally) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PrinterConfiguration addOption(ConfigurationOption option) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isActivated(ConfigurationOption option) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<ConfigurationOption> get(ConfigurationOption option) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Set<ConfigurationOption> get() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PrinterConfiguration removeOption(ConfigurationOption option) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
