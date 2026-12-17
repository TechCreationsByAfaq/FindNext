package E0;

import a.AbstractC0552a;
import android.graphics.Outline;
import android.os.Build;
import k0.AbstractC1241a;
import k0.C1243c;
import k0.C1244d;
import k0.C1245e;
import k0.C1246f;
import l0.C1281i;

/* loaded from: classes.dex */
public final class Q0 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f1920a;

    /* renamed from: b, reason: collision with root package name */
    public final Outline f1921b;

    /* renamed from: c, reason: collision with root package name */
    public l0.K f1922c;

    /* renamed from: d, reason: collision with root package name */
    public C1281i f1923d;

    /* renamed from: e, reason: collision with root package name */
    public l0.L f1924e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f1925f;
    public boolean g;

    /* renamed from: h, reason: collision with root package name */
    public l0.L f1926h;

    /* renamed from: i, reason: collision with root package name */
    public C1245e f1927i;
    public float j;

    /* renamed from: k, reason: collision with root package name */
    public long f1928k;

    /* renamed from: l, reason: collision with root package name */
    public long f1929l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f1930m;

    public Q0() {
        this.f1920a = true;
        Outline r02 = new Outline();
        r02.setAlpha(1.0f);
        this.f1921b = r02;
        this.f1928k = 0;
        this.f1929l = 0;
    }

    public final void a(l0.r r20) {
        d();
        l0.L r22 = this.f1924e;
        if (r22 == null) goto L5;
        r20.s(r22);
        return;
    L5:
        float r23 = this.j;
        if (r23 <= 0.0f) goto L31;
        l0.L r32 = this.f1926h;
        C1245e r42 = this.f1927i;
        if (r32 == null) goto L25;
        long r52 = this.f1928k;
        long r7 = this.f1929l;
        if (r42 == null) goto L25;
        if (T3.A.D(r42) == false) goto L25;
        float r9 = C1243c.d(r52);
        if (r42.f12879a != r9) goto L25;
        float r92 = C1243c.e(r52);
        if (r42.f12880b != r92) goto L25;
        float r93 = C1243c.d(r52);
        float r10 = C1246f.d(r7) + r93;
        if (r42.f12881c != r10) goto L25;
        float r53 = C1243c.e(r52);
        float r6 = C1246f.b(r7) + r53;
        if (r42.f12882d != r6) goto L25;
        if (AbstractC1241a.b(r42.f12883e) != r23) goto L25;
    L30:
        r20.s(r32);
        return;
    L25:
        float r72 = C1243c.d(this.f1928k);
        float r8 = C1243c.e(this.f1928k);
        float r24 = C1243c.d(this.f1928k);
        float r94 = C1246f.d(this.f1929l) + r24;
        float r25 = C1243c.e(this.f1928k);
        float r102 = C1246f.b(this.f1929l) + r25;
        float r26 = this.j;
        long r43 = v0.c.a(r26, r26);
        long r17 = v0.c.a(AbstractC1241a.b(r43), AbstractC1241a.c(r43));
        C1245e r27 = new C1245e(r72, r8, r94, r102, r17, r17, r17, r17);
        if (r32 != null) goto L28;
        r32 = l0.M.h();
    L29:
        f5.f.c(r32, r27);
        this.f1927i = r27;
        this.f1926h = r32;
        goto L30
    L28:
        ((C1281i) r32).c();
        goto L29
    L31:
        r20.h(C1243c.d(this.f1928k), C1243c.e(this.f1928k), C1243c.d(this.f1928k) + C1246f.d(this.f1929l), C1243c.e(this.f1928k) + C1246f.b(this.f1929l), 1);
    }

    public final Outline b() {
        d();
        if (this.f1930m == true) goto L5;
    L8:
        return null;
    L5:
        if (this.f1920a == false) goto L8;
        return this.f1921b;
    }

    public final boolean c(l0.K r32, float r42, boolean r52, float r6, long r7) {
        this.f1921b.setAlpha(r42);
        boolean r43 = kotlin.jvm.internal.l.c(this.f1922c, r32);
        boolean r02 = !r43;
        if (r43 == true) goto L5;
        this.f1922c = r32;
        this.f1925f = true;
    L5:
        this.f1929l = r7;
        if (r32 == null) goto L11;
        if (r52 == false) goto L9;
    L10:
        boolean r33 = true;
    L13:
        if (this.f1930m == r33) goto L15;
        this.f1930m = r33;
        this.f1925f = true;
    L15:
        return r02;
    L9:
        if (r6 > 0.0f) goto L10;
    L11:
        r33 = false;
        goto L13
    }

    public final void d() {
        if (this.f1925f == false) goto L29;
        this.f1928k = 0;
        this.j = 0.0f;
        this.f1924e = null;
        this.f1925f = false;
        this.g = false;
        l0.K r12 = this.f1922c;
        Outline r22 = this.f1921b;
        if (r12 != null) goto L7;
    L27:
        r22.setEmpty();
        return;
    L7:
        if (this.f1930m == false) goto L27;
        if (C1246f.d(this.f1929l) <= 0.0f) goto L27;
        if (C1246f.b(this.f1929l) <= 0.0f) goto L27;
        this.f1920a = true;
        if ((r12 instanceof l0.I) == false) goto L16;
        C1244d r02 = ((l0.I) r12).f12994a;
        float r13 = r02.f12875a;
        float r32 = r02.f12876b;
        this.f1928k = I2.b.j(r13, r32);
        this.f1929l = AbstractC0552a.r(r02.c(), r02.b());
        r22.setRect(Math.round(r13), Math.round(r32), Math.round(r02.f12877c), Math.round(r02.f12878d));
        return;
    L16:
        if ((r12 instanceof l0.J) == false) goto L25;
        C1245e r03 = ((l0.J) r12).f12995a;
        float r14 = AbstractC1241a.b(r03.f12883e);
        float r23 = r03.f12879a;
        float r33 = r03.f12880b;
        this.f1928k = I2.b.j(r23, r33);
        this.f1929l = AbstractC0552a.r(r03.b(), r03.a());
        if (T3.A.D(r03) == false) goto L20;
        int r42 = Math.round(r23);
        int r52 = Math.round(r33);
        int r6 = Math.round(r03.f12881c);
        int r7 = Math.round(r03.f12882d);
        this.f1921b.setRoundRect(r42, r52, r6, r7, r14);
        this.j = r14;
        return;
    L20:
        C1281i r15 = this.f1923d;
        if (r15 != null) goto L23;
        r15 = l0.M.h();
        this.f1923d = r15;
    L23:
        r15.c();
        f5.f.c(r15, r03);
        e(r15);
        return;
    L25:
        if ((r12 instanceof l0.H) == false) goto L33;
        e(((l0.H) r12).f12993a);
        return;
    L33:
        return;
    }

    public final void e(l0.L r52) {
        int r02 = Build.VERSION.SDK_INT;
        Outline r32 = this.f1921b;
        if (r02 > 28) goto L9;
        if (((C1281i) r52).f13051a.isConvex() == true) goto L9;
        this.f1920a = false;
        r32.setEmpty();
        this.g = true;
    L11:
        this.f1924e = r52;
        return;
    L9:
        if ((r52 instanceof C1281i) == false) goto L14;
        r32.setConvexPath(((C1281i) r52).f13051a);
        this.g = !r32.canClip();
        goto L11
    L14:
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
    }
}
