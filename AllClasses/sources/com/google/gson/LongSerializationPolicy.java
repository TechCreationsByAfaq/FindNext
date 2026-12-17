package com.google.gson;

/* loaded from: classes.dex */
public enum LongSerializationPolicy extends Enum<LongSerializationPolicy> {
    private static final /* synthetic */ LongSerializationPolicy[] $VALUES = null;
    public static final LongSerializationPolicy DEFAULT = null;
    public static final LongSerializationPolicy STRING = null;

    static {
        final String r12 = "DEFAULT";
        final int r22 = 0;
        LongSerializationPolicy r02 = new AnonymousClass1(r12, r22);
        DEFAULT = r02;
        final String r32 = "STRING";
        final int r42 = 1;
        LongSerializationPolicy r13 = new AnonymousClass2(r32, r42);
        STRING = r13;
        $VALUES = new LongSerializationPolicy[]{r02, r13};
    }

    LongSerializationPolicy(String r12, int r22) {
    }

    public static LongSerializationPolicy valueOf(String r12) {
        return (LongSerializationPolicy) Enum.valueOf(LongSerializationPolicy.class, r12);
    }

    public static LongSerializationPolicy[] values() {
        return (LongSerializationPolicy[]) $VALUES.clone();
    }

    public abstract JsonElement serialize(Long r12);

    /* synthetic */ LongSerializationPolicy(String r12, int r22, AnonymousClass1 r32) {
        this(r12, r22);
    }
}
