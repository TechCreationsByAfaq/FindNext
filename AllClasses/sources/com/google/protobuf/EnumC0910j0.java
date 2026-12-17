package com.google.protobuf;

/* renamed from: com.google.protobuf.j0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC0910j0 extends Enum implements H {

    /* renamed from: b, reason: collision with root package name */
    public static final EnumC0910j0 f10820b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final EnumC0910j0 f10821c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ EnumC0910j0[] f10822d = null;

    /* renamed from: a, reason: collision with root package name */
    public final int f10823a;

    static {
        EnumC0910j0 r02 = new EnumC0910j0("NULL_VALUE", 0, 0);
        f10820b = r02;
        EnumC0910j0 r12 = new EnumC0910j0("UNRECOGNIZED", 1, -1);
        f10821c = r12;
        f10822d = new EnumC0910j0[]{r02, r12};
    }

    EnumC0910j0(String r12, int r22, int r32) {
        this.f10823a = r32;
    }

    public static EnumC0910j0 valueOf(String r12) {
        return (EnumC0910j0) Enum.valueOf(EnumC0910j0.class, r12);
    }

    public static EnumC0910j0[] values() {
        return (EnumC0910j0[]) f10822d.clone();
    }

    @Override // com.google.protobuf.H
    public final int a() {
        if (this == f10821c) goto L7;
        return this.f10823a;
    L7:
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
