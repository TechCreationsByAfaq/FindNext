package com.google.protobuf;

/* loaded from: classes.dex */
public enum T0 extends Enum {

    /* renamed from: c, reason: collision with root package name */
    public static final P0 f10760c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final Q0 f10761d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final R0 f10762e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ T0[] f10763f = null;

    /* renamed from: a, reason: collision with root package name */
    public final U0 f10764a;

    /* renamed from: b, reason: collision with root package name */
    public final int f10765b;

    static {
        T0 r10 = new T0("DOUBLE", 0, U0.f10771e, 1);
        T0 r11 = new T0("FLOAT", 1, U0.f10770d, 5);
        U0 r15 = U0.f10769c;
        T0 r12 = new T0("INT64", 2, r15, 0);
        T0 r13 = new T0("UINT64", 3, r15, 0);
        U0 r52 = U0.f10768b;
        T0 r32 = new T0("INT32", 4, r52, 0);
        T0 r6 = new T0("FIXED64", 5, r15, 1);
        T0 r7 = new T0("FIXED32", 6, r52, 5);
        T0 r42 = new T0("BOOL", 7, U0.f10772f, 0);
        P0 r02 = new P0("STRING", 8, U0.f10773l, 2);
        f10760c = r02;
        U0 r14 = U0.f10776o;
        Q0 r8 = new Q0("GROUP", 9, r14, 3);
        f10761d = r8;
        R0 r22 = new R0("MESSAGE", 10, r14, 2);
        f10762e = r22;
        f10763f = new T0[]{r10, r11, r12, r13, r32, r6, r7, r42, r02, r8, r22, new S0("BYTES", 11, U0.f10774m, 2), new T0("UINT32", 12, r52, 0), new T0("ENUM", 13, U0.f10775n, 0), new T0("SFIXED32", 14, r52, 5), new T0("SFIXED64", 15, r15, 1), new T0("SINT32", 16, r52, 0), new T0("SINT64", 17, r15, 0)};
    }

    T0(String r12, int r22, U0 r32, int r42) {
        this.f10764a = r32;
        this.f10765b = r42;
    }

    public static T0 valueOf(String r12) {
        return (T0) Enum.valueOf(T0.class, r12);
    }

    public static T0[] values() {
        return (T0[]) f10763f.clone();
    }
}
