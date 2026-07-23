/*
 * Copyright (C) 2013-2026 The JavaParser Team.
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
package com.github.javaparser.symbolsolver.cache;

import static com.google.common.math.LongMath.saturatedAdd;
import static com.google.common.math.LongMath.saturatedSubtract;
import com.github.javaparser.resolution.cache.Cache;
import com.github.javaparser.resolution.cache.CacheStats;
import java.util.Arrays;

/**
 * Statistics about the performance of a {@link Cache}. Instances of this class are immutable.
 *
 * <p>Cache statistics are incremented according to the following rules:
 *
 * <ul>
 *   <li>When a cache lookup encounters an existing cache entry {@code hitCount} is incremented.
 *   <li>When a cache lookup first encounters a missing cache entry, a new entry is loaded.
 *       <ul>
 *         <li>After successfully loading an entry {@code missCount} and {@code loadSuccessCount}
 *             are incremented, and the total loading time, in nanoseconds, is added to {@code
 *             totalLoadTime}.
 *         <li>When an exception is thrown while loading an entry, {@code missCount} and {@code
 *             loadExceptionCount} are incremented, and the total loading time, in nanoseconds, is
 *             added to {@code totalLoadTime}.
 *         <li>Cache lookups that encounter a missing cache entry that is still loading will wait
 *             for loading to complete (whether successful or not) and then increment {@code
 *             missCount}.
 *       </ul>
 *   <li>When an entry is evicted from the cache, {@code evictionCount} is incremented.
 *   <li>No stats are modified when a cache entry is invalidated or manually removed.
 *   <li>No stats are modified by operations invoked on the {@linkplain Cache#asMap asMap} view of
 *       the cache.
 * </ul>
 */
public class DefaultCacheStats implements CacheStats {

    private final long hitCount;

    private final long missCount;

    private final long loadSuccessCount;

    private final long loadExceptionCount;

    private final long totalLoadTime;

    private final long evictionCount;

    /**
     * Constructs a new {@code ICacheStats} instance.
     */
    public DefaultCacheStats() {
        this.hitCount = 0;
        this.missCount = 0;
        this.loadSuccessCount = 0;
        this.loadExceptionCount = 0;
        this.totalLoadTime = 0;
        this.evictionCount = 0;
    }

    /**
     * Constructs a new {@code ICacheStats} instance.
     */
    public DefaultCacheStats(long hitCount, long missCount, long loadSuccessCount, long loadExceptionCount, long totalLoadTime, long evictionCount) {
        this.hitCount = hitCount;
        this.missCount = missCount;
        this.loadSuccessCount = loadSuccessCount;
        this.loadExceptionCount = loadExceptionCount;
        this.totalLoadTime = totalLoadTime;
        this.evictionCount = evictionCount;
    }

    @Override
    public long requestCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long hitCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public double hitRate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long missCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public double missRate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long loadCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long loadSuccessCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long loadExceptionCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public double loadExceptionRate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    // should return a java.time.Duration
    @SuppressWarnings("GoodTime")
    public long totalLoadTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public double averageLoadPenalty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long evictionCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CacheStats minus(CacheStats other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CacheStats plus(CacheStats other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
