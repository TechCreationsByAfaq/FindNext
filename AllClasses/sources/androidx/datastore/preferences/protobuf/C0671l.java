package androidx.datastore.preferences.protobuf;

import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: androidx.datastore.preferences.protobuf.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0671l extends v0.c {
    public static final Logger j = null;

    /* renamed from: k, reason: collision with root package name */
    public static final boolean f9265k = false;

    /* renamed from: e, reason: collision with root package name */
    public F f9266e;

    /* renamed from: f, reason: collision with root package name */
    public final byte[] f9267f;
    public final int g;

    /* renamed from: h, reason: collision with root package name */
    public int f9268h;

    /* renamed from: i, reason: collision with root package name */
    public final D1.m0 f9269i;

    static {
        j = Logger.getLogger(C0671l.class.getName());
        f9265k = k0.f9263e;
    }

    public C0671l(D1.m0 r22, int r32) {
        if (r32 < 0) goto L7;
        int r33 = Math.max(r32, 20);
        this.f9267f = new byte[r33];
        this.g = r33;
        this.f9269i = r22;
        return;
    L7:
        throw new IllegalArgumentException("bufferSize must be >= 0");
    }

    public static int A0(long r02) {
        return (640 - (Long.numberOfLeadingZeros(r02) * 9)) >>> 6;
    }

    public static int g0(int r02) {
        return w0(r02) + 1;
    }

    public static int h0(int r12, C0666g r22) {
        int r13 = w0(r12);
        int r23 = r22.size();
        return (y0(r23) + r23) + r13;
    }

    public static int i0(int r02) {
        return w0(r02) + 8;
    }

    public static int j0(int r22, int r32) {
        return A0(r32) + w0(r22);
    }

    public static int k0(int r02) {
        return w0(r02) + 4;
    }

    public static int l0(int r02) {
        return w0(r02) + 8;
    }

    public static int m0(int r02) {
        return w0(r02) + 4;
    }

    public static int n0(int r02, AbstractC0660a r12, X r22) {
        int r03 = w0(r02) * 2;
        return r12.a(r22) + r03;
    }

    public static int o0(int r22, int r32) {
        return A0(r32) + w0(r22);
    }

    public static int p0(int r02, long r12) {
        int r03 = w0(r02);
        return A0(r12) + r03;
    }

    public static int q0(int r02) {
        return w0(r02) + 4;
    }

    public static int r0(int r02) {
        return w0(r02) + 8;
    }

    public static int s0(int r12, int r22) {
        int r13 = w0(r12);
        int r02 = r22 << 1;
        return y0((r22 >> 31) ^ r02) + r13;
    }

    public static int t0(int r32, long r42) {
        int r33 = w0(r32);
        long r02 = r42 << 1;
        return A0((r42 >> 63) ^ r02) + r33;
    }

    public static int u0(int r02, String r12) {
        int r03 = w0(r02);
        return v0(r12) + r03;
    }

    public static int v0(String r12) {
        int r13 = n0.a(r12);     // Catch: m0 -> L4
    L6:
        return y0(r13) + r13;
    L4:
        r13 = r12.getBytes(AbstractC0682x.f9305a).length;
        goto L6
    }

    public static int w0(int r02) {
        return y0(r02 << 3);
    }

    public static int x0(int r02, int r12) {
        int r03 = w0(r02);
        return y0(r12) + r03;
    }

    public static int y0(int r02) {
        return (352 - (Integer.numberOfLeadingZeros(r02) * 9)) >>> 6;
    }

    public static int z0(int r02, long r12) {
        int r03 = w0(r02);
        return A0(r12) + r03;
    }

    public final void B0() {
        int r02 = this.f9268h;
        this.f9269i.write(this.f9267f, 0, r02);
        this.f9268h = 0;
    }

    public final void C0(int r32) {
        if ((this.g - this.f9268h) >= r32) goto L6;
        B0();
        return;
    }

    public final void D0(byte r32) {
        if (this.f9268h != this.g) goto L5;
        B0();
    L5:
        int r02 = this.f9268h;
        this.f9268h = r02 + 1;
        this.f9267f[r02] = r32;
    }

    public final void E0(byte[] r52, int r6, int r7) {
        int r02 = this.f9268h;
        int r12 = this.g;
        int r22 = r12 - r02;
        byte[] r32 = this.f9267f;
        if (r22 < r7) goto L5;
        System.arraycopy(r52, r6, r32, r02, r7);
        this.f9268h += r7;
        return;
    L5:
        System.arraycopy(r52, r6, r32, r02, r22);
        int r62 = r6 + r22;
        int r72 = r7 - r22;
        this.f9268h = r12;
        B0();
        if (r72 > r12) goto L8;
        System.arraycopy(r52, r62, r32, 0, r72);
        this.f9268h = r72;
        return;
    L8:
        this.f9269i.write(r52, r62, r72);
    }

    public final void F0(int r22, boolean r32) {
        C0(11);
        d0(r22, 0);
        byte r23 = r32 ? 1 : 0;
        int r33 = this.f9268h;
        this.f9268h = r33 + 1;
        this.f9267f[r33] = r23;
    }

    public final void G0(int r22, C0666g r32) {
        Q0(r22, 2);
        H0(r32);
    }

    public final void H0(C0666g r32) {
        S0(r32.size());
        int r02 = r32.i();
        int r12 = r32.size();
        a0(r32.f9242b, r02, r12);
    }

    public final void I0(int r22, int r32) {
        C0(14);
        d0(r22, 5);
        b0(r32);
    }

    public final void J0(int r22) {
        C0(4);
        b0(r22);
    }

    public final void K0(int r22, long r32) {
        C0(18);
        d0(r22, 1);
        c0(r32);
    }

    public final void L0(long r22) {
        C0(8);
        c0(r22);
    }

    public final void M0(int r22, int r32) {
        C0(20);
        d0(r22, 0);
        if (r32 < 0) goto L5;
        e0(r32);
        return;
    L5:
        f0(r32);
    }

    public final void N0(int r32) {
        if (r32 < 0) goto L4;
        S0(r32);
        return;
    L4:
        U0(r32);
    }

    public final void O0(int r22, String r32) {
        Q0(r22, 2);
        P0(r32);
    }

    public final void P0(String r7) {
        int r02 = r7.length() * 3;     // Catch: m0 -> L7
        int r12 = y0(r02);     // Catch: m0 -> L7
        int r22 = r12 + r02;
        int r32 = this.g;
        if (r22 <= r32) goto L10;
        byte[] r13 = new byte[r02];     // Catch: m0 -> L7
        int r03 = n0.f9273a.v(r7, r13, 0, r02);     // Catch: m0 -> L7
        S0(r03);     // Catch: m0 -> L7
        E0(r13, 0, r03);     // Catch: m0 -> L7
        return;
    L10:
        if (r22 <= (r32 - this.f9268h)) goto L12;
        B0();     // Catch: m0 -> L7
    L12:
        int r04 = y0(r7.length());     // Catch: m0 -> L7
        int r23 = this.f9268h;     // Catch: m0 -> L7
        byte[] r42 = this.f9267f;
        if (r04 != r12) goto L21;
        int r14 = r23 + r04;
        this.f9268h = r14;     // Catch: ArrayIndexOutOfBoundsException -> L17 m0 -> L19
        K2.h r52 = n0.f9273a;     // Catch: ArrayIndexOutOfBoundsException -> L17 m0 -> L19
        int r15 = r52.v(r7, r42, r14, r32 - r14);     // Catch: ArrayIndexOutOfBoundsException -> L17 m0 -> L19
        this.f9268h = r23;     // Catch: ArrayIndexOutOfBoundsException -> L17 m0 -> L19
        e0((r15 - r23) - r04);     // Catch: ArrayIndexOutOfBoundsException -> L17 m0 -> L19
        this.f9268h = r15;     // Catch: ArrayIndexOutOfBoundsException -> L17 m0 -> L19
    L36:
        return;
    L21:
        int r05 = n0.a(r7);     // Catch: ArrayIndexOutOfBoundsException -> L17 m0 -> L19
        e0(r05);     // Catch: ArrayIndexOutOfBoundsException -> L17 m0 -> L19
        int r16 = this.f9268h;     // Catch: ArrayIndexOutOfBoundsException -> L17 m0 -> L19
        this.f9268h = n0.f9273a.v(r7, r42, r16, r05);     // Catch: ArrayIndexOutOfBoundsException -> L17 m0 -> L19
    L19:
        e = move-exception;
        this.f9268h = r23;     // Catch: m0 -> L7
        throw e;     // Catch: m0 -> L7
    L17:
        e = move-exception;
        throw new C0670k(e);     // Catch: m0 -> L7
    L7:
        e = move-exception;
        Level r17 = Level.WARNING;
        j.log(r17, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", e);
        byte[] r72 = r7.getBytes(AbstractC0682x.f9305a);
        S0(r72.length);     // Catch: IndexOutOfBoundsException -> L30
        a0(r72, 0, r72.length);     // Catch: IndexOutOfBoundsException -> L30
        return;
    L30:
        e = move-exception;
        throw new C0670k(e);
    }

    public final void Q0(int r12, int r22) {
        S0((r12 << 3) | r22);
    }

    public final void R0(int r22, int r32) {
        C0(20);
        d0(r22, 0);
        e0(r32);
    }

    public final void S0(int r22) {
        C0(5);
        e0(r22);
    }

    public final void T0(int r22, long r32) {
        C0(20);
        d0(r22, 0);
        f0(r32);
    }

    public final void U0(long r22) {
        C0(10);
        f0(r22);
    }

    @Override // v0.c
    public final void a0(byte[] r12, int r22, int r32) {
        E0(r12, r22, r32);
    }

    public final void b0(int r6) {
        int r02 = this.f9268h;
        int r12 = r02 + 1;
        this.f9268h = r12;
        byte[] r32 = this.f9267f;
        r32[r02] = (byte) (r6 & 255);
        int r22 = r02 + 2;
        this.f9268h = r22;
        r32[r12] = (byte) ((r6 >> 8) & 255);
        int r13 = r02 + 3;
        this.f9268h = r13;
        r32[r22] = (byte) ((r6 >> 16) & 255);
        this.f9268h = r02 + 4;
        r32[r13] = (byte) ((r6 >> 24) & 255);
    }

    public final void c0(long r10) {
        int r02 = this.f9268h;
        int r12 = r02 + 1;
        this.f9268h = r12;
        byte[] r52 = this.f9267f;
        r52[r02] = (byte) (r10 & 255);
        int r42 = r02 + 2;
        this.f9268h = r42;
        r52[r12] = (byte) ((r10 >> 8) & 255);
        int r13 = r02 + 3;
        this.f9268h = r13;
        r52[r42] = (byte) ((r10 >> 16) & 255);
        int r43 = r02 + 4;
        this.f9268h = r43;
        r52[r13] = (byte) (255 & (r10 >> 24));
        int r14 = r02 + 5;
        this.f9268h = r14;
        r52[r43] = (byte) (((int) (r10 >> 32)) & 255);
        int r22 = r02 + 6;
        this.f9268h = r22;
        r52[r14] = (byte) (((int) (r10 >> 40)) & 255);
        int r15 = r02 + 7;
        this.f9268h = r15;
        r52[r22] = (byte) (((int) (r10 >> 48)) & 255);
        this.f9268h = r02 + 8;
        r52[r15] = (byte) (((int) (r10 >> 56)) & 255);
    }

    public final void d0(int r12, int r22) {
        e0((r12 << 3) | r22);
    }

    public final void e0(int r52) {
        boolean r02 = f9265k;
        byte[] r12 = this.f9267f;
        if (r02 == false) goto L10;
    L5:
        if ((r52 & (-128)) == 0) goto L6;
        int r03 = this.f9268h;
        this.f9268h = r03 + 1;
        k0.j(r12, r03, (byte) ((r52 | 128) & 255));
        r52 = r52 >>> 7;
        goto L5
    L6:
        int r04 = this.f9268h;
        this.f9268h = r04 + 1;
        k0.j(r12, r04, (byte) r52);
        return;
    L10:
        if ((r52 & (-128)) == 0) goto L11;
        int r05 = this.f9268h;
        this.f9268h = r05 + 1;
        r12[r05] = (byte) ((r52 | 128) & 255);
        r52 = r52 >>> 7;
        goto L10
    L11:
        int r06 = this.f9268h;
        this.f9268h = r06 + 1;
        r12[r06] = (byte) r52;
    }

    public final void f0(long r10) {
        boolean r02 = f9265k;
        byte[] r6 = this.f9267f;
        if (r02 == false) goto L10;
    L5:
        if ((r10 & (-128)) == 0) goto L6;
        int r03 = this.f9268h;
        this.f9268h = r03 + 1;
        k0.j(r6, r03, (byte) ((((int) r10) | 128) & 255));
        r10 = r10 >>> 7;
        goto L5
    L6:
        int r04 = this.f9268h;
        this.f9268h = r04 + 1;
        k0.j(r6, r04, (byte) r10);
        return;
    L10:
        if ((r10 & (-128)) == 0) goto L11;
        int r05 = this.f9268h;
        this.f9268h = r05 + 1;
        r6[r05] = (byte) ((((int) r10) | 128) & 255);
        r10 = r10 >>> 7;
        goto L10
    L11:
        int r06 = this.f9268h;
        this.f9268h = r06 + 1;
        r6[r06] = (byte) r10;
    }
}
