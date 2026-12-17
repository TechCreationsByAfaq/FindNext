package com.google.gson;

/* loaded from: classes.dex */
public enum ToNumberPolicy extends Enum<ToNumberPolicy> implements ToNumberStrategy {
    private static final /* synthetic */ ToNumberPolicy[] $VALUES = null;
    public static final ToNumberPolicy BIG_DECIMAL = null;
    public static final ToNumberPolicy DOUBLE = null;
    public static final ToNumberPolicy LAZILY_PARSED_NUMBER = null;
    public static final ToNumberPolicy LONG_OR_DOUBLE = null;

    static {
        final String r12 = "DOUBLE";
        final int r22 = 0;
        ToNumberPolicy r02 = new AnonymousClass1(r12, r22);
        DOUBLE = r02;
        final String r32 = "LAZILY_PARSED_NUMBER";
        final int r42 = 1;
        ToNumberPolicy r13 = new AnonymousClass2(r32, r42);
        LAZILY_PARSED_NUMBER = r13;
        final String r52 = "LONG_OR_DOUBLE";
        final int r6 = 2;
        ToNumberPolicy r33 = new AnonymousClass3(r52, r6);
        LONG_OR_DOUBLE = r33;
        final String r7 = "BIG_DECIMAL";
        final int r8 = 3;
        ToNumberPolicy r53 = new AnonymousClass4(r7, r8);
        BIG_DECIMAL = r53;
        $VALUES = new ToNumberPolicy[]{r02, r13, r33, r53};
    }

    ToNumberPolicy(String r12, int r22) {
    }

    public static ToNumberPolicy valueOf(String r12) {
        return (ToNumberPolicy) Enum.valueOf(ToNumberPolicy.class, r12);
    }

    public static ToNumberPolicy[] values() {
        return (ToNumberPolicy[]) $VALUES.clone();
    }

    /* synthetic */ ToNumberPolicy(String r12, int r22, AnonymousClass1 r32) {
        this(r12, r22);
    }
}
