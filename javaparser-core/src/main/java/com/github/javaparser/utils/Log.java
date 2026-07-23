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
package com.github.javaparser.utils;

import static com.github.javaparser.utils.CodeGenerationUtils.f;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.function.Supplier;

/**
 * To avoid dependencies on logging frameworks, we have invented yet another logging framework :-)
 * <p>
 * See <a href="http://javaparser.org/javaparsers-logging-framework-in-one-file/">a blog about this</a>
 */
public class Log {

    /**
     * This adapter logs to standard out and standard error.
     */
    public static class StandardOutStandardErrorAdapter implements Adapter {

        @Override
        public void info(Supplier<String> messageSupplier) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void trace(Supplier<String> messageSupplier) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void error(Supplier<Throwable> throwableSupplier, Supplier<String> messageSupplier) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private void printStackTrace(Throwable throwable) {
            try (StringWriter sw = new StringWriter();
                PrintWriter pw = new PrintWriter(sw)) {
                throwable.printStackTrace(pw);
                trace(sw::toString);
            } catch (IOException e) {
                throw new AssertionError("Error in logging library");
            }
        }
    }

    /**
     * This adapter logs nothing.
     */
    public static class SilentAdapter implements Adapter {

        @Override
        public void info(Supplier<String> messageSupplier) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void trace(Supplier<String> messageSupplier) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void error(Supplier<Throwable> throwableSupplier, Supplier<String> messageSupplier) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public interface Adapter {

        void info(Supplier<String> message);

        void trace(Supplier<String> message);

        /**
         * Both can supply a null.
         */
        void error(Supplier<Throwable> throwableSupplier, Supplier<String> messageSupplier);
    }

    private static Adapter CURRENT_ADAPTER = new SilentAdapter();

    public static void setAdapter(Adapter adapter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SafeVarargs
    public static void trace(String format, Supplier<Object>... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Supplier<String> makeFormattingSupplier(String format, Supplier<Object>[] args) {
        return () -> {
            Object[] objects = new Object[args.length];
            for (int i = 0; i < args.length; i++) {
                objects[i] = args[i].get();
            }
            return f(format, objects);
        };
    }

    @SafeVarargs
    public static void info(String format, Supplier<Object>... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void error(Throwable throwable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SafeVarargs
    public static void error(Throwable throwable, String format, Supplier<Object>... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SafeVarargs
    public static void error(String format, Supplier<Object>... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
