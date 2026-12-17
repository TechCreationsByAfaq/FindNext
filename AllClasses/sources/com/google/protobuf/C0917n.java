package com.google.protobuf;

import A.AbstractC0028w;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.google.protobuf.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0917n extends AbstractC0919o {

    /* renamed from: d, reason: collision with root package name */
    public final InputStream f10843d;

    /* renamed from: e, reason: collision with root package name */
    public final byte[] f10844e;

    /* renamed from: f, reason: collision with root package name */
    public int f10845f;
    public int g;

    /* renamed from: h, reason: collision with root package name */
    public int f10846h;

    /* renamed from: i, reason: collision with root package name */
    public int f10847i;
    public int j;

    /* renamed from: k, reason: collision with root package name */
    public int f10848k;

    public C0917n(InputStream r22) {
        this.f10848k = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
        Charset r02 = K.f10723a;
        this.f10843d = r22;
        this.f10844e = new byte[4096];
        this.f10845f = 0;
        this.f10846h = 0;
        this.j = 0;
    }

    @Override // com.google.protobuf.AbstractC0919o
    public final boolean A(int r6) {
        int r02 = r6 & 7;
        int r22 = 0;
        if (r02 == 0) goto L23;
        if (r02 != 1) goto L6;
        M(8);
        return true;
    L6:
        if (r02 != 2) goto L8;
        M(H());
        return true;
    L8:
        if (r02 == 3) goto L17;
        if (r02 != 4) goto L11;
        return false;
    L11:
        if (r02 != 5) goto L15;
        M(4);
        return true;
    L15:
        throw M.d();
    L17:
        B();
        a(((r6 >>> 3) << 3) | 4);
        return true;
    L23:
        int r62 = this.f10845f - this.f10846h;
        byte[] r03 = this.f10844e;
        if (r62 < 10) goto L32;
    L25:
        if (r22 >= 10) goto L31;
        int r63 = this.f10846h;
        this.f10846h = r63 + 1;
        if (r03[r63] >= 0) goto L38;
        r22 = r22 + 1;
    L38:
        return true;
    L31:
        throw M.e();
    L32:
        if (r22 >= 10) goto L41;
        if (this.f10846h != this.f10845f) goto L36;
        L(1);
    L36:
        int r64 = this.f10846h;
        this.f10846h = r64 + 1;
        if (r03[r64] >= 0) goto L38;
        r22 = r22 + 1;
        goto L32
    L41:
        throw M.e();
    }

    public final byte[] C(int r6) {
        byte[] r02 = D(r6);
        if (r02 == null) goto L5;
        return r02;
    L5:
        int r03 = this.f10846h;
        int r12 = this.f10845f;
        int r22 = r12 - r03;
        this.j += r12;
        this.f10846h = 0;
        this.f10845f = 0;
        ArrayList r32 = E(r6 - r22);
        byte[] r62 = new byte[r6];
        System.arraycopy(this.f10844e, r03, r62, 0, r22);
        Iterator r04 = r32.iterator();
    L7:
        if (r04.hasNext() == false) goto L9;
        byte[] r33 = (byte[]) r04.next();
        System.arraycopy(r33, 0, r62, r22, r33.length);
        r22 = r22 + r33.length;
        goto L7
    L9:
        return r62;
    }

    public final byte[] D(int r8) {
        if (r8 == 0) goto L4;
        if (r8 < 0) goto L38;
        int r02 = this.j;
        int r12 = this.f10846h;
        int r22 = (r02 + r12) + r8;
        if ((r22 - com.google.android.gms.common.api.f.API_PRIORITY_OTHER) > 0) goto L36;
        int r32 = this.f10848k;
        if (r22 > r32) goto L33;
        int r03 = this.f10845f - r12;
        int r13 = r8 - r03;
        InputStream r42 = this.f10843d;
        if (r13 >= 4096) goto L41;
    L20:
        byte[] r14 = new byte[r8];
        System.arraycopy(this.f10844e, this.f10846h, r14, 0, r03);
        this.j += this.f10845f;
        this.f10846h = 0;
        this.f10845f = 0;
    L21:
        if (r03 >= r8) goto L32;
        int r33 = r42.read(r14, r03, r8 - r03);     // Catch: M -> L29
        if (r33 == (-1)) goto L28;
        this.j += r33;
        r03 = r03 + r33;
        goto L21
    L28:
        throw M.h();
    L29:
        e = move-exception;
        e.f10734a = true;
        throw e;
    L32:
        return r14;
    L41:
        if (r13 <= r42.available()) goto L20;
        return null;
    L17:
        e = move-exception;
        e.f10734a = true;
        throw e;
    L33:
        M((r32 - r02) - r12);
        throw M.h();
    L36:
        throw new M("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    L38:
        throw M.f();
    L4:
        return K.f10724b;
    }

    public final ArrayList E(int r7) {
        ArrayList r02 = new ArrayList();
    L3:
        if (r7 <= 0) goto L12;
        int r12 = Math.min(r7, 4096);
        byte[] r22 = new byte[r12];
        int r32 = 0;
    L5:
        if (r32 >= r12) goto L11;
        int r42 = this.f10843d.read(r22, r32, r12 - r32);
        if (r42 == (-1)) goto L10;
        this.j += r42;
        r32 = r32 + r42;
        goto L5
    L10:
        throw M.h();
    L11:
        r7 = r7 - r12;
        r02.add(r22);
        goto L3
    L12:
        return r02;
    }

    public final int F() {
        int r02 = this.f10846h;
        if ((this.f10845f - r02) >= 4) goto L5;
        L(4);
        r02 = this.f10846h;
    L5:
        this.f10846h = r02 + 4;
        byte[] r12 = this.f10844e;
        int r22 = ((r12[r02] & 255) | ((r12[r02 + 1] & 255) << 8)) | ((r12[r02 + 2] & 255) << 16);
        return ((r12[r02 + 3] & 255) << 24) | r22;
    }

    public final long G() {
        int r02 = this.f10846h;
        if ((this.f10845f - r02) >= 8) goto L5;
        L(8);
        r02 = this.f10846h;
    L5:
        this.f10846h = r02 + 8;
        byte[] r12 = this.f10844e;
        return ((r12[r02 + 7] & 255) << 56) | (((((((r12[r02] & 255) | ((r12[r02 + 1] & 255) << 8)) | ((r12[r02 + 2] & 255) << 16)) | ((r12[r02 + 3] & 255) << 24)) | ((r12[r02 + 4] & 255) << 32)) | ((r12[r02 + 5] & 255) << 40)) | ((r12[r02 + 6] & 255) << 48));
    }

    public final int H() {
        int r02 = this.f10846h;
        int r12 = this.f10845f;
        if (r12 == r02) goto L36;
        int r22 = r02 + 1;
        byte[] r32 = this.f10844e;
        byte r42 = r32[r02];
        if (r42 < 0) goto L10;
        this.f10846h = r22;
        return r42;
    L10:
        if ((r12 - r22) < 9) goto L36;
        int r13 = r02 + 2;
        int r23 = (r32[r22] << 7) ^ r42;
        if (r23 >= 0) goto L15;
        int r03 = r23 ^ (-128);
    L40:
        this.f10846h = r13;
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
        return (int) J();
    }

    public final long I() {
        int r02 = this.f10846h;
        int r12 = this.f10845f;
        if (r12 == r02) goto L41;
        int r22 = r02 + 1;
        byte[] r32 = this.f10844e;
        byte r42 = r32[r02];
        if (r42 < 0) goto L10;
        this.f10846h = r22;
        return r42;
    L10:
        if ((r12 - r22) < 9) goto L41;
        int r13 = r02 + 2;
        int r23 = (r32[r22] << 7) ^ r42;
        if (r23 >= 0) goto L15;
        long r24 = r23 ^ (-128);
    L44:
        this.f10846h = r13;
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
        return J();
    }

    public final long J() {
        long r02 = 0;
        int r22 = 0;
    L4:
        if (r22 >= 64) goto L13;
        if (this.f10846h != this.f10845f) goto L8;
        L(1);
    L8:
        int r32 = this.f10846h;
        this.f10846h = r32 + 1;
        r02 = r02 | ((r3 & 127) << r22);
        if ((this.f10844e[r32] & 128) == 0) goto L10;
        r22 = r22 + 7;
        goto L4
    L10:
        return r02;
    L13:
        throw M.e();
    }

    public final void K() {
        int r02 = this.f10845f + this.g;
        this.f10845f = r02;
        int r12 = this.j + r02;
        int r22 = this.f10848k;
        if (r12 <= r22) goto L5;
        int r13 = r12 - r22;
        this.g = r13;
        this.f10845f = r02 - r13;
        return;
    L5:
        this.g = 0;
    }

    public final void L(int r32) {
        if (N(r32) == false) goto L5;
        return;
    L5:
        if (r32 <= ((com.google.android.gms.common.api.f.API_PRIORITY_OTHER - this.j) - this.f10846h)) goto L9;
        throw new M("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    L9:
        throw M.h();
    }

    public final void M(int r10) {
        int r02 = this.f10845f;
        int r12 = this.f10846h;
        if (r10 > (r02 - r12)) goto L6;
        if (r10 < 0) goto L6;
        this.f10846h = r12 + r10;
        return;
    L6:
        InputStream r22 = this.f10843d;
        if (r10 < 0) goto L42;
        int r32 = this.j;
        int r42 = r32 + r12;
        int r52 = r42 + r10;
        int r6 = this.f10848k;
        if (r52 > r6) goto L39;
        this.j = r42;
        int r03 = r02 - r12;
        this.f10845f = 0;
        this.f10846h = 0;
    L12:
        if (r03 >= r10) goto L31;
        long r33 = r10 - r03;
        long r53 = r22.skip(r33);     // Catch: Throwable -> L24 M -> L26
    L16:
        if (r53 < 0) goto L23;
        if (r53 > r33) goto L23;
        if (r53 == 0) goto L31;
        r03 = r03 + ((int) r53);
    L23:
        throw new IllegalStateException(r22.getClass() + "#skip returned invalid result: " + r53 + "\nThe InputStream implementation is buggy.");     // Catch: Throwable -> L24
    L24:
        th = move-exception;
        this.j += r03;
        K();
        throw th;
    L26:
        e = move-exception;
        e.f10734a = true;     // Catch: Throwable -> L24
        throw e;     // Catch: Throwable -> L24
    L31:
        this.j += r03;
        K();
        if (r03 >= r10) goto L51;
        int r04 = this.f10845f;
        int r23 = r04 - this.f10846h;
        this.f10846h = r04;
        L(1);
    L34:
        int r05 = r10 - r23;
        int r34 = this.f10845f;
        if (r05 <= r34) goto L37;
        r23 = r23 + r34;
        this.f10846h = r34;
        L(1);
        goto L34
    L37:
        this.f10846h = r05;
        return;
    L51:
        return;
    L39:
        M((r6 - r32) - r12);
        throw M.h();
    L42:
        throw M.f();
    }

    public final boolean N(int r7) {
        int r02 = this.f10846h;
        int r12 = r02 + r7;
        int r22 = this.f10845f;
        if (r12 <= r22) goto L35;
        int r13 = this.j;
        if (r7 <= ((com.google.android.gms.common.api.f.API_PRIORITY_OTHER - r13) - r02)) goto L8;
        return false;
    L8:
        if (((r13 + r02) + r7) <= this.f10848k) goto L10;
        return false;
    L10:
        byte[] r14 = this.f10844e;
        if (r02 <= 0) goto L15;
        if (r22 <= r02) goto L14;
        System.arraycopy(r14, r02, r14, 0, r22 - r02);
    L14:
        this.j += r02;
        this.f10845f -= r02;
        this.f10846h = 0;
    L15:
        int r03 = this.f10845f;
        int r23 = Math.min(r14.length - r03, (com.google.android.gms.common.api.f.API_PRIORITY_OTHER - this.j) - r03);
        InputStream r32 = this.f10843d;
        int r04 = r32.read(r14, r03, r23);     // Catch: M -> L31
        if (r04 == 0) goto L30;
        if (r04 < (-1)) goto L30;
        if (r04 > r14.length) goto L30;
        if (r04 <= 0) goto L28;
        this.f10845f += r04;
        K();
        if (this.f10845f < r7) goto L27;
        return true;
    L27:
        return N(r7);
    L28:
        return false;
    L30:
        throw new IllegalStateException(r32.getClass() + "#read(byte[]) returned invalid result: " + r04 + "\nThe InputStream implementation is buggy.");
    L31:
        e = move-exception;
        e.f10734a = true;
        throw e;
    L35:
        throw new IllegalStateException(AbstractC0028w.o("refillBuffer() called when ", r7, " bytes were already available in buffer"));
    }

    @Override // com.google.protobuf.AbstractC0919o
    public final void a(int r22) {
        if (this.f10847i != r22) goto L6;
        return;
    L6:
        throw M.a();
    }

    @Override // com.google.protobuf.AbstractC0919o
    public final int d() {
        return this.j + this.f10846h;
    }

    @Override // com.google.protobuf.AbstractC0919o
    public final boolean e() {
        if (this.f10846h == this.f10845f) goto L5;
    L7:
        return false;
    L5:
        if (N(1) == true) goto L7;
        return true;
    }

    @Override // com.google.protobuf.AbstractC0919o
    public final void g(int r12) {
        this.f10848k = r12;
        K();
    }

    @Override // com.google.protobuf.AbstractC0919o
    public final int h(int r32) {
        if (r32 < 0) goto L10;
        int r02 = (this.j + this.f10846h) + r32;
        int r33 = this.f10848k;
        if (r02 > r33) goto L8;
        this.f10848k = r02;
        K();
        return r33;
    L8:
        throw M.h();
    L10:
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
        int r12 = this.f10845f;
        int r22 = this.f10846h;
        int r13 = r12 - r22;
        byte[] r32 = this.f10844e;
        if (r02 > r13) goto L7;
        if (r02 <= 0) goto L7;
        C0909j r14 = AbstractC0911k.k(r32, r22, r02);
        this.f10846h += r02;
        return r14;
    L7:
        if (r02 == 0) goto L9;
        if (r02 < 0) goto L21;
        byte[] r15 = D(r02);
        if (r15 != null) goto L23;
        int r16 = this.f10846h;
        int r42 = this.f10845f;
        int r52 = r42 - r16;
        this.j += r42;
        this.f10846h = 0;
        this.f10845f = 0;
        ArrayList r43 = E(r02 - r52);
        byte[] r03 = new byte[r02];
        System.arraycopy(r32, r16, r03, 0, r52);
        Iterator r17 = r43.iterator();
    L16:
        if (r17.hasNext() == false) goto L18;
        byte[] r33 = (byte[]) r17.next();
        System.arraycopy(r33, 0, r03, r52, r33.length);
        r52 = r52 + r33.length;
        goto L16
    L18:
        C0909j r18 = AbstractC0911k.f10824b;
        return new C0909j(r03);
    L23:
        return AbstractC0911k.k(r15, 0, r15.length);
    L21:
        throw M.f();
    L9:
        return AbstractC0911k.f10824b;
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
        byte[] r12 = this.f10844e;
        if (r02 <= 0) goto L8;
        int r22 = this.f10845f;
        int r32 = this.f10846h;
        if (r02 > (r22 - r32)) goto L8;
        String r23 = new String(r12, r32, r02, K.f10723a);
        this.f10846h += r02;
        return r23;
    L8:
        if (r02 != 0) goto L11;
        return "";
    L11:
        if (r02 < 0) goto L19;
        if (r02 > this.f10845f) goto L17;
        L(r02);
        String r24 = new String(r12, this.f10846h, r02, K.f10723a);
        this.f10846h += r02;
        return r24;
    L17:
        return new String(C(r02), K.f10723a);
    L19:
        throw M.f();
    }

    @Override // com.google.protobuf.AbstractC0919o
    public final String w() {
        int r02 = H();
        int r12 = this.f10846h;
        int r22 = this.f10845f;
        int r32 = r22 - r12;
        byte[] r42 = this.f10844e;
        if (r02 > r32) goto L6;
        if (r02 <= 0) goto L6;
        this.f10846h = r12 + r02;
    L15:
        return O0.f10757a.H(r42, r12, r02);
    L6:
        if (r02 != 0) goto L9;
        return "";
    L9:
        if (r02 < 0) goto L17;
        r12 = 0;
        if (r02 > r22) goto L13;
        L(r02);
        this.f10846h = r02;
        goto L15
    L13:
        r42 = C(r02);
        goto L15
    L17:
        throw M.f();
    }

    @Override // com.google.protobuf.AbstractC0919o
    public final int x() {
        if (e() == false) goto L6;
        this.f10847i = 0;
        return 0;
    L6:
        int r02 = H();
        this.f10847i = r02;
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
