package com.google.protobuf;

/* renamed from: com.google.protobuf.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0907i extends C0909j {

    /* renamed from: e, reason: collision with root package name */
    public final int f10815e;

    /* renamed from: f, reason: collision with root package name */
    public final int f10816f;

    public C0907i(byte[] r22, int r32, int r42) {
        super(r22);
        AbstractC0911k.i(r32, r32 + r42, r22.length);
        this.f10815e = r32;
        this.f10816f = r42;
    }

    @Override // com.google.protobuf.C0909j, com.google.protobuf.AbstractC0911k
    public final byte d(int r22) {
        AbstractC0911k.e(r22, this.f10816f);
        int r02 = this.f10815e + r22;
        return this.f10819d[r02];
    }

    @Override // com.google.protobuf.C0909j, com.google.protobuf.AbstractC0911k
    public final void l(int r22, byte[] r32, int r42, int r52) {
        int r02 = this.f10815e + r22;
        System.arraycopy(this.f10819d, r02, r32, r42, r52);
    }

    @Override // com.google.protobuf.C0909j, com.google.protobuf.AbstractC0911k
    public final byte n(int r22) {
        int r02 = this.f10815e + r22;
        return this.f10819d[r02];
    }

    @Override // com.google.protobuf.C0909j, com.google.protobuf.AbstractC0911k
    public final int size() {
        return this.f10816f;
    }

    @Override // com.google.protobuf.C0909j
    public final int y() {
        return this.f10815e;
    }
}
