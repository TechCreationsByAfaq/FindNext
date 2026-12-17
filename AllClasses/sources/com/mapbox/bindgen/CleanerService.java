package com.mapbox.bindgen;

/* loaded from: classes.dex */
public final class CleanerService {
    private static final Cleaner cleaner = null;

    static {
        cleaner = Cleaner.create();
    }

    public CleanerService() {
    }

    public static void register(Object r12, Runnable r22) {
        cleaner.register(r12, r22);
    }
}
