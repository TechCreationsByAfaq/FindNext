package com.mapbox.maps;

/* loaded from: classes.dex */
public enum InteractionType extends Enum<InteractionType> {
    private static final /* synthetic */ InteractionType[] $VALUES = null;
    public static final InteractionType CLICK = null;
    public static final InteractionType DRAG = null;
    public static final InteractionType LONG_CLICK = null;

    private static /* synthetic */ InteractionType[] $values() {
        return new InteractionType[]{CLICK, LONG_CLICK, DRAG};
    }

    static {
        CLICK = new InteractionType("CLICK", 0);
        LONG_CLICK = new InteractionType("LONG_CLICK", 1);
        DRAG = new InteractionType("DRAG", 2);
        $VALUES = $values();
    }

    InteractionType(String r12, int r22) {
    }

    private int getValue() {
        return ordinal();
    }

    public static InteractionType valueOf(String r12) {
        return (InteractionType) Enum.valueOf(InteractionType.class, r12);
    }

    public static InteractionType[] values() {
        return (InteractionType[]) $VALUES.clone();
    }
}
