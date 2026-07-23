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
package com.github.javaparser.printer;

import com.github.javaparser.Position;
import com.github.javaparser.printer.configuration.*;
import com.github.javaparser.printer.configuration.DefaultPrinterConfiguration.ConfigOption;
import com.github.javaparser.printer.configuration.Indentation.IndentType;
import com.github.javaparser.utils.Utils;
import java.util.Deque;
import java.util.LinkedList;

/**
 * A support class for code that outputs formatted source code.
 */
public class SourcePrinter {

    private String endOfLineCharacter;

    private Indentation indentation;

    private final Deque<String> indents = new LinkedList<>();

    private final Deque<String> reindentedIndents = new LinkedList<>();

    private String lastPrintedIndent = "";

    private final StringBuilder buf = new StringBuilder();

    // Start before the first column
    private Position cursor = new Position(Position.FIRST_LINE, Position.FIRST_COLUMN - 1);

    private boolean indented = false;

    SourcePrinter() {
        this(new DefaultPrinterConfiguration());
    }

    SourcePrinter(final PrettyPrinterConfiguration configuration) {
        this(configuration.getIndentation(), configuration.getEndOfLineCharacter());
    }

    SourcePrinter(final PrinterConfiguration configuration) {
        this(configuration.get(new DefaultConfigurationOption(ConfigOption.INDENTATION)).get().asValue(), configuration.get(new DefaultConfigurationOption(ConfigOption.END_OF_LINE_CHARACTER)).get().asString());
    }

    SourcePrinter(Indentation indentation, String eol) {
        this.indentation = indentation;
        this.endOfLineCharacter = eol;
        indents.push("");
    }

    public SourcePrinter indent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SourcePrinter indentWithAlignTo(int column) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String calculateIndentWithAlignTo(int column) {
        if (column < lastPrintedIndent.length()) {
            throw new IllegalStateException("Attempt to indent less than the previous indent.");
        }
        StringBuilder newIndent = new StringBuilder(lastPrintedIndent);
        switch(indentation.getType()) {
            case SPACES:
            case TABS_WITH_SPACE_ALIGN:
                while (newIndent.length() < column) {
                    newIndent.append(IndentType.SPACES.getCar());
                }
                break;
            case TABS:
                IndentType currentIndentType = indentation.getType();
                int logicalIndentLength = newIndent.length();
                while ((logicalIndentLength + currentIndentType.getWidth()) <= column) {
                    newIndent.insert(0, currentIndentType.getCar());
                    logicalIndentLength += currentIndentType.getWidth();
                }
                while (logicalIndentLength < column) {
                    newIndent.append(IndentType.SPACES.getCar());
                    logicalIndentLength++;
                }
                StringBuilder fullTab = new StringBuilder();
                for (int i = 0; i < currentIndentType.getWidth(); i++) {
                    fullTab.append(IndentType.SPACES.getCar());
                }
                String fullTabString = fullTab.toString();
                if ((newIndent.length() >= currentIndentType.getWidth()) && newIndent.substring(newIndent.length() - currentIndentType.getWidth()).equals(fullTabString)) {
                    int i = newIndent.indexOf(fullTabString);
                    newIndent.replace(i, i + currentIndentType.getWidth(), currentIndentType.getCar().toString());
                }
                break;
            default:
                throw new AssertionError("Unhandled indent type");
        }
        return newIndent.toString();
    }

    public SourcePrinter unindent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void append(String arg) {
        buf.append(arg);
        cursor = cursor.withColumn(cursor.column + arg.length());
    }

    public SourcePrinter print(final String arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SourcePrinter println(final String arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SourcePrinter println() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Position getCursor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return the currently printed source code.
     * @deprecated use toString()
     */
    @Deprecated
    public String getSource() {
        return toString();
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String normalizeEolInTextBlock(String content) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void reindentWithAlignToCursor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void reindentToPreviousLevel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void duplicateIndent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
