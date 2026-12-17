package com.google.protobuf;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.google.protobuf.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0915m extends AbstractC0919o {

    /* renamed from: d, reason: collision with root package name */
    public final Iterator f10832d;

    /* renamed from: e, reason: collision with root package name */
    public ByteBuffer f10833e;

    /* renamed from: f, reason: collision with root package name */
    public int f10834f;
    public int g;

    /* renamed from: h, reason: collision with root package name */
    public int f10835h;

    /* renamed from: i, reason: collision with root package name */
    public int f10836i;
    public int j;

    /* renamed from: k, reason: collision with root package name */
    public long f10837k;

    /* renamed from: l, reason: collision with root package name */
    public long f10838l;

    /* renamed from: m, reason: collision with root package name */
    public long f10839m;

    public C0915m(int r22, ArrayList r32) {
        this.f10835h = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
        this.f10834f = r22;
        this.f10832d = r32.iterator();
        this.j = 0;
        if (r22 != 0) goto L5;
        this.f10833e = K.f10725c;
        this.f10837k = 0;
        this.f10838l = 0;
        this.f10839m = 0;
        return;
    L5:
        M();
    }

    @Override // com.google.protobuf.AbstractC0919o
    public final boolean A(int r6) {
        int r02 = r6 & 7;
        int r12 = 0;
        if (r02 == 0) goto L24;
        if (r02 != 1) goto L6;
        L(8);
        return true;
    L6:
        if (r02 != 2) goto L8;
        L(H());
        return true;
    L8:
        if (r02 == 3) goto L17;
        if (r02 != 4) goto L11;
        return false;
    L11:
        if (r02 != 5) goto L15;
        L(4);
        return true;
    L15:
        throw M.d();
    L17:
        B();
        a(((r6 >>> 3) << 3) | 4);
        return true;
    L24:
        if (r12 >= 10) goto L30;
        if (D() >= 0) goto L27;
        r12 = r12 + 1;
        goto L24
    L27:
        return true;
    L30:
        throw M.e();
    }

    public final long C() {
        return this.f10839m - this.f10837k;
    }

    public final byte D() {
        if (C() == 0) goto L5;
    L9:
        long r02 = this.f10837k;
        this.f10837k = 1 + r02;
        return L0.f10729c.e(r02);
    L5:
        if (this.f10832d.hasNext() == false) goto L8;
        M();
        goto L9
    L8:
        throw M.h();
    }

    public final void E(byte[] r13, int r14) {
        if (r14 >= 0) goto L4;
    L16:
        if (r14 > 0) goto L22;
        if (r14 != 0) goto L20;
        return;
    L20:
        throw M.f();
    L22:
        throw M.h();
    L4:
        if (r14 > K()) goto L16;
        int r02 = r14;
    L6:
        if (r02 <= 0) goto L15;
        if (C() != 0) goto L14;
        if (this.f10832d.hasNext() == false) goto L13;
        M();
        goto L14
    L13:
        throw M.h();
    L14:
        int r12 = Math.min(r02, (int) C());
        long r10 = r12;
        L0.f10729c.c(this.f10837k, r13, r14 - r02, r10);
        r02 = r02 - r12;
        this.f10837k += r10;
        goto L6
    }

    public final int F() {
        if (C() < 4) goto L7;
        long r02 = this.f10837k;
        this.f10837k = 4 + r02;
        K0 r22 = L0.f10729c;
        int r32 = ((r22.e(r02) & 255) | ((r22.e(1 + r02) & 255) << 8)) | ((r22.e(2 + r02) & 255) << 16);
        return ((r22.e(r02 + 3) & 255) << 24) | r32;
    L7:
        return (((D() & 255) | ((D() & 255) << 8)) | ((D() & 255) << 16)) | ((D() & 255) << 24);
    }

    public final long G() {
        if (C() < 8) goto L7;
        long r13 = this.f10837k;
        this.f10837k = 8 + r13;
        long r32 = ((((((r1.e(r13) & 255) | ((r1.e(r13 + 1) & 255) << 8)) | ((r1.e(2 + r13) & 255) << 16)) | ((r1.e(3 + r13) & 255) << 24)) | ((r1.e(4 + r13) & 255) << 32)) | ((r1.e(5 + r13) & 255) << 40)) | ((r1.e(6 + r13) & 255) << 48);
        byte r12 = L0.f10729c.e(r13 + 7);
    L6:
        return ((r12 & 255) << 56) | r32;
    L7:
        r32 = ((((((D() & 255) | ((D() & 255) << 8)) | ((D() & 255) << 16)) | ((D() & 255) << 24)) | ((D() & 255) << 32)) | ((D() & 255) << 40)) | ((D() & 255) << 48);
        r12 = D();
        goto L6
    }

    public final int H() {
        long r02 = this.f10837k;
        if (this.f10839m == r02) goto L36;
        long r42 = r02 + 1;
        K0 r6 = L0.f10729c;
        byte r7 = r6.e(r02);
        if (r7 < 0) goto L10;
        this.f10837k++;
        return r7;
    L10:
        if ((this.f10839m - this.f10837k) < 10) goto L36;
        long r22 = 2 + r02;
        int r43 = (r6.e(r42) << 7) ^ r7;
        if (r43 >= 0) goto L15;
        int r03 = r43 ^ (-128);
    L40:
        this.f10837k = r22;
        return r03;
    L15:
        long r10 = 3 + r02;
        int r23 = (r6.e(r22) << 14) ^ r43;
        if (r23 < 0) goto L19;
        r03 = r23 ^ 16256;
    L18:
        r22 = r10;
        goto L40
    L19:
        long r32 = 4 + r02;
        int r24 = r23 ^ (r6.e(r10) << 21);
        if (r24 >= 0) goto L23;
        r03 = (-2080896) ^ r24;
    L22:
        r22 = r32;
        goto L40
    L23:
        r10 = 5 + r02;
        byte r33 = r6.e(r32);
        int r25 = (r24 ^ (r33 << 28)) ^ 266354560;
        if (r33 >= 0) goto L38;
        r32 = 6 + r02;
        if (r6.e(r10) >= 0) goto L39;
        r10 = 7 + r02;
        if (r6.e(r32) >= 0) goto L38;
        r32 = 8 + r02;
        if (r6.e(r10) >= 0) goto L39;
        r10 = 9 + r02;
        if (r6.e(r32) >= 0) goto L38;
        long r04 = r02 + 10;
        if (r6.e(r10) < 0) goto L36;
        r03 = r25;
        r22 = r04;
    L39:
        r03 = r25;
    L38:
        r03 = r25;
    L36:
        return (int) J();
    }

    public final long I() {
        long r12 = this.f10837k;
        if (this.f10839m == r12) goto L42;
        long r52 = r12 + 1;
        K0 r7 = L0.f10729c;
        byte r8 = r7.e(r12);
        if (r8 < 0) goto L10;
        this.f10837k++;
        return r8;
    L10:
        if ((this.f10839m - this.f10837k) < 10) goto L42;
        long r32 = 2 + r12;
        int r53 = (r7.e(r52) << 7) ^ r8;
        if (r53 >= 0) goto L15;
        long r13 = r53 ^ (-128);
    L45:
        this.f10837k = r32;
        return r13;
    L15:
        long r11 = 3 + r12;
        int r33 = (r7.e(r32) << 14) ^ r53;
        if (r33 < 0) goto L19;
        r13 = r33 ^ 16256;
    L18:
        r32 = r11;
        goto L45
    L19:
        long r42 = 4 + r12;
        int r34 = r33 ^ (r7.e(r11) << 21);
        if (r34 >= 0) goto L22;
        r13 = (-2080896) ^ r34;
        r32 = r42;
        goto L45
    L22:
        long r132 = 5 + r12;
        long r35 = (r7.e(r42) << 28) ^ r34;
        if (r35 < 0) goto L27;
        long r14 = 266354560;
    L25:
        r13 = r14 ^ r35;
    L26:
        r32 = r132;
        goto L45
    L27:
        r11 = 6 + r12;
        long r36 = r35 ^ (r7.e(r132) << 35);
        if (r36 >= 0) goto L31;
        long r15 = -34093383808L;
    L30:
        r13 = r15 ^ r36;
        goto L18
    L31:
        r132 = 7 + r12;
        r35 = r36 ^ (r7.e(r11) << 42);
        if (r35 < 0) goto L34;
        r14 = 4363953127296L;
        goto L25
    L34:
        r11 = 8 + r12;
        r36 = r35 ^ (r7.e(r132) << 49);
        if (r36 >= 0) goto L37;
        r15 = -558586000294016L;
        goto L30
    L37:
        r132 = 9 + r12;
        long r37 = (r36 ^ (r7.e(r11) << 56)) ^ 71499008037633920L;
        if (r37 >= 0) goto L44;
        long r16 = r12 + 10;
        if (r7.e(r132) < 0) goto L42;
        r13 = r37;
        r32 = r16;
        goto L45
    L44:
        r13 = r37;
    L42:
        return J();
    }

    public final long J() {
        long r02 = 0;
        int r22 = 0;
    L4:
        if (r22 >= 64) goto L10;
        r02 = r02 | ((r3 & 127) << r22);
        if ((D() & 128) == 0) goto L7;
        r22 = r22 + 7;
        goto L4
    L7:
        return r02;
    L10:
        throw M.e();
    }

    public final int K() {
        return (int) (((this.f10834f - this.j) - this.f10837k) + this.f10838l);
    }

    public final void L(int r7) {
        if (r7 >= 0) goto L4;
    L15:
        if (r7 >= 0) goto L19;
        throw M.f();
    L19:
        throw M.h();
    L4:
        if (r7 > (((this.f10834f - this.j) - this.f10837k) + this.f10838l)) goto L15;
    L5:
        if (r7 <= 0) goto L14;
        if (C() != 0) goto L13;
        if (this.f10832d.hasNext() == false) goto L12;
        M();
        goto L13
    L12:
        throw M.h();
    L13:
        int r02 = Math.min(r7, (int) C());
        r7 = r7 - r02;
        this.f10837k += r02;
        goto L5
    }

    public final void M() {
        ByteBuffer r02 = (ByteBuffer) this.f10832d.next();
        this.f10833e = r02;
        this.j += (int) (this.f10837k - this.f10838l);
        long r03 = r02.position();
        this.f10837k = r03;
        this.f10838l = r03;
        this.f10839m = this.f10833e.limit();
        long r04 = L0.f10729c.j(L0.g, this.f10833e);
        this.f10837k += r04;
        this.f10838l += r04;
        this.f10839m += r04;
    }

    @Override // com.google.protobuf.AbstractC0919o
    public final void a(int r22) {
        if (this.f10836i != r22) goto L6;
        return;
    L6:
        throw M.a();
    }

    @Override // com.google.protobuf.AbstractC0919o
    public final int d() {
        return (int) ((this.j + this.f10837k) - this.f10838l);
    }

    @Override // com.google.protobuf.AbstractC0919o
    public final boolean e() {
        if (((this.j + this.f10837k) - this.f10838l) != this.f10834f) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.google.protobuf.AbstractC0919o
    public final void g(int r32) {
        this.f10835h = r32;
        int r02 = this.f10834f + this.g;
        this.f10834f = r02;
        if (r02 <= r32) goto L5;
        int r33 = r02 - r32;
        this.g = r33;
        this.f10834f = r02 - r33;
        return;
    L5:
        this.g = 0;
    }

    @Override // com.google.protobuf.AbstractC0919o
    public final int h(int r42) {
        if (r42 < 0) goto L13;
        int r02 = d() + r42;
        int r43 = this.f10835h;
        if (r02 > r43) goto L11;
        this.f10835h = r02;
        int r12 = this.f10834f + this.g;
        this.f10834f = r12;
        if (r12 <= r02) goto L8;
        int r03 = r12 - r02;
        this.g = r03;
        this.f10834f = r12 - r03;
    L9:
        return r43;
    L8:
        this.g = 0;
        goto L9
    L11:
        throw M.h();
    L13:
        throw M.f();
    }

    @Override // com.google.protobuf.AbstractC0919o
    public final boolean i() {
        if (I() == 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.google.protobuf.AbstractC0919o
    public final C0909j j() {
        int r02 = H();
        if (r02 <= 0) goto L8;
        long r9 = r02;
        long r12 = this.f10839m;
        long r32 = this.f10837k;
        if (r9 > (r12 - r32)) goto L8;
        byte[] r03 = new byte[r02];
        L0.f10729c.c(r32, r03, 0, r9);
        this.f10837k += r9;
        C0909j r13 = AbstractC0911k.f10824b;
        return new C0909j(r03);
    L8:
        if (r02 > 0) goto L10;
    L13:
        if (r02 == 0) goto L15;
        if (r02 >= 0) goto L20;
        throw M.f();
    L20:
        throw M.h();
    L15:
        return AbstractC0911k.f10824b;
    L10:
        if (r02 > K()) goto L13;
        byte[] r14 = new byte[r02];
        E(r14, r02);
        C0909j r04 = AbstractC0911k.f10824b;
        return new C0909j(r14);
    }

    @Override // com.google.protobuf.AbstractC0919o
    public final double k() {
        return Double.longBitsToDouble(G());
    }

    @Override // com.google.protobuf.AbstractC0919o
    public final int l() {
        return H();
    }

    @Override // com.google.protobuf.AbstractC0919o
    public final int m() {
        return F();
    }

    @Override // com.google.protobuf.AbstractC0919o
    public final long n() {
        return G();
    }

    @Override // com.google.protobuf.AbstractC0919o
    public final float o() {
        return Float.intBitsToFloat(F());
    }

    @Override // com.google.protobuf.AbstractC0919o
    public final int p() {
        return H();
    }

    @Override // com.google.protobuf.AbstractC0919o
    public final long q() {
        return I();
    }

    @Override // com.google.protobuf.AbstractC0919o
    public final int r() {
        return F();
    }

    @Override // com.google.protobuf.AbstractC0919o
    public final long s() {
        return G();
    }

    @Override // com.google.protobuf.AbstractC0919o
    public final int t() {
        return AbstractC0919o.b(H());
    }

    @Override // com.google.protobuf.AbstractC0919o
    public final long u() {
        return AbstractC0919o.c(I());
    }

    @Override // com.google.protobuf.AbstractC0919o
    public final String v() {
        int r02 = H();
        if (r02 <= 0) goto L8;
        long r9 = r02;
        long r12 = this.f10839m;
        long r32 = this.f10837k;
        if (r9 > (r12 - r32)) goto L8;
        byte[] r03 = new byte[r02];
        L0.f10729c.c(r32, r03, 0, r9);
        String r13 = new String(r03, K.f10723a);
        this.f10837k += r9;
        return r13;
    L8:
        if (r02 > 0) goto L10;
    L13:
        if (r02 != 0) goto L16;
        return "";
    L16:
        if (r02 >= 0) goto L20;
        throw M.f();
    L20:
        throw M.h();
    L10:
        if (r02 > K()) goto L13;
        byte[] r14 = new byte[r02];
        E(r14, r02);
        return new String(r14, K.f10723a);
    }

    @Override // com.google.protobuf.AbstractC0919o
    public final String w() {
        int r02 = H();
        if (r02 <= 0) goto L8;
        long r12 = r02;
        long r32 = this.f10839m;
        long r52 = this.f10837k;
        if (r12 > (r32 - r52)) goto L8;
        String r03 = O0.b(this.f10833e, (int) (r52 - this.f10838l), r02);
        this.f10837k += r12;
        return r03;
    L8:
        if (r02 >= 0) goto L10;
    L13:
        if (r02 != 0) goto L16;
        return "";
    L16:
        if (r02 > 0) goto L20;
        throw M.f();
    L20:
        throw M.h();
    L10:
        if (r02 > K()) goto L13;
        byte[] r13 = new byte[r02];
        E(r13, r02);
        return O0.f10757a.H(r13, 0, r02);
    }

    @Override // com.google.protobuf.AbstractC0919o
    public final int x() {
        if (e() == false) goto L6;
        this.f10836i = 0;
        return 0;
    L6:
        int r02 = H();
        this.f10836i = r02;
        if ((r02 >>> 3) == 0) goto L10;
        return r02;
    L10:
        throw M.b();
    }

    @Override // com.google.protobuf.AbstractC0919o
    public final int y() {
        return H();
    }

    @Override // com.google.protobuf.AbstractC0919o
    public final long z() {
        return I();
    }
}
