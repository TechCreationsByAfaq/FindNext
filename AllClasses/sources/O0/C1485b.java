package o0;

import O.D;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import i0.C1180c;
import k0.AbstractC1241a;
import k0.C1243c;
import k0.C1244d;
import k0.C1245e;
import k0.C1246f;
import l0.C1281i;
import l0.H;
import l0.I;
import l0.J;
import l0.K;
import n0.AbstractC1388c;
import r.AbstractC1589G;
import r.C1585C;

/* renamed from: o0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1485b {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC1487d f13991a;

    /* renamed from: b, reason: collision with root package name */
    public Y0.b f13992b;

    /* renamed from: c, reason: collision with root package name */
    public Y0.k f13993c;

    /* renamed from: d, reason: collision with root package name */
    public kotlin.jvm.internal.m f13994d;

    /* renamed from: e, reason: collision with root package name */
    public final C1180c f13995e;

    /* renamed from: f, reason: collision with root package name */
    public Outline f13996f;
    public boolean g;

    /* renamed from: h, reason: collision with root package name */
    public long f13997h;

    /* renamed from: i, reason: collision with root package name */
    public long f13998i;
    public float j;

    /* renamed from: k, reason: collision with root package name */
    public K f13999k;

    /* renamed from: l, reason: collision with root package name */
    public C1281i f14000l;

    /* renamed from: m, reason: collision with root package name */
    public C1281i f14001m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f14002n;

    /* renamed from: o, reason: collision with root package name */
    public O5.K f14003o;

    /* renamed from: p, reason: collision with root package name */
    public int f14004p;

    /* renamed from: q, reason: collision with root package name */
    public final D f14005q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f14006r;

    /* renamed from: s, reason: collision with root package name */
    public long f14007s;

    /* renamed from: t, reason: collision with root package name */
    public long f14008t;

    /* renamed from: u, reason: collision with root package name */
    public long f14009u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f14010v;

    /* renamed from: w, reason: collision with root package name */
    public RectF f14011w;

    static {
        int r02 = j.f14068a;
        int r03 = j.f14068a;
    }

    public C1485b(InterfaceC1487d r6) {
        this.f13991a = r6;
        this.f13992b = AbstractC1388c.f13601a;
        this.f13993c = Y0.k.f7360a;
        this.f13994d = C1484a.f13988b;
        this.f13995e = new C1180c(this, 3);
        this.g = true;
        this.f13997h = 0;
        this.f13998i = 9205357640488583168L;
        this.f14005q = new D();
        r6.y(false);
        this.f14007s = 0;
        this.f14008t = 0;
        this.f14009u = 9205357640488583168L;
    }

    public final void a() {
        if (this.g == false) goto L49;
        boolean r02 = this.f14010v;
        InterfaceC1487d r22 = this.f13991a;
        Outline r32 = null;
        if (r02 == false) goto L7;
    L10:
        C1281i r03 = this.f14000l;
        if (r03 == null) goto L41;
        RectF r42 = this.f14011w;
        if (r42 != null) goto L15;
        r42 = new RectF();
        this.f14011w = r42;
    L15:
        Path r52 = r03.f13051a;
        r52.computeBounds(r42, false);
        int r6 = Build.VERSION.SDK_INT;
        if (r6 <= 28) goto L18;
    L24:
        Outline r7 = this.f13996f;
        if (r7 != null) goto L28;
        r7 = new Outline();
        this.f13996f = r7;
    L28:
        if (r6 < 30) goto L30;
        k.f14069a.a(r7, r03);
    L31:
        this.f14002n = !r7.canClip();
    L32:
        this.f14000l = r03;
        if (r7 == null) goto L35;
        r7.setAlpha(r22.a());
        r32 = r7;
    L35:
        r22.t(r32, I2.b.g(Math.round(r42.width()), Math.round(r42.height())));
        if (this.f14002n == true) goto L38;
    L40:
        r22.y(this.f14010v);
        goto L49
    L38:
        if (this.f14010v == false) goto L40;
        r22.y(false);
        r22.j();
        goto L49
    L30:
        r7.setConvexPath(r52);
        goto L31
    L18:
        if (r52.isConvex() == true) goto L24;
        Outline r53 = this.f13996f;
        if (r53 == null) goto L23;
        r53.setEmpty();
    L23:
        this.f14002n = true;
        r7 = null;
        goto L32
    L41:
        r22.y(this.f14010v);
        Outline r04 = this.f13996f;
        if (r04 != null) goto L44;
        r04 = new Outline();
        this.f13996f = r04;
    L44:
        long r33 = I2.b.V(this.f14008t);
        long r54 = this.f13997h;
        long r72 = this.f13998i;
        if (r72 != 9205357640488583168L) goto L47;
        long r9 = r33;
    L48:
        Outline r34 = r04;
        r34.setRoundRect(Math.round(C1243c.d(r54)), Math.round(C1243c.e(r54)), Math.round(C1246f.d(r9) + C1243c.d(r54)), Math.round(C1246f.b(r9) + C1243c.e(r54)), this.j);
        r04.setAlpha(r22.a());
        r22.t(r04, (Math.round(C1246f.b(r9)) & 4294967295L) | (Math.round(C1246f.d(r9)) << 32));
        goto L49
    L47:
        r9 = r72;
        goto L48
    L7:
        if (r22.F() > 0.0f) goto L10;
        r22.y(false);
        r22.t(null, 0);
    L49:
        this.g = false;
    }

    public final void b() {
        if (this.f14006r == true) goto L5;
        return;
    L5:
        if (this.f14004p != 0) goto L34;
        D r02 = this.f14005q;
        C1485b r12 = (C1485b) r02.f4359b;
        if (r12 == null) goto L9;
        r12.d();
        r02.f4359b = null;
    L9:
        C1585C r03 = (C1585C) r02.f4361d;
        if (r03 == null) goto L26;
        Object[] r13 = r03.f14997b;
        long[] r22 = r03.f14996a;
        int r32 = r22.length - 2;
        if (r32 < 0) goto L25;
        int r52 = 0;
    L14:
        long r6 = r22[r52];
        if (((((~r6) << 7) & r6) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L23;
        int r8 = 8 - ((~(r52 - r32)) >>> 31);
        int r10 = 0;
    L17:
        if (r10 >= r8) goto L22;
        if ((255 & r6) >= 128) goto L21;
        ((C1485b) r13[(r52 << 3) + r10]).d();
    L21:
        r6 = r6 >> 8;
        r10 = r10 + 1;
        goto L17
    L22:
        if (r8 != 8) goto L25;
    L23:
        if (r52 == r32) goto L25;
        r52 = r52 + 1;
    L25:
        r03.b();
    L26:
        this.f13991a.j();
        return;
    }

    public final K c() {
        K r12 = this.f13999k;
        C1281i r22 = this.f14000l;
        if (r12 != null) goto L18;
        if (r22 == null) goto L7;
        H r13 = new H(r22);
        this.f13999k = r13;
        return r13;
    L7:
        long r14 = I2.b.V(this.f14008t);
        long r32 = this.f13997h;
        long r52 = this.f13998i;
        if (r52 == 9205357640488583168L) goto L11;
        r14 = r52;
    L11:
        float r6 = C1243c.d(r32);
        float r7 = C1243c.e(r32);
        float r8 = C1246f.d(r14) + r6;
        float r9 = C1246f.b(r14) + r7;
        float r15 = this.j;
        if (r15 <= 0.0f) goto L14;
        long r33 = v0.c.a(r15, r15);
        long r16 = v0.c.a(AbstractC1241a.b(r33), AbstractC1241a.c(r33));
        K r17 = new J(new C1245e(r6, r7, r8, r9, r16, r16, r16, r16));
    L15:
        this.f13999k = r17;
        return r17;
    L14:
        r17 = new I(new C1244d(r6, r7, r8, r9));
        goto L15
    L18:
        return r12;
    }

    public final void d() {
        this.f14004p--;
        b();
    }

    public final void e() {
        D r22 = this.f14005q;
        r22.f4360c = (C1485b) r22.f4359b;
        C1585C r32 = (C1585C) r22.f4361d;
        if (r32 != null) goto L5;
    L10:
        r22.f4358a = true;
        this.f13991a.u(this.f13992b, this.f13993c, this, this.f13995e);
        r22.f4358a = false;
        C1485b r42 = (C1485b) r22.f4360c;
        if (r42 == null) goto L13;
        r42.d();
    L13:
        C1585C r23 = (C1585C) r22.f4362e;
        if (r23 != null) goto L16;
        return;
    L16:
        if (r23.h() == false) goto L39;
        Object[] r43 = r23.f14997b;
        long[] r52 = r23.f14996a;
        int r6 = r52.length - 2;
        if (r6 < 0) goto L31;
        int r7 = 0;
    L20:
        long r8 = r52[r7];
        if (((((~r8) << 7) & r8) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L29;
        int r10 = 8 - ((~(r7 - r6)) >>> 31);
        int r12 = 0;
    L23:
        if (r12 >= r10) goto L28;
        if ((255 & r8) >= 128) goto L27;
        ((C1485b) r43[(r7 << 3) + r12]).d();
    L27:
        r8 = r8 >> 8;
        r12 = r12 + 1;
        goto L23
    L28:
        if (r10 != 8) goto L31;
    L29:
        if (r7 == r6) goto L31;
        r7 = r7 + 1;
    L31:
        r23.b();
        return;
    L39:
        return;
    L5:
        if (r32.h() == false) goto L10;
        C1585C r44 = (C1585C) r22.f4362e;
        if (r44 != null) goto L9;
        int r45 = AbstractC1589G.f15004a;
        r44 = new C1585C();
        r22.f4362e = r44;
    L9:
        r44.i(r32);
        r32.b();
        goto L10
    }

    public final void f(long r32, long r52, float r7) {
        if (C1243c.b(this.f13997h, r32) == true) goto L5;
    L10:
        this.f13999k = null;
        this.f14000l = null;
        this.g = true;
        this.f14002n = false;
        this.f13997h = r32;
        this.f13998i = r52;
        this.j = r7;
        a();
        return;
    L5:
        if (C1246f.a(this.f13998i, r52) == false) goto L10;
        if (this.j != r7) goto L10;
        if (this.f14000l != null) goto L10;
    }
}
