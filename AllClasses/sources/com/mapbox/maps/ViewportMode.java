package com.mapbox.maps;

/* loaded from: classes.dex */
public enum ViewportMode extends Enum<ViewportMode> {
    private static final /* synthetic */ ViewportMode[] $VALUES = null;
    public static final ViewportMode DEFAULT = null;
    public static final ViewportMode FLIPPED_Y = null;

    private static /* synthetic */ ViewportMode[] $values() {
        return new ViewportMode[]{DEFAULT, FLIPPED_Y};
    }

    static {
        DEFAULT = new ViewportMode("DEFAULT", 0);
        FLIPPED_Y = new ViewportMode("FLIPPED_Y", 1);
        $VALUES = $values();
    }

    ViewportMode(String r12, int r22) {
    }

    private int getValue() {
        return ordinal();
    }

    public static ViewportMode valueOf(String r12) {
        return (ViewportMode) Enum.valueOf(ViewportMode.class, r12);
    }

    public static ViewportMode[] values() {
        return (ViewportMode[]) $VALUES.clone();
    }
}
