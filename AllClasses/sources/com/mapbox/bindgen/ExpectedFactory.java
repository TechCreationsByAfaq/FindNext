package com.mapbox.bindgen;

/* loaded from: classes.dex */
public final class ExpectedFactory {
    private ExpectedFactory() {
    }

    public static <E, V> Expected<E, V> createError(E r22) {
        return new Expected(r22, null);
    }

    public static <E> Expected<E, None> createNone() {
        return new Expected(null, None.getInstance());
    }

    public static <E, V> Expected<E, V> createValue(V r22) {
        return new Expected(null, r22);
    }
}
