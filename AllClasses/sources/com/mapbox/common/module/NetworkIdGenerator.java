package com.mapbox.common.module;

import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes.dex */
public final class NetworkIdGenerator {
    public static final NetworkIdGenerator INSTANCE = null;
    private static final AtomicLong counter = null;

    static {
        INSTANCE = new NetworkIdGenerator();
        counter = new AtomicLong(0);
    }

    private NetworkIdGenerator() {
    }

    public final long newId() {
        return counter.incrementAndGet();
    }
}
