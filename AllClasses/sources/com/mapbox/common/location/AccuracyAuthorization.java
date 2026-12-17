package com.mapbox.common.location;

/* loaded from: classes.dex */
public enum AccuracyAuthorization extends Enum<AccuracyAuthorization> {
    private static final /* synthetic */ AccuracyAuthorization[] $VALUES = null;
    public static final AccuracyAuthorization EXACT = null;
    public static final AccuracyAuthorization INEXACT = null;
    public static final AccuracyAuthorization NONE = null;
    private String str;

    private static /* synthetic */ AccuracyAuthorization[] $values() {
        return new AccuracyAuthorization[]{NONE, EXACT, INEXACT};
    }

    static {
        NONE = new AccuracyAuthorization("NONE", 0, "None");
        EXACT = new AccuracyAuthorization("EXACT", 1, "Exact");
        INEXACT = new AccuracyAuthorization("INEXACT", 2, "Inexact");
        $VALUES = $values();
    }

    AccuracyAuthorization(String r12, int r22, String r32) {
        this.str = r32;
    }

    private int getValue() {
        return ordinal();
    }

    public static AccuracyAuthorization valueOf(String r12) {
        return (AccuracyAuthorization) Enum.valueOf(AccuracyAuthorization.class, r12);
    }

    public static AccuracyAuthorization[] values() {
        return (AccuracyAuthorization[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.str;
    }
}
