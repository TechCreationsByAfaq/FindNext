package e5;

import c5.AbstractC0819g;
import c5.C0820h;
import c5.InterfaceC0821i;
import java.io.Closeable;
import java.io.IOException;
import java.util.Locale;
import u.AbstractC1756i;

/* renamed from: e5.b1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1028b1 implements Closeable {

    /* renamed from: a, reason: collision with root package name */
    public AbstractC1026b f11589a;

    /* renamed from: b, reason: collision with root package name */
    public int f11590b;

    /* renamed from: c, reason: collision with root package name */
    public final c2 f11591c;

    /* renamed from: d, reason: collision with root package name */
    public final g2 f11592d;

    /* renamed from: e, reason: collision with root package name */
    public InterfaceC0821i f11593e;

    /* renamed from: f, reason: collision with root package name */
    public byte[] f11594f;

    /* renamed from: l, reason: collision with root package name */
    public int f11595l;

    /* renamed from: m, reason: collision with root package name */
    public int f11596m;

    /* renamed from: n, reason: collision with root package name */
    public int f11597n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f11598o;

    /* renamed from: p, reason: collision with root package name */
    public C1097z f11599p;

    /* renamed from: q, reason: collision with root package name */
    public C1097z f11600q;

    /* renamed from: r, reason: collision with root package name */
    public long f11601r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f11602s;

    /* renamed from: t, reason: collision with root package name */
    public int f11603t;

    /* renamed from: u, reason: collision with root package name */
    public int f11604u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f11605v;

    /* renamed from: w, reason: collision with root package name */
    public volatile boolean f11606w;

    public C1028b1(AbstractC1026b r42, int r52, c2 r6, g2 r7) {
        C0820h r02 = C0820h.f9959b;
        this.f11596m = 1;
        this.f11597n = 5;
        this.f11600q = new C1097z();
        this.f11602s = false;
        this.f11603t = -1;
        this.f11605v = false;
        this.f11606w = false;
        this.f11589a = r42;
        this.f11593e = r02;
        this.f11590b = r52;
        this.f11591c = r6;
        v0.c.t(r7, "transportTracer");
        this.f11592d = r7;
    }

    public final void b() {
        if (this.f11602s == false) goto L5;
        return;
    L5:
        boolean r02 = true;
        this.f11602s = true;
    L46:
    L17:
        th = move-exception;
        this.f11602s = false;
        throw th;
    L8:
        if (this.f11606w == true) goto L30;
        if (this.f11601r <= 0) goto L30;
        if (f() == false) goto L30;
        int r22 = AbstractC1756i.e(this.f11596m);     // Catch: Throwable -> L17
        if (r22 != 0) goto L15;
        e();     // Catch: Throwable -> L17
        goto L46
    L15:
        if (r22 != 1) goto L19;
        d();     // Catch: Throwable -> L17
        this.f11601r--;
        goto L46
    L19:
        StringBuilder r23 = new StringBuilder();     // Catch: Throwable -> L17
        r23.append("Invalid state: ");     // Catch: Throwable -> L17
        int r32 = this.f11596m;     // Catch: Throwable -> L17
        if (r32 != 1) goto L22;
        String r33 = "HEADER";
    L26:
        r23.append(r33);     // Catch: Throwable -> L17
        throw new AssertionError(r23.toString());     // Catch: Throwable -> L17
    L22:
        if (r32 == 2) goto L24;
        r33 = "null";
        goto L26
    L24:
        r33 = "BODY";
    L30:
        if (this.f11606w == false) goto L35;
        close();     // Catch: Throwable -> L17
        this.f11602s = false;
        return;
    L35:
        if (this.f11605v == true) goto L37;
    L42:
        this.f11602s = false;
        return;
    L37:
        if (this.f11600q.f11852c == 0) goto L40;
        r02 = false;
    L40:
        if (r02 == false) goto L42;
        close();     // Catch: Throwable -> L17
        goto L42
    }

    public final boolean c() {
        if (this.f11600q != null) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (c() == false) goto L5;
        return;
    L5:
        C1097z r02 = this.f11599p;
        boolean r12 = true;
        if (r02 != null) goto L8;
    L10:
        r12 = false;
    L24:
        C1097z r22 = this.f11600q;     // Catch: Throwable -> L15
        if (r22 == null) goto L17;
        r22.close();     // Catch: Throwable -> L15
    L17:
        C1097z r23 = this.f11599p;     // Catch: Throwable -> L15
        if (r23 == null) goto L20;
        r23.close();     // Catch: Throwable -> L15
    L20:
        this.f11600q = null;
        this.f11599p = null;
        this.f11589a.c(r12);
        return;
    L15:
        th = move-exception;
        this.f11600q = null;
        this.f11599p = null;
        throw th;
    L8:
        if (r02.f11852c <= 0) goto L10;
        goto L10
    }

    public final void d() {
        int r12 = this.f11603t;
        long r22 = this.f11604u;
        c2 r42 = this.f11591c;
        AbstractC0819g[] r52 = r42.f11625a;
        int r6 = r52.length;
        int r7 = 0;
        int r8 = 0;
    L3:
        if (r8 >= r6) goto L5;
        r52[r8].d(r12, r22);
        r8 = r8 + 1;
        goto L3
    L5:
        this.f11604u = 0;
        if (this.f11598o == false) goto L16;
        InterfaceC0821i r13 = this.f11593e;
        if (r13 == C0820h.f9959b) goto L15;
        C1097z r32 = this.f11599p;     // Catch: IOException -> L11
        C1081t1 r53 = AbstractC1084u1.f11822a;     // Catch: IOException -> L11
        C1078s1 r54 = new C1078s1();     // Catch: IOException -> L11
        v0.c.t(r32, "buffer");     // Catch: IOException -> L11
        r54.f11811a = r32;     // Catch: IOException -> L11
        Object r23 = new C1025a1(r13.f(r54), this.f11590b, r42);     // Catch: IOException -> L11
    L20:
        this.f11599p.getClass();
        this.f11599p = null;
        AbstractC1026b r14 = this.f11589a;
        L3.c r33 = new L3.c(16);
        r33.f3528b = r23;
        r14.j.c(r33);
        this.f11596m = 1;
        this.f11597n = 5;
        return;
    L11:
        e = move-exception;
        throw new RuntimeException(e);
    L15:
        throw new c5.l0(c5.j0.f9991m.g("Can't decode compressed gRPC message as compression not configured"));
    L16:
        long r55 = this.f11599p.f11852c;
        AbstractC0819g[] r15 = r42.f11625a;
        int r34 = r15.length;
    L17:
        if (r7 >= r34) goto L19;
        r15[r7].f(r55);
        r7 = r7 + 1;
        goto L17
    L19:
        C1097z r16 = this.f11599p;
        C1081t1 r35 = AbstractC1084u1.f11822a;
        C1078s1 r36 = new C1078s1();
        v0.c.t(r16, "buffer");
        r36.f11811a = r16;
        r23 = r36;
        goto L20
    }

    public final void e() {
        int r02 = this.f11599p.m();
        if ((r02 & 254) != 0) goto L20;
        int r22 = 0;
        if ((r02 & 1) == 0) goto L7;
        boolean r03 = true;
    L8:
        this.f11598o = r03;
        C1097z r04 = this.f11599p;
        r04.b(4);
        int r05 = r04.m() | (((r04.m() << 24) | (r04.m() << 16)) | (r04.m() << 8));
        this.f11597n = r05;
        if (r05 >= 0) goto L11;
    L17:
        c5.j0 r12 = c5.j0.f9989k;
        Locale r23 = Locale.US;
        throw new c5.l0(r12.g("gRPC message exceeds maximum size " + this.f11590b + ": " + r05));
    L11:
        if (r05 > this.f11590b) goto L17;
        int r06 = this.f11603t + 1;
        this.f11603t = r06;
        AbstractC0819g[] r13 = this.f11591c.f11625a;
        int r32 = r13.length;
    L13:
        if (r22 >= r32) goto L15;
        r13[r22].c(r06);
        r22 = r22 + 1;
        goto L13
    L15:
        g2 r07 = this.f11592d;
        ((B0) r07.f11681c).m();
        ((e2) r07.f11680b).e();
        this.f11596m = 2;
        return;
    L7:
        r03 = false;
        goto L8
    L20:
        throw new c5.l0(c5.j0.f9991m.g("gRPC frame header malformed: reserved bits not zero"));
    }

    public final boolean f() {
        c2 r02 = this.f11591c;
        int r22 = 0;
    L7:
        th = th;
    L29:
        if (r22 <= 0) goto L33;
        this.f11589a.a(r22);
        if (this.f11596m != 2) goto L33;
        r02.a(r22);
        this.f11604u += r22;
    L33:
        throw th;
    L4:
        if (this.f11599p != null) goto L9;
        this.f11599p = new C1097z();     // Catch: Throwable -> L7
    L9:
        int r32 = 0;
    L36:
        int r42 = this.f11597n - this.f11599p.f11852c;     // Catch: Throwable -> L21
        if (r42 <= 0) goto L23;
        int r52 = this.f11600q.f11852c;     // Catch: Throwable -> L21
        if (r52 == 0) goto L14;
        int r43 = Math.min(r42, r52);     // Catch: Throwable -> L21
        r32 = r32 + r43;     // Catch: Throwable -> L21
        this.f11599p.q(this.f11600q.e(r43));     // Catch: Throwable -> L21
        goto L36
    L14:
        if (r32 <= 0) goto L18;
        this.f11589a.a(r32);
        if (this.f11596m != 2) goto L18;
        r02.a(r32);
        this.f11604u += r32;
    L18:
        return false;
    L23:
        if (r32 <= 0) goto L40;
        this.f11589a.a(r32);
        if (this.f11596m != 2) goto L41;
        r02.a(r32);
        this.f11604u += r32;
        return true;
    L41:
        return true;
    L40:
        return true;
    L21:
        th = move-exception;
        int r7 = r32;
        th = th;
        r22 = r7;
        goto L29
    }
}
