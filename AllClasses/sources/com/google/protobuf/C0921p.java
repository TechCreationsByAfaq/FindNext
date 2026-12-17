package com.google.protobuf;

import androidx.datastore.preferences.protobuf.C0670k;

/* renamed from: com.google.protobuf.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0921p extends r {

    /* renamed from: f, reason: collision with root package name */
    public final byte[] f10859f;
    public final int g;

    /* renamed from: h, reason: collision with root package name */
    public int f10860h;

    public C0921p(byte[] r42, int r52, int r6) {
        if (r42 == null) goto L11;
        int r22 = r52 + r6;
        if (((r52 | r6) | (r42.length - r22)) < 0) goto L9;
        this.f10859f = r42;
        this.f10860h = r52;
        this.g = r22;
        return;
    L9:
        throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", new Object[]{Integer.valueOf(r42.length), Integer.valueOf(r52), Integer.valueOf(r6)}));
    L11:
        throw new NullPointerException("buffer");
    }

    @Override // com.google.protobuf.r
    public final void A0(int r22, int r32) {
        K0(r22, 5);
        B0(r32);
    }

    @Override // com.google.protobuf.r
    public final void B0(int r9) {
        byte[] r32 = this.f10859f;     // Catch: IndexOutOfBoundsException -> L5
        int r42 = this.f10860h;     // Catch: IndexOutOfBoundsException -> L5
        int r52 = r42 + 1;     // Catch: IndexOutOfBoundsException -> L5
        this.f10860h = r52;     // Catch: IndexOutOfBoundsException -> L5
        r32[r42] = (byte) (r9 & 255);     // Catch: IndexOutOfBoundsException -> L5
        int r6 = r42 + 2;     // Catch: IndexOutOfBoundsException -> L5
        this.f10860h = r6;     // Catch: IndexOutOfBoundsException -> L5
        r32[r52] = (byte) ((r9 >> 8) & 255);     // Catch: IndexOutOfBoundsException -> L5
        int r53 = r42 + 3;     // Catch: IndexOutOfBoundsException -> L5
        this.f10860h = r53;     // Catch: IndexOutOfBoundsException -> L5
        r32[r6] = (byte) ((r9 >> 16) & 255);     // Catch: IndexOutOfBoundsException -> L5
        this.f10860h = r42 + 4;     // Catch: IndexOutOfBoundsException -> L5
        r32[r53] = (byte) ((r9 >> 24) & 255);     // Catch: IndexOutOfBoundsException -> L5
        return;
    L5:
        e = move-exception;
        throw new C0670k(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Integer.valueOf(this.f10860h), Integer.valueOf(this.g), 1}), e);
    }

    @Override // com.google.protobuf.r
    public final void C0(int r22, long r32) {
        K0(r22, 1);
        D0(r32);
    }

    @Override // com.google.protobuf.r
    public final void D0(long r11) {
        byte[] r32 = this.f10859f;     // Catch: IndexOutOfBoundsException -> L5
        int r42 = this.f10860h;     // Catch: IndexOutOfBoundsException -> L5
        int r52 = r42 + 1;     // Catch: IndexOutOfBoundsException -> L5
        this.f10860h = r52;     // Catch: IndexOutOfBoundsException -> L5
        r32[r42] = (byte) (((int) r11) & 255);     // Catch: IndexOutOfBoundsException -> L5
        int r6 = r42 + 2;     // Catch: IndexOutOfBoundsException -> L5
        this.f10860h = r6;     // Catch: IndexOutOfBoundsException -> L5
        r32[r52] = (byte) (((int) (r11 >> 8)) & 255);     // Catch: IndexOutOfBoundsException -> L5
        int r53 = r42 + 3;     // Catch: IndexOutOfBoundsException -> L5
        this.f10860h = r53;     // Catch: IndexOutOfBoundsException -> L5
        r32[r6] = (byte) (((int) (r11 >> 16)) & 255);     // Catch: IndexOutOfBoundsException -> L5
        int r62 = r42 + 4;     // Catch: IndexOutOfBoundsException -> L5
        this.f10860h = r62;     // Catch: IndexOutOfBoundsException -> L5
        r32[r53] = (byte) (((int) (r11 >> 24)) & 255);     // Catch: IndexOutOfBoundsException -> L5
        int r54 = r42 + 5;     // Catch: IndexOutOfBoundsException -> L5
        this.f10860h = r54;     // Catch: IndexOutOfBoundsException -> L5
        r32[r62] = (byte) (((int) (r11 >> 32)) & 255);     // Catch: IndexOutOfBoundsException -> L5
        int r63 = r42 + 6;     // Catch: IndexOutOfBoundsException -> L5
        this.f10860h = r63;     // Catch: IndexOutOfBoundsException -> L5
        r32[r54] = (byte) (((int) (r11 >> 40)) & 255);     // Catch: IndexOutOfBoundsException -> L5
        int r55 = r42 + 7;     // Catch: IndexOutOfBoundsException -> L5
        this.f10860h = r55;     // Catch: IndexOutOfBoundsException -> L5
        r32[r63] = (byte) (((int) (r11 >> 48)) & 255);     // Catch: IndexOutOfBoundsException -> L5
        this.f10860h = r42 + 8;     // Catch: IndexOutOfBoundsException -> L5
        r32[r55] = (byte) (((int) (r11 >> 56)) & 255);     // Catch: IndexOutOfBoundsException -> L5
        return;
    L5:
        e = move-exception;
        throw new C0670k(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Integer.valueOf(this.f10860h), Integer.valueOf(this.g), 1}), e);
    }

    @Override // com.google.protobuf.r
    public final void E0(int r22, int r32) {
        K0(r22, 0);
        F0(r32);
    }

    @Override // com.google.protobuf.r
    public final void F0(int r32) {
        if (r32 < 0) goto L4;
        M0(r32);
        return;
    L4:
        O0(r32);
    }

    @Override // com.google.protobuf.r
    public final void G0(int r22, AbstractC0891a r32, InterfaceC0927s0 r42) {
        K0(r22, 2);
        M0(r32.c(r42));
        r42.g(r32, this.f10871c);
    }

    @Override // com.google.protobuf.r
    public final void H0(AbstractC0891a r32) {
        M0(((D) r32).c(null));
        r32.e(this);
    }

    @Override // com.google.protobuf.r
    public final void I0(int r22, String r32) {
        K0(r22, 2);
        J0(r32);
    }

    @Override // com.google.protobuf.r
    public final void J0(String r7) {
        int r02 = this.f10860h;
        int r12 = r.r0(r7.length() * 3);     // Catch: IndexOutOfBoundsException -> L8 N0 -> L10
        int r22 = r.r0(r7.length());     // Catch: IndexOutOfBoundsException -> L8 N0 -> L10
        byte[] r32 = this.f10859f;
        if (r22 != r12) goto L12;
        int r13 = r02 + r22;
        this.f10860h = r13;     // Catch: IndexOutOfBoundsException -> L8 N0 -> L10
        int r42 = P0();     // Catch: IndexOutOfBoundsException -> L8 N0 -> L10
        int r14 = O0.f10757a.P(r7, r32, r13, r42);     // Catch: IndexOutOfBoundsException -> L8 N0 -> L10
        this.f10860h = r02;     // Catch: IndexOutOfBoundsException -> L8 N0 -> L10
        M0((r14 - r02) - r22);     // Catch: IndexOutOfBoundsException -> L8 N0 -> L10
        this.f10860h = r14;     // Catch: IndexOutOfBoundsException -> L8 N0 -> L10
    L18:
        return;
    L12:
        M0(O0.c(r7));     // Catch: IndexOutOfBoundsException -> L8 N0 -> L10
        int r15 = this.f10860h;     // Catch: IndexOutOfBoundsException -> L8 N0 -> L10
        int r23 = P0();     // Catch: IndexOutOfBoundsException -> L8 N0 -> L10
        this.f10860h = O0.f10757a.P(r7, r32, r15, r23);     // Catch: IndexOutOfBoundsException -> L8 N0 -> L10
    L10:
        e = move-exception;
        this.f10860h = r02;
        u0(r7, e);
        return;
    L8:
        e = move-exception;
        throw new C0670k(e);
    }

    @Override // com.google.protobuf.r
    public final void K0(int r12, int r22) {
        M0((r12 << 3) | r22);
    }

    @Override // com.google.protobuf.r
    public final void L0(int r22, int r32) {
        K0(r22, 0);
        M0(r32);
    }

    @Override // com.google.protobuf.r
    public final void M0(int r8) {
    L3:
        int r12 = r8 & (-128);
        byte[] r22 = this.f10859f;
        if (r12 == 0) goto L5;
        int r13 = this.f10860h;     // Catch: IndexOutOfBoundsException -> L7
        this.f10860h = r13 + 1;     // Catch: IndexOutOfBoundsException -> L7
        r22[r13] = (byte) ((r8 & 127) | 128);     // Catch: IndexOutOfBoundsException -> L7
        r8 = r8 >>> 7;
    L7:
        e = move-exception;
        throw new C0670k(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Integer.valueOf(this.f10860h), Integer.valueOf(this.g), 1}), e);
    L5:
        int r14 = this.f10860h;     // Catch: IndexOutOfBoundsException -> L7
        this.f10860h = r14 + 1;     // Catch: IndexOutOfBoundsException -> L7
        r22[r14] = (byte) r8;     // Catch: IndexOutOfBoundsException -> L7
    }

    @Override // com.google.protobuf.r
    public final void N0(int r22, long r32) {
        K0(r22, 0);
        O0(r32);
    }

    @Override // com.google.protobuf.r
    public final void O0(long r11) {
        boolean r12 = r.f10870e;
        byte[] r7 = this.f10859f;
        if (r12 == false) goto L12;
        if (P0() < 10) goto L12;
    L7:
        if ((r11 & (-128)) == 0) goto L8;
        int r13 = this.f10860h;
        this.f10860h = r13 + 1;
        L0.l(r7, r13, (byte) ((((int) r11) & 127) | 128));
        r11 = r11 >>> 7;
        goto L7
    L8:
        int r14 = this.f10860h;
        this.f10860h = 1 + r14;
        L0.l(r7, r14, (byte) r11);
        return;
    L12:
        if ((r11 & (-128)) == 0) goto L13;
        int r15 = this.f10860h;     // Catch: IndexOutOfBoundsException -> L15
        this.f10860h = r15 + 1;     // Catch: IndexOutOfBoundsException -> L15
        r7[r15] = (byte) ((((int) r11) & 127) | 128);     // Catch: IndexOutOfBoundsException -> L15
        r11 = r11 >>> 7;
    L15:
        e = move-exception;
        throw new C0670k(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Integer.valueOf(this.f10860h), Integer.valueOf(this.g), 1}), e);
    L13:
        int r16 = this.f10860h;     // Catch: IndexOutOfBoundsException -> L15
        this.f10860h = r16 + 1;     // Catch: IndexOutOfBoundsException -> L15
        r7[r16] = (byte) r11;     // Catch: IndexOutOfBoundsException -> L15
    }

    public final int P0() {
        return this.g - this.f10860h;
    }

    public final void Q0(byte[] r52, int r6, int r7) {
        System.arraycopy(r52, r6, this.f10859f, this.f10860h, r7);     // Catch: IndexOutOfBoundsException -> L4
        this.f10860h += r7;
        return;
    L4:
        e = move-exception;
        throw new C0670k(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Integer.valueOf(this.f10860h), Integer.valueOf(this.g), Integer.valueOf(r7)}), e);
    }

    @Override // com.google.protobuf.x0
    public final void W(byte[] r12, int r22, int r32) {
        Q0(r12, r22, r32);
    }

    @Override // com.google.protobuf.r
    public final void v0(byte r8) {
        byte[] r12 = this.f10859f;     // Catch: IndexOutOfBoundsException -> L5
        int r22 = this.f10860h;     // Catch: IndexOutOfBoundsException -> L5
        this.f10860h = r22 + 1;     // Catch: IndexOutOfBoundsException -> L5
        r12[r22] = r8;     // Catch: IndexOutOfBoundsException -> L5
        return;
    L5:
        e = move-exception;
        throw new C0670k(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Integer.valueOf(this.f10860h), Integer.valueOf(this.g), 1}), e);
    }

    @Override // com.google.protobuf.r
    public final void w0(int r22, boolean r32) {
        K0(r22, 0);
        v0(r32 ? 1 : 0);
    }

    @Override // com.google.protobuf.r
    public final void x0(byte[] r22, int r32) {
        M0(r32);
        Q0(r22, 0, r32);
    }

    @Override // com.google.protobuf.r
    public final void y0(int r22, AbstractC0911k r32) {
        K0(r22, 2);
        z0(r32);
    }

    @Override // com.google.protobuf.r
    public final void z0(AbstractC0911k r22) {
        M0(r22.size());
        r22.w(this);
    }
}
