package com.google.protobuf;

import androidx.datastore.preferences.protobuf.C0670k;
import java.io.OutputStream;

/* renamed from: com.google.protobuf.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0923q extends r {

    /* renamed from: f, reason: collision with root package name */
    public final byte[] f10863f;
    public final int g;

    /* renamed from: h, reason: collision with root package name */
    public int f10864h;

    /* renamed from: i, reason: collision with root package name */
    public final OutputStream f10865i;

    public C0923q(OutputStream r22, int r32) {
        if (r32 < 0) goto L11;
        int r33 = Math.max(r32, 20);
        this.f10863f = new byte[r33];
        this.g = r33;
        if (r22 == null) goto L9;
        this.f10865i = r22;
        return;
    L9:
        throw new NullPointerException("out");
    L11:
        throw new IllegalArgumentException("bufferSize must be >= 0");
    }

    @Override // com.google.protobuf.r
    public final void A0(int r22, int r32) {
        V0(14);
        R0(r22, 5);
        P0(r32);
    }

    @Override // com.google.protobuf.r
    public final void B0(int r22) {
        V0(4);
        P0(r22);
    }

    @Override // com.google.protobuf.r
    public final void C0(int r22, long r32) {
        V0(18);
        R0(r22, 1);
        Q0(r32);
    }

    @Override // com.google.protobuf.r
    public final void D0(long r22) {
        V0(8);
        Q0(r22);
    }

    @Override // com.google.protobuf.r
    public final void E0(int r22, int r32) {
        V0(20);
        R0(r22, 0);
        if (r32 < 0) goto L5;
        S0(r32);
        return;
    L5:
        T0(r32);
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
        int r02 = r7.length() * 3;     // Catch: N0 -> L7
        int r12 = r.r0(r02);     // Catch: N0 -> L7
        int r22 = r12 + r02;
        int r32 = this.g;
        if (r22 <= r32) goto L10;
        byte[] r13 = new byte[r02];     // Catch: N0 -> L7
        int r03 = O0.f10757a.P(r7, r13, 0, r02);     // Catch: N0 -> L7
        M0(r03);     // Catch: N0 -> L7
        W0(r13, 0, r03);     // Catch: N0 -> L7
        return;
    L10:
        if (r22 <= (r32 - this.f10864h)) goto L12;
        U0();     // Catch: N0 -> L7
    L12:
        int r04 = r.r0(r7.length());     // Catch: N0 -> L7
        int r23 = this.f10864h;     // Catch: N0 -> L7
        byte[] r42 = this.f10863f;
        if (r04 != r12) goto L21;
        int r14 = r23 + r04;
        this.f10864h = r14;     // Catch: ArrayIndexOutOfBoundsException -> L17 N0 -> L19
        x0 r52 = O0.f10757a;     // Catch: ArrayIndexOutOfBoundsException -> L17 N0 -> L19
        int r15 = r52.P(r7, r42, r14, r32 - r14);     // Catch: ArrayIndexOutOfBoundsException -> L17 N0 -> L19
        this.f10864h = r23;     // Catch: ArrayIndexOutOfBoundsException -> L17 N0 -> L19
        S0((r15 - r23) - r04);     // Catch: ArrayIndexOutOfBoundsException -> L17 N0 -> L19
        this.f10864h = r15;     // Catch: ArrayIndexOutOfBoundsException -> L17 N0 -> L19
    L30:
        return;
    L21:
        int r05 = O0.c(r7);     // Catch: ArrayIndexOutOfBoundsException -> L17 N0 -> L19
        S0(r05);     // Catch: ArrayIndexOutOfBoundsException -> L17 N0 -> L19
        int r16 = this.f10864h;     // Catch: ArrayIndexOutOfBoundsException -> L17 N0 -> L19
        this.f10864h = O0.f10757a.P(r7, r42, r16, r05);     // Catch: ArrayIndexOutOfBoundsException -> L17 N0 -> L19
    L19:
        e = move-exception;
        this.f10864h = r23;     // Catch: N0 -> L7
        throw e;     // Catch: N0 -> L7
    L17:
        e = move-exception;
        throw new C0670k(e);     // Catch: N0 -> L7
    L7:
        e = move-exception;
        u0(r7, e);
    }

    @Override // com.google.protobuf.r
    public final void K0(int r12, int r22) {
        M0((r12 << 3) | r22);
    }

    @Override // com.google.protobuf.r
    public final void L0(int r22, int r32) {
        V0(20);
        R0(r22, 0);
        S0(r32);
    }

    @Override // com.google.protobuf.r
    public final void M0(int r22) {
        V0(5);
        S0(r22);
    }

    @Override // com.google.protobuf.r
    public final void N0(int r22, long r32) {
        V0(20);
        R0(r22, 0);
        T0(r32);
    }

    @Override // com.google.protobuf.r
    public final void O0(long r22) {
        V0(10);
        T0(r22);
    }

    public final void P0(int r6) {
        int r02 = this.f10864h;
        int r12 = r02 + 1;
        this.f10864h = r12;
        byte[] r32 = this.f10863f;
        r32[r02] = (byte) (r6 & 255);
        int r22 = r02 + 2;
        this.f10864h = r22;
        r32[r12] = (byte) ((r6 >> 8) & 255);
        int r13 = r02 + 3;
        this.f10864h = r13;
        r32[r22] = (byte) ((r6 >> 16) & 255);
        this.f10864h = r02 + 4;
        r32[r13] = (byte) ((r6 >> 24) & 255);
    }

    public final void Q0(long r10) {
        int r02 = this.f10864h;
        int r12 = r02 + 1;
        this.f10864h = r12;
        byte[] r52 = this.f10863f;
        r52[r02] = (byte) (r10 & 255);
        int r42 = r02 + 2;
        this.f10864h = r42;
        r52[r12] = (byte) ((r10 >> 8) & 255);
        int r13 = r02 + 3;
        this.f10864h = r13;
        r52[r42] = (byte) ((r10 >> 16) & 255);
        int r43 = r02 + 4;
        this.f10864h = r43;
        r52[r13] = (byte) (255 & (r10 >> 24));
        int r14 = r02 + 5;
        this.f10864h = r14;
        r52[r43] = (byte) (((int) (r10 >> 32)) & 255);
        int r22 = r02 + 6;
        this.f10864h = r22;
        r52[r14] = (byte) (((int) (r10 >> 40)) & 255);
        int r15 = r02 + 7;
        this.f10864h = r15;
        r52[r22] = (byte) (((int) (r10 >> 48)) & 255);
        this.f10864h = r02 + 8;
        r52[r15] = (byte) (((int) (r10 >> 56)) & 255);
    }

    public final void R0(int r12, int r22) {
        S0((r12 << 3) | r22);
    }

    public final void S0(int r52) {
        boolean r02 = r.f10870e;
        byte[] r12 = this.f10863f;
        if (r02 == false) goto L10;
    L5:
        if ((r52 & (-128)) == 0) goto L6;
        int r03 = this.f10864h;
        this.f10864h = r03 + 1;
        L0.l(r12, r03, (byte) ((r52 & 127) | 128));
        r52 = r52 >>> 7;
        goto L5
    L6:
        int r04 = this.f10864h;
        this.f10864h = r04 + 1;
        L0.l(r12, r04, (byte) r52);
        return;
    L10:
        if ((r52 & (-128)) == 0) goto L11;
        int r05 = this.f10864h;
        this.f10864h = r05 + 1;
        r12[r05] = (byte) ((r52 & 127) | 128);
        r52 = r52 >>> 7;
        goto L10
    L11:
        int r06 = this.f10864h;
        this.f10864h = r06 + 1;
        r12[r06] = (byte) r52;
    }

    public final void T0(long r10) {
        boolean r02 = r.f10870e;
        byte[] r6 = this.f10863f;
        if (r02 == false) goto L10;
    L5:
        if ((r10 & (-128)) == 0) goto L6;
        int r03 = this.f10864h;
        this.f10864h = r03 + 1;
        L0.l(r6, r03, (byte) ((((int) r10) & 127) | 128));
        r10 = r10 >>> 7;
        goto L5
    L6:
        int r04 = this.f10864h;
        this.f10864h = r04 + 1;
        L0.l(r6, r04, (byte) r10);
        return;
    L10:
        if ((r10 & (-128)) == 0) goto L11;
        int r05 = this.f10864h;
        this.f10864h = r05 + 1;
        r6[r05] = (byte) ((((int) r10) & 127) | 128);
        r10 = r10 >>> 7;
        goto L10
    L11:
        int r06 = this.f10864h;
        this.f10864h = r06 + 1;
        r6[r06] = (byte) r10;
    }

    public final void U0() {
        int r02 = this.f10864h;
        this.f10865i.write(this.f10863f, 0, r02);
        this.f10864h = 0;
    }

    public final void V0(int r32) {
        if ((this.g - this.f10864h) >= r32) goto L6;
        U0();
        return;
    }

    @Override // com.google.protobuf.x0
    public final void W(byte[] r12, int r22, int r32) {
        W0(r12, r22, r32);
    }

    public final void W0(byte[] r52, int r6, int r7) {
        int r02 = this.f10864h;
        int r12 = this.g;
        int r22 = r12 - r02;
        byte[] r32 = this.f10863f;
        if (r22 < r7) goto L5;
        System.arraycopy(r52, r6, r32, r02, r7);
        this.f10864h += r7;
        return;
    L5:
        System.arraycopy(r52, r6, r32, r02, r22);
        int r62 = r6 + r22;
        int r72 = r7 - r22;
        this.f10864h = r12;
        U0();
        if (r72 > r12) goto L8;
        System.arraycopy(r52, r62, r32, 0, r72);
        this.f10864h = r72;
        return;
    L8:
        this.f10865i.write(r52, r62, r72);
    }

    @Override // com.google.protobuf.r
    public final void v0(byte r32) {
        if (this.f10864h != this.g) goto L5;
        U0();
    L5:
        int r02 = this.f10864h;
        this.f10864h = r02 + 1;
        this.f10863f[r02] = r32;
    }

    @Override // com.google.protobuf.r
    public final void w0(int r22, boolean r32) {
        V0(11);
        R0(r22, 0);
        byte r23 = r32 ? 1 : 0;
        int r33 = this.f10864h;
        this.f10864h = r33 + 1;
        this.f10863f[r33] = r23;
    }

    @Override // com.google.protobuf.r
    public final void x0(byte[] r22, int r32) {
        M0(r32);
        W0(r22, 0, r32);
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
