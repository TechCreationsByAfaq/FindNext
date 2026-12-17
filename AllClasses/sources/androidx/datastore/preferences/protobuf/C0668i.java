package androidx.datastore.preferences.protobuf;

import A.AbstractC0028w;
import java.io.FileInputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: androidx.datastore.preferences.protobuf.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0668i extends AbstractC0669j {

    /* renamed from: c, reason: collision with root package name */
    public final FileInputStream f9250c;

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f9251d;

    /* renamed from: e, reason: collision with root package name */
    public int f9252e;

    /* renamed from: f, reason: collision with root package name */
    public int f9253f;
    public int g;

    /* renamed from: h, reason: collision with root package name */
    public int f9254h;

    /* renamed from: i, reason: collision with root package name */
    public int f9255i;
    public int j;

    public C0668i(FileInputStream r22) {
        this.j = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
        Charset r02 = AbstractC0682x.f9305a;
        this.f9250c = r22;
        this.f9251d = new byte[4096];
        this.f9252e = 0;
        this.g = 0;
        this.f9255i = 0;
    }

    public final byte[] A(int r8) {
        if (r8 == 0) goto L4;
        if (r8 < 0) goto L38;
        int r02 = this.f9255i;
        int r12 = this.g;
        int r22 = (r02 + r12) + r8;
        if ((r22 - com.google.android.gms.common.api.f.API_PRIORITY_OTHER) > 0) goto L36;
        int r32 = this.j;
        if (r22 > r32) goto L33;
        int r03 = this.f9252e - r12;
        int r13 = r8 - r03;
        FileInputStream r23 = this.f9250c;
        if (r13 >= 4096) goto L41;
    L20:
        byte[] r14 = new byte[r8];
        System.arraycopy(this.f9251d, this.g, r14, 0, r03);
        this.f9255i += this.f9252e;
        this.g = 0;
        this.f9252e = 0;
    L21:
        if (r03 >= r8) goto L32;
        int r42 = r23.read(r14, r03, r8 - r03);     // Catch: C0684z -> L29
        if (r42 == (-1)) goto L28;
        this.f9255i += r42;
        r03 = r03 + r42;
        goto L21
    L28:
        throw C0684z.e();
    L29:
        e = move-exception;
        e.f9307a = true;
        throw e;
    L32:
        return r14;
    L41:
        if (r13 <= r23.available()) goto L20;
        return null;
    L17:
        e = move-exception;
        e.f9307a = true;
        throw e;
    L33:
        J((r32 - r02) - r12);
        throw C0684z.e();
    L36:
        throw new C0684z("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    L38:
        throw C0684z.d();
    L4:
        return AbstractC0682x.f9306b;
    }

    public final ArrayList B(int r7) {
        ArrayList r02 = new ArrayList();
    L3:
        if (r7 <= 0) goto L12;
        int r12 = Math.min(r7, 4096);
        byte[] r22 = new byte[r12];
        int r32 = 0;
    L5:
        if (r32 >= r12) goto L11;
        int r42 = this.f9250c.read(r22, r32, r12 - r32);
        if (r42 == (-1)) goto L10;
        this.f9255i += r42;
        r32 = r32 + r42;
        goto L5
    L10:
        throw C0684z.e();
    L11:
        r7 = r7 - r12;
        r02.add(r22);
        goto L3
    L12:
        return r02;
    }

    public final int C() {
        int r02 = this.g;
        if ((this.f9252e - r02) >= 4) goto L5;
        I(4);
        r02 = this.g;
    L5:
        this.g = r02 + 4;
        byte[] r12 = this.f9251d;
        int r22 = ((r12[r02] & 255) | ((r12[r02 + 1] & 255) << 8)) | ((r12[r02 + 2] & 255) << 16);
        return ((r12[r02 + 3] & 255) << 24) | r22;
    }

    public final long D() {
        int r02 = this.g;
        if ((this.f9252e - r02) >= 8) goto L5;
        I(8);
        r02 = this.g;
    L5:
        this.g = r02 + 8;
        byte[] r12 = this.f9251d;
        return ((r12[r02 + 7] & 255) << 56) | (((((((r12[r02] & 255) | ((r12[r02 + 1] & 255) << 8)) | ((r12[r02 + 2] & 255) << 16)) | ((r12[r02 + 3] & 255) << 24)) | ((r12[r02 + 4] & 255) << 32)) | ((r12[r02 + 5] & 255) << 40)) | ((r12[r02 + 6] & 255) << 48));
    }

    public final int E() {
        int r02 = this.g;
        int r12 = this.f9252e;
        if (r12 == r02) goto L36;
        int r22 = r02 + 1;
        byte[] r32 = this.f9251d;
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
        int r12 = this.f9252e;
        if (r12 == r02) goto L41;
        int r22 = r02 + 1;
        byte[] r32 = this.f9251d;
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
        if (r22 >= 64) goto L13;
        if (this.g != this.f9252e) goto L8;
        I(1);
    L8:
        int r32 = this.g;
        this.g = r32 + 1;
        r02 = r02 | ((r3 & 127) << r22);
        if ((this.f9251d[r32] & 128) == 0) goto L10;
        r22 = r22 + 7;
        goto L4
    L10:
        return r02;
    L13:
        throw C0684z.c();
    }

    public final void H() {
        int r02 = this.f9252e + this.f9253f;
        this.f9252e = r02;
        int r12 = this.f9255i + r02;
        int r22 = this.j;
        if (r12 <= r22) goto L5;
        int r13 = r12 - r22;
        this.f9253f = r13;
        this.f9252e = r02 - r13;
        return;
    L5:
        this.f9253f = 0;
    }

    public final void I(int r32) {
        if (K(r32) == false) goto L5;
        return;
    L5:
        if (r32 <= ((com.google.android.gms.common.api.f.API_PRIORITY_OTHER - this.f9255i) - this.g)) goto L9;
        throw new C0684z("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    L9:
        throw C0684z.e();
    }

    public final void J(int r10) {
        int r02 = this.f9252e;
        int r12 = this.g;
        int r03 = r02 - r12;
        if (r10 > r03) goto L6;
        if (r10 < 0) goto L6;
        this.g = r12 + r10;
        return;
    L6:
        FileInputStream r22 = this.f9250c;
        if (r10 < 0) goto L42;
        int r32 = this.f9255i;
        int r42 = r32 + r12;
        int r52 = r42 + r10;
        int r6 = this.j;
        if (r52 > r6) goto L39;
        this.f9255i = r42;
        this.f9252e = 0;
        this.g = 0;
    L12:
        if (r03 >= r10) goto L31;
        long r33 = r10 - r03;
        long r53 = r22.skip(r33);     // Catch: Throwable -> L24 C0684z -> L26
    L16:
        if (r53 < 0) goto L23;
        if (r53 > r33) goto L23;
        if (r53 == 0) goto L31;
        r03 = r03 + ((int) r53);
    L23:
        throw new IllegalStateException(r22.getClass() + "#skip returned invalid result: " + r53 + "\nThe InputStream implementation is buggy.");     // Catch: Throwable -> L24
    L24:
        th = move-exception;
        this.f9255i += r03;
        H();
        throw th;
    L26:
        e = move-exception;
        e.f9307a = true;     // Catch: Throwable -> L24
        throw e;     // Catch: Throwable -> L24
    L31:
        this.f9255i += r03;
        H();
        if (r03 >= r10) goto L51;
        int r04 = this.f9252e;
        int r23 = r04 - this.g;
        this.g = r04;
        I(1);
    L34:
        int r05 = r10 - r23;
        int r34 = this.f9252e;
        if (r05 <= r34) goto L37;
        r23 = r23 + r34;
        this.g = r34;
        I(1);
        goto L34
    L37:
        this.g = r05;
        return;
    L51:
        return;
    L39:
        J((r6 - r32) - r12);
        throw C0684z.e();
    L42:
        throw C0684z.d();
    }

    public final boolean K(int r7) {
        int r02 = this.g;
        int r12 = r02 + r7;
        int r22 = this.f9252e;
        if (r12 <= r22) goto L35;
        int r13 = this.f9255i;
        if (r7 <= ((com.google.android.gms.common.api.f.API_PRIORITY_OTHER - r13) - r02)) goto L8;
        return false;
    L8:
        if (((r13 + r02) + r7) <= this.j) goto L10;
        return false;
    L10:
        byte[] r14 = this.f9251d;
        if (r02 <= 0) goto L15;
        if (r22 <= r02) goto L14;
        System.arraycopy(r14, r02, r14, 0, r22 - r02);
    L14:
        this.f9255i += r02;
        this.f9252e -= r02;
        this.g = 0;
    L15:
        int r03 = this.f9252e;
        int r23 = Math.min(r14.length - r03, (com.google.android.gms.common.api.f.API_PRIORITY_OTHER - this.f9255i) - r03);
        FileInputStream r32 = this.f9250c;
        int r04 = r32.read(r14, r03, r23);     // Catch: C0684z -> L31
        if (r04 == 0) goto L30;
        if (r04 < (-1)) goto L30;
        if (r04 > r14.length) goto L30;
        if (r04 <= 0) goto L28;
        this.f9252e += r04;
        H();
        if (this.f9252e < r7) goto L27;
        return true;
    L27:
        return K(r7);
    L28:
        return false;
    L30:
        throw new IllegalStateException(r32.getClass() + "#read(byte[]) returned invalid result: " + r04 + "\nThe InputStream implementation is buggy.");
    L31:
        e = move-exception;
        e.f9307a = true;
        throw e;
    L35:
        throw new IllegalStateException(AbstractC0028w.o("refillBuffer() called when ", r7, " bytes were already available in buffer"));
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0669j
    public final void a(int r22) {
        if (this.f9254h != r22) goto L6;
        return;
    L6:
        throw new C0684z("Protocol message end-group tag did not match expected tag.");
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0669j
    public final int b() {
        return this.f9255i + this.g;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0669j
    public final boolean c() {
        if (this.g == this.f9252e) goto L5;
    L7:
        return false;
    L5:
        if (K(1) == true) goto L7;
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0669j
    public final void d(int r12) {
        this.j = r12;
        H();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0669j
    public final int e(int r32) {
        if (r32 < 0) goto L14;
        int r02 = (this.f9255i + this.g) + r32;
        if (r02 < 0) goto L12;
        int r33 = this.j;
        if (r02 > r33) goto L10;
        this.j = r02;
        H();
        return r33;
    L10:
        throw C0684z.e();
    L12:
        throw new C0684z("Failed to parse the message.");
    L14:
        throw C0684z.d();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0669j
    public final boolean f() {
        if (F() == 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0669j
    public final C0666g g() {
        int r02 = E();
        int r12 = this.f9252e;
        int r22 = this.g;
        int r13 = r12 - r22;
        byte[] r32 = this.f9251d;
        if (r02 > r13) goto L7;
        if (r02 <= 0) goto L7;
        C0666g r14 = C0666g.d(r32, r22, r02);
        this.g += r02;
        return r14;
    L7:
        if (r02 == 0) goto L9;
        if (r02 < 0) goto L21;
        byte[] r15 = A(r02);
        if (r15 != null) goto L23;
        int r16 = this.g;
        int r42 = this.f9252e;
        int r52 = r42 - r16;
        this.f9255i += r42;
        this.g = 0;
        this.f9252e = 0;
        ArrayList r43 = B(r02 - r52);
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
        C0666g r18 = C0666g.f9239c;
        return new C0666g(r03);
    L23:
        return C0666g.d(r15, 0, r15.length);
    L21:
        throw C0684z.d();
    L9:
        return C0666g.f9239c;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0669j
    public final double h() {
        return Double.longBitsToDouble(D());
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0669j
    public final int i() {
        return E();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0669j
    public final int j() {
        return C();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0669j
    public final long k() {
        return D();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0669j
    public final float l() {
        return Float.intBitsToFloat(C());
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0669j
    public final int m() {
        return E();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0669j
    public final long n() {
        return F();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0669j
    public final int o() {
        return C();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0669j
    public final long p() {
        return D();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0669j
    public final int q() {
        int r02 = E();
        int r12 = r02 >>> 1;
        return (-(r02 & 1)) ^ r12;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0669j
    public final long r() {
        long r02 = F();
        long r22 = r02 >>> 1;
        return (-(r02 & 1)) ^ r22;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0669j
    public final String s() {
        int r02 = E();
        byte[] r12 = this.f9251d;
        if (r02 <= 0) goto L8;
        int r22 = this.f9252e;
        int r32 = this.g;
        if (r02 > (r22 - r32)) goto L8;
        String r23 = new String(r12, r32, r02, AbstractC0682x.f9305a);
        this.g += r02;
        return r23;
    L8:
        if (r02 != 0) goto L11;
        return "";
    L11:
        if (r02 < 0) goto L19;
        if (r02 > this.f9252e) goto L17;
        I(r02);
        String r24 = new String(r12, this.g, r02, AbstractC0682x.f9305a);
        this.g += r02;
        return r24;
    L17:
        return new String(z(r02), AbstractC0682x.f9305a);
    L19:
        throw C0684z.d();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0669j
    public final String t() {
        int r02 = E();
        int r12 = this.g;
        int r22 = this.f9252e;
        int r32 = r22 - r12;
        byte[] r42 = this.f9251d;
        if (r02 > r32) goto L6;
        if (r02 <= 0) goto L6;
        this.g = r12 + r02;
    L15:
        return n0.f9273a.u(r42, r12, r02);
    L6:
        if (r02 != 0) goto L9;
        return "";
    L9:
        if (r02 < 0) goto L17;
        r12 = 0;
        if (r02 > r22) goto L13;
        I(r02);
        this.g = r02;
        goto L15
    L13:
        r42 = z(r02);
        goto L15
    L17:
        throw C0684z.d();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0669j
    public final int u() {
        if (c() == false) goto L6;
        this.f9254h = 0;
        return 0;
    L6:
        int r02 = E();
        this.f9254h = r02;
        if ((r02 >>> 3) == 0) goto L10;
        return r02;
    L10:
        throw new C0684z("Protocol message contained an invalid tag (zero).");
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0669j
    public final int v() {
        return E();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0669j
    public final long w() {
        return F();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0669j
    public final boolean x(int r6) {
        int r02 = r6 & 7;
        int r22 = 0;
        if (r02 == 0) goto L23;
        if (r02 != 1) goto L6;
        J(8);
        return true;
    L6:
        if (r02 != 2) goto L8;
        J(E());
        return true;
    L8:
        if (r02 == 3) goto L17;
        if (r02 != 4) goto L11;
        return false;
    L11:
        if (r02 != 5) goto L15;
        J(4);
        return true;
    L15:
        throw C0684z.b();
    L17:
        y();
        a(((r6 >>> 3) << 3) | 4);
        return true;
    L23:
        int r62 = this.f9252e - this.g;
        byte[] r03 = this.f9251d;
        if (r62 < 10) goto L32;
    L25:
        if (r22 >= 10) goto L31;
        int r63 = this.g;
        this.g = r63 + 1;
        if (r03[r63] >= 0) goto L38;
        r22 = r22 + 1;
    L38:
        return true;
    L31:
        throw C0684z.c();
    L32:
        if (r22 >= 10) goto L41;
        if (this.g != this.f9252e) goto L36;
        I(1);
    L36:
        int r64 = this.g;
        this.g = r64 + 1;
        if (r03[r64] >= 0) goto L38;
        r22 = r22 + 1;
        goto L32
    L41:
        throw C0684z.c();
    }

    public final byte[] z(int r6) {
        byte[] r02 = A(r6);
        if (r02 == null) goto L5;
        return r02;
    L5:
        int r03 = this.g;
        int r12 = this.f9252e;
        int r22 = r12 - r03;
        this.f9255i += r12;
        this.g = 0;
        this.f9252e = 0;
        ArrayList r32 = B(r6 - r22);
        byte[] r62 = new byte[r6];
        System.arraycopy(this.f9251d, r03, r62, 0, r22);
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
}
