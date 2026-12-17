package J;

import G.T;
import K2.h;
import M0.C0322a;
import M0.J;
import M0.r;
import T3.A;
import Y0.k;
import a.AbstractC0552a;
import d4.AbstractC0984a;
import kotlin.jvm.internal.l;
import p5.C1553s;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public String f3033a;

    /* renamed from: b, reason: collision with root package name */
    public J f3034b;

    /* renamed from: c, reason: collision with root package name */
    public R0.d f3035c;

    /* renamed from: d, reason: collision with root package name */
    public int f3036d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f3037e;

    /* renamed from: f, reason: collision with root package name */
    public int f3038f;
    public int g;

    /* renamed from: h, reason: collision with root package name */
    public long f3039h;

    /* renamed from: i, reason: collision with root package name */
    public Y0.b f3040i;
    public C0322a j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f3041k;

    /* renamed from: l, reason: collision with root package name */
    public long f3042l;

    /* renamed from: m, reason: collision with root package name */
    public b f3043m;

    /* renamed from: n, reason: collision with root package name */
    public r f3044n;

    /* renamed from: o, reason: collision with root package name */
    public k f3045o;

    /* renamed from: p, reason: collision with root package name */
    public long f3046p;

    /* renamed from: q, reason: collision with root package name */
    public int f3047q;

    /* renamed from: r, reason: collision with root package name */
    public int f3048r;

    public d(String r12, J r22, R0.d r32, int r42, boolean r52, int r6, int r7) {
        this.f3033a = r12;
        this.f3034b = r22;
        this.f3035c = r32;
        this.f3036d = r42;
        this.f3037e = r52;
        this.f3038f = r6;
        this.g = r7;
        this.f3039h = a.f3022a;
        this.f3042l = I2.b.g(0, 0);
        this.f3046p = AbstractC0552a.E(0, 0, 0, 0);
        this.f3047q = -1;
        this.f3048r = -1;
    }

    public final int a(int r42, k r52) {
        int r02 = this.f3047q;
        int r12 = this.f3048r;
        if (r42 == r02) goto L5;
    L7:
        int r53 = T.k(b(AbstractC0552a.k(0, r42, 0, com.google.android.gms.common.api.f.API_PRIORITY_OTHER), r52).b());
        this.f3047q = r42;
        this.f3048r = r53;
        return r53;
    L5:
        if (r02 == (-1)) goto L7;
        return r12;
    }

    public final C0322a b(long r11, k r13) {
        r r132 = d(r13);
        boolean r02 = this.f3037e;
        int r12 = this.f3036d;
        float r22 = r132.j();
        int r32 = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
        if (r02 == true) goto L7;
        if (A.u(r12, 2) == true) goto L7;
    L9:
        int r03 = Integer.MAX_VALUE;
    L11:
        if (Y0.a.j(r11) == r03) goto L14;
        r03 = AbstractC0984a.w(T.k(r22), Y0.a.j(r11), r03);
    L14:
        int r112 = Y0.a.g(r11);
        int r23 = Math.min(0, 262142);
        if (r03 != Integer.MAX_VALUE) goto L17;
        int r04 = Integer.MAX_VALUE;
    L18:
        if (r04 != Integer.MAX_VALUE) goto L20;
        int r14 = r23;
    L21:
        int r15 = AbstractC0552a.t(r14);
        if (r112 == Integer.MAX_VALUE) goto L25;
        r32 = Math.min(r15, r112);
    L25:
        long r8 = AbstractC0552a.k(r23, r04, Math.min(r15, 0), r32);
        boolean r113 = this.f3037e;
        int r122 = this.f3036d;
        int r05 = this.f3038f;
        if (r113 == false) goto L28;
    L30:
        if (r05 >= 1) goto L32;
        r05 = 1;
    L32:
        int r6 = r05;
    L34:
        return new C0322a((U0.d) r132, r6, A.u(this.f3036d, 2), r8);
    L28:
        if (A.u(r122, 2) == false) goto L30;
        r6 = 1;
        goto L34
    L20:
        r14 = r04;
        goto L21
    L17:
        r04 = Math.min(r03, 262142);
    L7:
        if (Y0.a.d(r11) == false) goto L9;
        r03 = Y0.a.h(r11);
        goto L11
    }

    public final void c(Y0.b r6) {
        Y0.b r02 = this.f3040i;
        if (r6 == null) goto L5;
        int r12 = a.f3023b;
        long r13 = a.a(r6.b(), r6.n());
    L6:
        if (r02 != null) goto L9;
        this.f3040i = r6;
        this.f3039h = r13;
        return;
    L9:
        if (r6 != null) goto L11;
    L13:
        this.f3040i = r6;
        this.f3039h = r13;
        this.j = null;
        this.f3044n = null;
        this.f3045o = null;
        this.f3047q = -1;
        this.f3048r = -1;
        this.f3046p = AbstractC0552a.E(0, 0, 0, 0);
        this.f3042l = I2.b.g(0, 0);
        this.f3041k = false;
        return;
    L11:
        if (this.f3039h != r13) goto L13;
        return;
    L5:
        r13 = a.f3022a;
        goto L6
    }

    public final r d(k r10) {
        r r02 = this.f3044n;
        if (r02 != null) goto L5;
    L8:
        this.f3045o = r10;
        String r32 = this.f3033a;
        J r42 = h.N(this.f3034b, r10);
        Y0.b r8 = this.f3040i;
        l.d(r8);
        R0.d r7 = this.f3035c;
        C1553s r6 = C1553s.f14914a;
        r02 = new U0.d(r32, r42, r6, r6, r7, r8);
    L9:
        this.f3044n = r02;
        return r02;
    L5:
        if (r10 != this.f3045o) goto L8;
        if (r02.c() == false) goto L9;
        goto L8
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("ParagraphLayoutCache(paragraph=");
        if (this.j == null) goto L5;
        String r12 = "<paragraph>";
    L6:
        r02.append(r12);
        r02.append(", lastDensity=");
        long r13 = this.f3039h;
        int r32 = a.f3023b;
        r02.append("InlineDensity(density=" + Float.intBitsToFloat((int) (r13 >> 32)) + ", fontScale=" + Float.intBitsToFloat((int) (r13 & 4294967295L)) + ')');
        r02.append(')');
        return r02.toString();
    L5:
        r12 = "null";
        goto L6
    }
}
