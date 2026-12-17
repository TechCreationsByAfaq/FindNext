package com.mapbox.maps;

/* loaded from: classes.dex */
public enum ContextMode extends Enum<ContextMode> {
    private static final /* synthetic */ ContextMode[] $VALUES = null;
    public static final ContextMode SHARED = null;
    public static final ContextMode UNIQUE = null;

    private static /* synthetic */ ContextMode[] $values() {
        return new ContextMode[]{UNIQUE, SHARED};
    }

    static {
        UNIQUE = new ContextMode("UNIQUE", 0);
        SHARED = new ContextMode("SHARED", 1);
        $VALUES = $values();
    }

    ContextMode(String r12, int r22) {
    }

    private int getValue() {
        return ordinal();
    }

    public static ContextMode valueOf(String r12) {
        return (ContextMode) Enum.valueOf(ContextMode.class, r12);
    }

    public static ContextMode[] values() {
        return (ContextMode[]) $VALUES.clone();
    }
}
