package com.mapbox.maps;

/* loaded from: classes.dex */
public enum NorthOrientation extends Enum<NorthOrientation> {
    private static final /* synthetic */ NorthOrientation[] $VALUES = null;
    public static final NorthOrientation DOWNWARDS = null;
    public static final NorthOrientation LEFTWARDS = null;
    public static final NorthOrientation RIGHTWARDS = null;
    public static final NorthOrientation UPWARDS = null;

    private static /* synthetic */ NorthOrientation[] $values() {
        return new NorthOrientation[]{UPWARDS, RIGHTWARDS, DOWNWARDS, LEFTWARDS};
    }

    static {
        UPWARDS = new NorthOrientation("UPWARDS", 0);
        RIGHTWARDS = new NorthOrientation("RIGHTWARDS", 1);
        DOWNWARDS = new NorthOrientation("DOWNWARDS", 2);
        LEFTWARDS = new NorthOrientation("LEFTWARDS", 3);
        $VALUES = $values();
    }

    NorthOrientation(String r12, int r22) {
    }

    private int getValue() {
        return ordinal();
    }

    public static NorthOrientation valueOf(String r12) {
        return (NorthOrientation) Enum.valueOf(NorthOrientation.class, r12);
    }

    public static NorthOrientation[] values() {
        return (NorthOrientation[]) $VALUES.clone();
    }
}
