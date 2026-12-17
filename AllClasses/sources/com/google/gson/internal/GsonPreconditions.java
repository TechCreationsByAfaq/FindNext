package com.google.gson.internal;

/* loaded from: classes.dex */
public final class GsonPreconditions {
    private GsonPreconditions() {
        throw new UnsupportedOperationException();
    }

    public static void checkArgument(boolean r02) {
        if (r02 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException();
    }

    @Deprecated
    public static <T> T checkNotNull(T r02) {
        r02.getClass();
        return r02;
    }
}
