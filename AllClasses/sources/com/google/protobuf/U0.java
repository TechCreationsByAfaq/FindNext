package com.google.protobuf;

import java.io.Serializable;

/* loaded from: classes.dex */
public enum U0 extends Enum {

    /* renamed from: b, reason: collision with root package name */
    public static final U0 f10768b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final U0 f10769c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final U0 f10770d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final U0 f10771e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final U0 f10772f = null;

    /* renamed from: l, reason: collision with root package name */
    public static final U0 f10773l = null;

    /* renamed from: m, reason: collision with root package name */
    public static final U0 f10774m = null;

    /* renamed from: n, reason: collision with root package name */
    public static final U0 f10775n = null;

    /* renamed from: o, reason: collision with root package name */
    public static final U0 f10776o = null;

    /* renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ U0[] f10777p = null;

    /* renamed from: a, reason: collision with root package name */
    public final Serializable f10778a;

    static {
        U0 r02 = new U0("INT", 0, 0);
        f10768b = r02;
        U0 r22 = new U0("LONG", 1, 0L);
        f10769c = r22;
        U0 r32 = new U0("FLOAT", 2, Float.valueOf(0.0f));
        f10770d = r32;
        U0 r42 = new U0("DOUBLE", 3, Double.valueOf(0.0d));
        f10771e = r42;
        U0 r6 = new U0("BOOLEAN", 4, Boolean.FALSE);
        f10772f = r6;
        U0 r8 = new U0("STRING", 5, "");
        f10773l = r8;
        U0 r10 = new U0("BYTE_STRING", 6, AbstractC0911k.f10824b);
        f10774m = r10;
        U0 r12 = new U0("ENUM", 7, null);
        f10775n = r12;
        U0 r14 = new U0("MESSAGE", 8, null);
        f10776o = r14;
        f10777p = new U0[]{r02, r22, r32, r42, r6, r8, r10, r12, r14};
    }

    U0(String r12, int r22, Serializable r32) {
        this.f10778a = r32;
    }

    public static U0 valueOf(String r12) {
        return (U0) Enum.valueOf(U0.class, r12);
    }

    public static U0[] values() {
        return (U0[]) f10777p.clone();
    }
}
