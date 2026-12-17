package androidx.datastore.preferences.protobuf;

import java.util.Arrays;

/* renamed from: androidx.datastore.preferences.protobuf.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0667h extends AbstractC0669j {

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f9243c;

    /* renamed from: d, reason: collision with root package name */
    public int f9244d;

    /* renamed from: e, reason: collision with root package name */
    public int f9245e;

    /* renamed from: f, reason: collision with root package name */
    public int f9246f;
    public final int g;

    /* renamed from: h, reason: collision with root package name */
    public int f9247h;

    /* renamed from: i, reason: collision with root package name */
    public int f9248i;

    public C0667h(byte[] r12, int r22, int r32, boolean r42) {
        this.f9248i = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
        this.f9243c = r12;
        this.f9244d = r32 + r22;
        this.f9246f = r22;
        this.g = r22;
    }

    public final long A() {
        int r02 = this.f9246f;
        if ((this.f9244d - r02) < 8) goto L7;
        this.f9246f = r02 + 8;
        byte[] r12 = this.f9243c;
        return ((r12[r02 + 7] & 255) << 56) | (((((((r12[r02] & 255) | ((r12[r02 + 1] & 255) << 8)) | ((r12[r02 + 2] & 255) << 16)) | ((r12[r02 + 3] & 255) << 24)) | ((r12[r02 + 4] & 255) << 32)) | ((r12[r02 + 5] & 255) << 40)) | ((r12[r02 + 6] & 255) << 48));
    L7:
        throw C0684z.e();
    }

    public final int B() {
        int r02 = this.f9246f;
        int r12 = this.f9244d;
        if (r12 == r02) goto L36;
        int r22 = r02 + 1;
        byte[] r32 = this.f9243c;
        byte r42 = r32[r02];
        if (r42 < 0) goto L10;
        this.f9246f = r22;
        return r42;
    L10:
        if ((r12 - r22) < 9) goto L36;
        int r13 = r02 + 2;
        int r23 = (r32[r22] << 7) ^ r42;
        if (r23 >= 0) goto L15;
        int r03 = r23 ^ (-128);
    L40:
        this.f9246f = r13;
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
        return (int) D();
    }

    public final long C() {
        int r02 = this.f9246f;
        int r12 = this.f9244d;
        if (r12 == r02) goto L41;
        int r22 = r02 + 1;
        byte[] r32 = this.f9243c;
        byte r42 = r32[r02];
        if (r42 < 0) goto L10;
        this.f9246f = r22;
        return r42;
    L10:
        if ((r12 - r22) < 9) goto L41;
        int r13 = r02 + 2;
        int r23 = (r32[r22] << 7) ^ r42;
        if (r23 >= 0) goto L15;
        long r24 = r23 ^ (-128);
    L44:
        this.f9246f = r13;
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
        return D();
    }

    public final long D() {
        long r02 = 0;
        int r22 = 0;
    L4:
        if (r22 >= 64) goto L14;
        int r32 = this.f9246f;
        if (r32 == this.f9244d) goto L12;
        this.f9246f = r32 + 1;
        r02 = r02 | ((r3 & 127) << r22);
        if ((this.f9243c[r32] & 128) == 0) goto L9;
        r22 = r22 + 7;
        goto L4
    L9:
        return r02;
    L12:
        throw C0684z.e();
    L14:
        throw C0684z.c();
    }

    public final void E() {
        int r02 = this.f9244d + this.f9245e;
        this.f9244d = r02;
        int r12 = r02 - this.g;
        int r22 = this.f9248i;
        if (r12 <= r22) goto L5;
        int r13 = r12 - r22;
        this.f9245e = r13;
        this.f9244d = r02 - r13;
        return;
    L5:
        this.f9245e = 0;
    }

    public final void F(int r32) {
        if (r32 < 0) goto L7;
        int r02 = this.f9244d;
        int r12 = this.f9246f;
        if (r32 > (r02 - r12)) goto L7;
        this.f9246f = r12 + r32;
        return;
    L7:
        if (r32 >= 0) goto L11;
        throw C0684z.d();
    L11:
        throw C0684z.e();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0669j
    public final void a(int r22) {
        if (this.f9247h != r22) goto L6;
        return;
    L6:
        throw new C0684z("Protocol message end-group tag did not match expected tag.");
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0669j
    public final int b() {
        return this.f9246f - this.g;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0669j
    public final boolean c() {
        if (this.f9246f != this.f9244d) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0669j
    public final void d(int r12) {
        this.f9248i = r12;
        E();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0669j
    public final int e(int r22) {
        if (r22 < 0) goto L14;
        int r02 = b() + r22;
        if (r02 < 0) goto L12;
        int r23 = this.f9248i;
        if (r02 > r23) goto L10;
        this.f9248i = r02;
        E();
        return r23;
    L10:
        throw C0684z.e();
    L12:
        throw new C0684z("Failed to parse the message.");
    L14:
        throw C0684z.d();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0669j
    public final boolean f() {
        if (C() == 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0669j
    public final C0666g g() {
        int r02 = B();
        byte[] r12 = this.f9243c;
        if (r02 <= 0) goto L8;
        int r22 = this.f9244d;
        int r32 = this.f9246f;
        if (r02 > (r22 - r32)) goto L8;
        C0666g r13 = C0666g.d(r12, r32, r02);
        this.f9246f += r02;
        return r13;
    L8:
        if (r02 == 0) goto L10;
        if (r02 <= 0) goto L15;
        int r23 = this.f9244d;
        int r33 = this.f9246f;
        if (r02 > (r23 - r33)) goto L15;
        int r03 = r02 + r33;
        this.f9246f = r03;
        byte[] r04 = Arrays.copyOfRange(r12, r33, r03);
    L18:
        C0666g r14 = C0666g.f9239c;
        return new C0666g(r04);
    L15:
        if (r02 > 0) goto L23;
        if (r02 != 0) goto L21;
        r04 = AbstractC0682x.f9306b;
        goto L18
    L21:
        throw C0684z.d();
    L23:
        throw C0684z.e();
    L10:
        return C0666g.f9239c;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0669j
    public final double h() {
        return Double.longBitsToDouble(A());
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0669j
    public final int i() {
        return B();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0669j
    public final int j() {
        return z();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0669j
    public final long k() {
        return A();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0669j
    public final float l() {
        return Float.intBitsToFloat(z());
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0669j
    public final int m() {
        return B();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0669j
    public final long n() {
        return C();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0669j
    public final int o() {
        return z();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0669j
    public final long p() {
        return A();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0669j
    public final int q() {
        int r02 = B();
        int r12 = r02 >>> 1;
        return (-(r02 & 1)) ^ r12;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0669j
    public final long r() {
        long r02 = C();
        long r22 = r02 >>> 1;
        return (-(r02 & 1)) ^ r22;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0669j
    public final String s() {
        int r02 = B();
        if (r02 <= 0) goto L8;
        int r12 = this.f9244d;
        int r22 = this.f9246f;
        if (r02 > (r12 - r22)) goto L8;
        String r13 = new String(this.f9243c, r22, r02, AbstractC0682x.f9305a);
        this.f9246f += r02;
        return r13;
    L8:
        if (r02 != 0) goto L11;
        return "";
    L11:
        if (r02 >= 0) goto L15;
        throw C0684z.d();
    L15:
        throw C0684z.e();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0669j
    public final String t() {
        int r02 = B();
        if (r02 <= 0) goto L8;
        int r12 = this.f9244d;
        int r22 = this.f9246f;
        if (r02 > (r12 - r22)) goto L8;
        String r13 = n0.f9273a.u(this.f9243c, r22, r02);
        this.f9246f += r02;
        return r13;
    L8:
        if (r02 != 0) goto L11;
        return "";
    L11:
        if (r02 > 0) goto L15;
        throw C0684z.d();
    L15:
        throw C0684z.e();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0669j
    public final int u() {
        if (c() == false) goto L6;
        this.f9247h = 0;
        return 0;
    L6:
        int r02 = B();
        this.f9247h = r02;
        if ((r02 >>> 3) == 0) goto L10;
        return r02;
    L10:
        throw new C0684z("Protocol message contained an invalid tag (zero).");
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0669j
    public final int v() {
        return B();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0669j
    public final long w() {
        return C();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0669j
    public final boolean x(int r6) {
        int r02 = r6 & 7;
        int r22 = 0;
        if (r02 == 0) goto L23;
        if (r02 != 1) goto L6;
        F(8);
        return true;
    L6:
        if (r02 != 2) goto L8;
        F(B());
        return true;
    L8:
        if (r02 == 3) goto L17;
        if (r02 != 4) goto L11;
        return false;
    L11:
        if (r02 != 5) goto L15;
        F(4);
        return true;
    L15:
        throw C0684z.b();
    L17:
        y();
        a(((r6 >>> 3) << 3) | 4);
        return true;
    L23:
        int r62 = this.f9244d - this.f9246f;
        byte[] r03 = this.f9243c;
        if (r62 < 10) goto L32;
    L25:
        if (r22 >= 10) goto L31;
        int r63 = this.f9246f;
        this.f9246f = r63 + 1;
        if (r03[r63] >= 0) goto L37;
        r22 = r22 + 1;
    L37:
        return true;
    L31:
        throw C0684z.c();
    L32:
        if (r22 >= 10) goto L42;
        int r64 = this.f9246f;
        if (r64 == this.f9244d) goto L40;
        this.f9246f = r64 + 1;
        if (r03[r64] >= 0) goto L37;
        r22 = r22 + 1;
        goto L32
    L40:
        throw C0684z.e();
    L42:
        throw C0684z.c();
    }

    public final int z() {
        int r02 = this.f9246f;
        if ((this.f9244d - r02) < 4) goto L7;
        this.f9246f = r02 + 4;
        byte[] r12 = this.f9243c;
        int r22 = ((r12[r02] & 255) | ((r12[r02 + 1] & 255) << 8)) | ((r12[r02 + 2] & 255) << 16);
        return ((r12[r02 + 3] & 255) << 24) | r22;
    L7:
        throw C0684z.e();
    }
}
