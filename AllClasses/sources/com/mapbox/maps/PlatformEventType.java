package com.mapbox.maps;

/* loaded from: classes.dex */
public enum PlatformEventType extends Enum<PlatformEventType> {
    private static final /* synthetic */ PlatformEventType[] $VALUES = null;
    public static final PlatformEventType CLICK = null;
    public static final PlatformEventType DRAG = null;
    public static final PlatformEventType DRAG_BEGIN = null;
    public static final PlatformEventType DRAG_END = null;
    public static final PlatformEventType LONG_CLICK = null;

    private static /* synthetic */ PlatformEventType[] $values() {
        return new PlatformEventType[]{CLICK, LONG_CLICK, DRAG_BEGIN, DRAG, DRAG_END};
    }

    static {
        CLICK = new PlatformEventType("CLICK", 0);
        LONG_CLICK = new PlatformEventType("LONG_CLICK", 1);
        DRAG_BEGIN = new PlatformEventType("DRAG_BEGIN", 2);
        DRAG = new PlatformEventType("DRAG", 3);
        DRAG_END = new PlatformEventType("DRAG_END", 4);
        $VALUES = $values();
    }

    PlatformEventType(String r12, int r22) {
    }

    private int getValue() {
        return ordinal();
    }

    public static PlatformEventType valueOf(String r12) {
        return (PlatformEventType) Enum.valueOf(PlatformEventType.class, r12);
    }

    public static PlatformEventType[] values() {
        return (PlatformEventType[]) $VALUES.clone();
    }
}
