package com.mapbox.common;

import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes.dex */
class IdGenerator {
    private static final AtomicLong counter = null;

    static {
        counter = new AtomicLong();
    }

    public IdGenerator() {
    }

    public static long getNewId() {
        return counter.incrementAndGet();
    }
}
