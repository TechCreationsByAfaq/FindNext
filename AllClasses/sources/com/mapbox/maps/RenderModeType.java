package com.mapbox.maps;

/* loaded from: classes.dex */
public enum RenderModeType extends Enum<RenderModeType> {
    private static final /* synthetic */ RenderModeType[] $VALUES = null;
    public static final RenderModeType FULL = null;
    public static final RenderModeType PARTIAL = null;
    private String str;

    private static /* synthetic */ RenderModeType[] $values() {
        return new RenderModeType[]{PARTIAL, FULL};
    }

    static {
        PARTIAL = new RenderModeType("PARTIAL", 0, "Partial");
        FULL = new RenderModeType("FULL", 1, "Full");
        $VALUES = $values();
    }

    RenderModeType(String r12, int r22, String r32) {
        this.str = r32;
    }

    private int getValue() {
        return ordinal();
    }

    public static RenderModeType valueOf(String r12) {
        return (RenderModeType) Enum.valueOf(RenderModeType.class, r12);
    }

    public static RenderModeType[] values() {
        return (RenderModeType[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.str;
    }
}
