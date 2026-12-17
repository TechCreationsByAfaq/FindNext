package com.google.gson;

/* loaded from: classes.dex */
public enum Strictness extends Enum<Strictness> {
    private static final /* synthetic */ Strictness[] $VALUES = null;
    public static final Strictness LEGACY_STRICT = null;
    public static final Strictness LENIENT = null;
    public static final Strictness STRICT = null;

    static {
        Strictness r02 = new Strictness("LENIENT", 0);
        LENIENT = r02;
        Strictness r12 = new Strictness("LEGACY_STRICT", 1);
        LEGACY_STRICT = r12;
        Strictness r32 = new Strictness("STRICT", 2);
        STRICT = r32;
        $VALUES = new Strictness[]{r02, r12, r32};
    }

    Strictness(String r12, int r22) {
    }

    public static Strictness valueOf(String r12) {
        return (Strictness) Enum.valueOf(Strictness.class, r12);
    }

    public static Strictness[] values() {
        return (Strictness[]) $VALUES.clone();
    }
}
