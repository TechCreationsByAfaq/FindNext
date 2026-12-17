package com.google.protobuf;

import java.util.Arrays;

/* renamed from: com.google.protobuf.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0913l extends AbstractC0919o {

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f10827d;

    /* renamed from: e, reason: collision with root package name */
    public int f10828e;

    /* renamed from: f, reason: collision with root package name */
    public int f10829f;
    public int g;

    /* renamed from: h, reason: collision with root package name */
    public final int f10830h;

    /* renamed from: i, reason: collision with root package name */
    public int f10831i;
    public int j;

    public C0913l(byte[] r12, int r22, int r32, boolean r42) {
        this.j = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
        this.f10827d = r12;
        this.f10828e = r32 + r22;
        this.g = r22;
        this.f10830h = r22;
    }

    @Override // com.google.protobuf.AbstractC0919o
    public final boolean A(int r6) {
        int r02 = r6 & 7;
        int r22 = 0;
        if (r02 == 0) goto L23;
        if (r02 != 1) goto L6;
        I(8);
        return true;
    L6:
        if (r02 != 2) goto L8;
        I(E());
        return true;
    L8:
        if (r02 == 3) goto L17;
        if (r02 != 4) goto L11;
        return false;
    L11:
        if (r02 != 5) goto L15;
        I(4);
        return true;
    L15:
        throw M.d();
    L17:
        B();
        a(((r6 >>> 3) << 3) | 4);
        return true;
    L23:
        int r62 = this.f10828e - this.g;
        byte[] r03 = this.f10827d;
        if (r62 < 10) goto L32;
    L25:
        if (r22 >= 10) goto L31;
        int r63 = this.g;
        this.g = r63 + 1;
        if (r03[r63] >= 0) goto L37;
        r22 = r22 + 1;
    L37:
        return true;
    L31:
        throw M.e();
    L32:
        if (r22 >= 10) goto L42;
        int r64 = this.g;
        if (r64 == this.f10828e) goto L40;
        this.g = r64 + 1;
        if (r03[r64] >= 0) goto L37;
        r22 = r22 + 1;
        goto L32
    L40:
        throw M.h();
    L42:
        throw M.e();
    }

    public final int C() {
        int r02 = this.g;
        if ((this.f10828e - r02) < 4) goto L7;
        this.g = r02 + 4;
        byte[] r12 = this.f10827d;
        int r22 = ((r12[r02] & 255) | ((r12[r02 + 1] & 255) << 8)) | ((r12[r02 + 2] & 255) << 16);
        return ((r12[r02 + 3] & 255) << 24) | r22;
    L7:
        throw M.h();
    }

    public final long D() {
        int r02 = this.g;
        if ((this.f10828e - r02) < 8) goto L7;
        this.g = r02 + 8;
        byte[] r12 = this.f10827d;
        return ((r12[r02 + 7] & 255) << 56) | (((((((r12[r02] & 255) | ((r12[r02 + 1] & 255) << 8)) | ((r12[r02 + 2] & 255) << 16)) | ((r12[r02 + 3] & 255) << 24)) | ((r12[r02 + 4] & 255) << 32)) | ((r12[r02 + 5] & 255) << 40)) | ((r12[r02 + 6] & 255) << 48));
    L7:
        throw M.h();
    }

    public final int E() {
        int r02 = this.g;
        int r12 = this.f10828e;
        if (r12 == r02) goto L36;
        int r22 = r02 + 1;
        byte[] r32 = this.f10827d;
        byte r42 = r32[r02];
        if (r42 < 0) goto L10;
        this.g = r22;
        return r42;
    L10:
        if ((r12 - r22) < 9) goto L36;
        int r13 = r02 + 2;
        int r23 = (r32[r22] << 7) ^ r42;
        if (r23 >= 0) goto L15;
        int r03 = r23 ^ (-128);
    L40:
        this.g = r13;
        return r03;
    L15:
        int r43 = r02 + 3;
        int r14 = (r32[r13] << 14) ^ r23;
        if (r14 < 0) goto L19;
        r03 = r14 ^ 16256;
    L18:
        r13 = r43;
        goto L40
    L19:
        int r24 = r02 + 4;
        int r15 = r14 ^ (r32[r43] << 21);
        if (r15 >= 0) goto L23;
        r03 = (-2080896) ^ r15;
    L22:
        r13 = r24;
        goto L40
    L23:
        r43 = r02 + 5;
        byte r25 = r32[r24];
        int r16 = (r15 ^ (r25 << 28)) ^ 266354560;
        if (r25 >= 0) goto L38;
        r24 = r02 + 6;
        if (r32[r43] >= 0) goto L39;
        r43 = r02 + 7;
        if (r32[r24] >= 0) goto L38;
        r24 = r02 + 8;
        if (r32[r43] >= 0) goto L39;
        r43 = r02 + 9;
        if (r32[r24] >= 0) goto L38;
        int r04 = r02 + 10;
        if (r32[r43] < 0) goto L36;
        r13 = r04;
        r03 = r16;
    L39:
        r03 = r16;
    L38:
        r03 = r16;
    L36:
        return (int) G();
    }

    public final long F() {
        int r02 = this.g;
        int r12 = this.f10828e;
        if (r12 == r02) goto L41;
        int r22 = r02 + 1;
        byte[] r32 = this.f10827d;
        byte r42 = r32[r02];
        if (r42 < 0) goto L10;
        this.g = r22;
        return r42;
    L10:
        if ((r12 - r22) < 9) goto L41;
        int r13 = r02 + 2;
        int r23 = (r32[r22] << 7) ^ r42;
        if (r23 >= 0) goto L15;
        long r24 = r23 ^ (-128);
    L44:
        this.g = r13;
        return r24;
    L15:
        int r43 = r02 + 3;
        int r14 = (r32[r13] << 14) ^ r23;
        if (r14 < 0) goto L18;
        r24 = r14 ^ 16256;
        r13 = r43;
        goto L44
    L18:
        int r25 = r02 + 4;
        int r15 = r14 ^ (r32[r43] << 21);
        if (r15 >= 0) goto L22;
        long r03 = (-2080896) ^ r15;
    L21:
        r13 = r25;
        r24 = r03;
        goto L44
    L22:
        long r44 = r15;
        r13 = r02 + 5;
        long r45 = r44 ^ (r32[r25] << 28);
        if (r45 < 0) goto L26;
        long r26 = 266354560;
    L25:
        r24 = r26 ^ r45;
        goto L44
    L26:
        r25 = r02 + 6;
        long r46 = r45 ^ (r32[r13] << 35);
        if (r46 >= 0) goto L30;
        long r04 = -34093383808L;
    L29:
        r03 = r04 ^ r46;
        goto L21
    L30:
        r13 = r02 + 7;
        r45 = r46 ^ (r32[r25] << 42);
        if (r45 < 0) goto L33;
        r26 = 4363953127296L;
        goto L25
    L33:
        r25 = r02 + 8;
        r46 = r45 ^ (r32[r13] << 49);
        if (r46 >= 0) goto L36;
        r04 = -558586000294016L;
        goto L29
    L36:
        r13 = r02 + 9;
        long r47 = (r46 ^ (r32[r25] << 56)) ^ 71499008037633920L;
        if (r47 >= 0) goto L43;
        int r05 = r02 + 10;
        if (r32[r13] < 0) goto L41;
        r13 = r05;
    L43:
        r24 = r47;
    L41:
        return G();
    }

    public final long G() {
        long r02 = 0;
        int r22 = 0;
    L4:
        if (r22 >= 64) goto L14;
        int r32 = this.g;
        if (r32 == this.f10828e) goto L12;
        this.g = r32 + 1;
        r02 = r02 | ((r3 & 127) << r22);
        if ((this.f10827d[r32] & 128) == 0) goto L9;
        r22 = r22 + 7;
        goto L4
    L9:
        return r02;
    L12:
        throw M.h();
    L14:
        throw M.e();
    }

    public final void H() {
        int r02 = this.f10828e + this.f10829f;
        this.f10828e = r02;
        int r12 = r02 - this.f10830h;
        int r22 = this.j;
        if (r12 <= r22) goto L5;
        int r13 = r12 - r22;
        this.f10829f = r13;
        this.f10828e = r02 - r13;
        return;
    L5:
        this.f10829f = 0;
    }

    public final void I(int r32) {
        if (r32 < 0) goto L7;
        int r02 = this.f10828e;
        int r12 = this.g;
        if (r32 > (r02 - r12)) goto L7;
        this.g = r12 + r32;
        return;
    L7:
        if (r32 >= 0) goto L11;
        throw M.f();
    L11:
        throw M.h();
    }

    @Override // com.google.protobuf.AbstractC0919o
    public final void a(int r22) {
        if (this.f10831i != r22) goto L6;
        return;
    L6:
        throw M.a();
    }

    @Override // com.google.protobuf.AbstractC0919o
    public final int d() {
        return this.g - this.f10830h;
    }

    @Override // com.google.protobuf.AbstractC0919o
    public final boolean e() {
        if (this.g != this.f10828e) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.google.protobuf.AbstractC0919o
    public final void g(int r12) {
        this.j = r12;
        H();
    }

    @Override // com.google.protobuf.AbstractC0919o
    public final int h(int r22) {
        if (r22 < 0) goto L14;
        int r02 = d() + r22;
        if (r02 < 0) goto L12;
        int r23 = this.j;
        if (r02 > r23) goto L10;
        this.j = r02;
        H();
        return r23;
    L10:
        throw M.h();
    L12:
        throw M.g();
    L14:
        throw M.f();
    }

    @Override // com.google.protobuf.AbstractC0919o
    public final boolean i() {
        if (F() == 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.google.protobuf.AbstractC0919o
    public final C0909j j() {
        int r02 = E();
        byte[] r12 = this.f10827d;
        if (r02 <= 0) goto L8;
        int r22 = this.f10828e;
        int r32 = this.g;
        if (r02 > (r22 - r32)) goto L8;
        C0909j r13 = AbstractC0911k.k(r12, r32, r02);
        this.g += r02;
        return r13;
    L8:
        if (r02 == 0) goto L10;
        if (r02 <= 0) goto L15;
        int r23 = this.f10828e;
        int r33 = this.g;
        if (r02 > (r23 - r33)) goto L15;
        int r03 = r02 + r33;
        this.g = r03;
        byte[] r04 = Arrays.copyOfRange(r12, r33, r03);
    L18:
        C0909j r14 = AbstractC0911k.f10824b;
        return new C0909j(r04);
    L15:
        if (r02 > 0) goto L23;
        if (r02 != 0) goto L21;
        r04 = K.f10724b;
        goto L18
    L21:
        throw M.f();
    L23:
        throw M.h();
    L10:
        return AbstractC0911k.f10824b;
    }

    @Override // com.google.protobuf.AbstractC0919o
    public final double k() {
        return Double.longBitsToDouble(D());
    }

    @Override // com.google.protobuf.AbstractC0919o
    public final int l() {
        return E();
    }

    @Override // com.google.protobuf.AbstractC0919o
    public final int m() {
        return C();
    }

    @Override // com.google.protobuf.AbstractC0919o
    public final long n() {
        return D();
    }

    @Override // com.google.protobuf.AbstractC0919o
    public final float o() {
        return Float.intBitsToFloat(C());
    }

    @Override // com.google.protobuf.AbstractC0919o
    public final int p() {
        return E();
    }

    @Override // com.google.protobuf.AbstractC0919o
    public final long q() {
        return F();
    }

    @Override // com.google.protobuf.AbstractC0919o
    public final int r() {
        return C();
    }

    @Override // com.google.protobuf.AbstractC0919o
    public final long s() {
        return D();
    }

    @Override // com.google.protobuf.AbstractC0919o
    public final int t() {
        return AbstractC0919o.b(E());
    }

    @Override // com.google.protobuf.AbstractC0919o
    public final long u() {
        return AbstractC0919o.c(F());
    }

    @Override // com.google.protobuf.AbstractC0919o
    public final String v() {
        int r02 = E();
        if (r02 <= 0) goto L8;
        int r12 = this.f10828e;
        int r22 = this.g;
        if (r02 > (r12 - r22)) goto L8;
        String r13 = new String(this.f10827d, r22, r02, K.f10723a);
        this.g += r02;
        return r13;
    L8:
        if (r02 != 0) goto L11;
        return "";
    L11:
        if (r02 >= 0) goto L15;
        throw M.f();
    L15:
        throw M.h();
    }

    @Override // com.google.protobuf.AbstractC0919o
    public final String w() {
        int r02 = E();
        if (r02 <= 0) goto L8;
        int r12 = this.f10828e;
        int r22 = this.g;
        if (r02 > (r12 - r22)) goto L8;
        String r13 = O0.f10757a.H(this.f10827d, r22, r02);
        this.g += r02;
        return r13;
    L8:
        if (r02 != 0) goto L11;
        return "";
    L11:
        if (r02 > 0) goto L15;
        throw M.f();
    L15:
        throw M.h();
    }

    @Override // com.google.protobuf.AbstractC0919o
    public final int x() {
        if (e() == false) goto L6;
        this.f10831i = 0;
        return 0;
    L6:
        int r02 = E();
        this.f10831i = r02;
        if ((r02 >>> 3) == 0) goto L10;
        return r02;
    L10:
        throw M.b();
    }

    @Override // com.google.protobuf.AbstractC0919o
    public final int y() {
        return E();
    }

    @Override // com.google.protobuf.AbstractC0919o
    public final long z() {
        return F();
    }
}
