package com.mapbox.common;

/* loaded from: classes.dex */
public enum NetworkRestriction extends Enum<NetworkRestriction> {
    private static final /* synthetic */ NetworkRestriction[] $VALUES = null;
    public static final NetworkRestriction DISALLOW_ALL = null;
    public static final NetworkRestriction DISALLOW_EXPENSIVE = null;
    public static final NetworkRestriction NONE = null;
    public final int value;

    private static /* synthetic */ NetworkRestriction[] $values() {
        return new NetworkRestriction[]{NONE, DISALLOW_EXPENSIVE, DISALLOW_ALL};
    }

    static {
        NONE = new NetworkRestriction("NONE", 0, 0);
        DISALLOW_EXPENSIVE = new NetworkRestriction("DISALLOW_EXPENSIVE", 1, 1);
        DISALLOW_ALL = new NetworkRestriction("DISALLOW_ALL", 2, 255);
        $VALUES = $values();
    }

    NetworkRestriction(String r12, int r22, int r32) {
        this.value = r32;
    }

    private int getValue() {
        return this.value;
    }

    public static NetworkRestriction valueOf(String r12) {
        return (NetworkRestriction) Enum.valueOf(NetworkRestriction.class, r12);
    }

    public static NetworkRestriction[] values() {
        return (NetworkRestriction[]) $VALUES.clone();
    }
}
