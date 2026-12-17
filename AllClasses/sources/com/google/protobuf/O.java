package com.google.protobuf;

import java.io.Serializable;

/* loaded from: classes.dex */
public enum O extends Enum {

    /* renamed from: b, reason: collision with root package name */
    public static final O f10745b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final O f10746c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final O f10747d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final O f10748e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final O f10749f = null;

    /* renamed from: l, reason: collision with root package name */
    public static final O f10750l = null;

    /* renamed from: m, reason: collision with root package name */
    public static final O f10751m = null;

    /* renamed from: n, reason: collision with root package name */
    public static final O f10752n = null;

    /* renamed from: o, reason: collision with root package name */
    public static final O f10753o = null;

    /* renamed from: p, reason: collision with root package name */
    public static final O f10754p = null;

    /* renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ O[] f10755q = null;

    /* renamed from: a, reason: collision with root package name */
    public final Serializable f10756a;

    static {
        O r02 = new O("VOID", 0, Void.class, null);
        f10745b = r02;
        O r12 = new O("INT", 1, Integer.class, 0);
        f10746c = r12;
        O r32 = new O("LONG", 2, Long.class, 0L);
        f10747d = r32;
        O r52 = new O("FLOAT", 3, Float.class, Float.valueOf(0.0f));
        f10748e = r52;
        O r9 = new O("DOUBLE", 4, Double.class, Double.valueOf(0.0d));
        f10749f = r9;
        O r11 = new O("BOOLEAN", 5, Boolean.class, Boolean.FALSE);
        f10750l = r11;
        O r122 = new O("STRING", 6, String.class, "");
        f10751m = r122;
        O r10 = new O("BYTE_STRING", 7, AbstractC0911k.class, AbstractC0911k.f10824b);
        f10752n = r10;
        O r8 = new O("ENUM", 8, Integer.class, null);
        f10753o = r8;
        O r7 = new O("MESSAGE", 9, Object.class, null);
        f10754p = r7;
        f10755q = new O[]{r02, r12, r32, r52, r9, r11, r122, r10, r8, r7};
    }

    O(String r12, int r22, Class r32, Serializable r42) {
        this.f10756a = r42;
    }

    public static O valueOf(String r12) {
        return (O) Enum.valueOf(O.class, r12);
    }

    public static O[] values() {
        return (O[]) f10755q.clone();
    }
}
