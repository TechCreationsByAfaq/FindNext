package com.mapbox.maps;

/* loaded from: classes.dex */
public enum ConstrainMode extends Enum<ConstrainMode> {
    private static final /* synthetic */ ConstrainMode[] $VALUES = null;
    public static final ConstrainMode HEIGHT_ONLY = null;
    public static final ConstrainMode NONE = null;
    public static final ConstrainMode WIDTH_AND_HEIGHT = null;

    private static /* synthetic */ ConstrainMode[] $values() {
        return new ConstrainMode[]{NONE, HEIGHT_ONLY, WIDTH_AND_HEIGHT};
    }

    static {
        NONE = new ConstrainMode("NONE", 0);
        HEIGHT_ONLY = new ConstrainMode("HEIGHT_ONLY", 1);
        WIDTH_AND_HEIGHT = new ConstrainMode("WIDTH_AND_HEIGHT", 2);
        $VALUES = $values();
    }

    ConstrainMode(String r12, int r22) {
    }

    private int getValue() {
        return ordinal();
    }

    public static ConstrainMode valueOf(String r12) {
        return (ConstrainMode) Enum.valueOf(ConstrainMode.class, r12);
    }

    public static ConstrainMode[] values() {
        return (ConstrainMode[]) $VALUES.clone();
    }
}
