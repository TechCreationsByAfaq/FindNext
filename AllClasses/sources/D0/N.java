package D0;

import a.AbstractC0552a;

/* loaded from: classes.dex */
public final class N {

    /* renamed from: a, reason: collision with root package name */
    public final F f1146a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f1147b;

    /* renamed from: c, reason: collision with root package name */
    public int f1148c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f1149d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f1150e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f1151f;
    public boolean g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f1152h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f1153i;
    public int j;

    /* renamed from: k, reason: collision with root package name */
    public int f1154k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f1155l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f1156m;

    /* renamed from: n, reason: collision with root package name */
    public int f1157n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f1158o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f1159p;

    /* renamed from: q, reason: collision with root package name */
    public int f1160q;

    /* renamed from: r, reason: collision with root package name */
    public final L f1161r;

    /* renamed from: s, reason: collision with root package name */
    public K f1162s;

    /* renamed from: t, reason: collision with root package name */
    public long f1163t;

    /* renamed from: u, reason: collision with root package name */
    public final B.J f1164u;

    public N(F r32) {
        this.f1146a = r32;
        this.f1148c = 5;
        this.f1161r = new L(this);
        this.f1163t = AbstractC0552a.l(0, 0, 15);
        this.f1164u = new B.J(this, 7);
    }

    public final d0 a() {
        return (d0) this.f1146a.f1052B.f1203d;
    }

    public final void b(int r42) {
        int r02 = this.f1157n;
        this.f1157n = r42;
        boolean r12 = false;
        if (r02 != 0) goto L5;
        boolean r03 = true;
    L6:
        if (r42 != 0) goto L8;
        r12 = true;
    L8:
        if (r03 == r12) goto L18;
        F r04 = this.f1146a.s();
        if (r04 == null) goto L12;
        N r05 = r04.f1053C;
    L13:
        if (r05 == null) goto L19;
        if (r42 != 0) goto L16;
        r05.b(r05.f1157n - 1);
        return;
    L16:
        r05.b(r05.f1157n + 1);
        return;
    L19:
        return;
    L12:
        r05 = null;
        goto L13
    L18:
        return;
    L5:
        r03 = false;
        goto L6
    }

    public final void c(int r42) {
        int r02 = this.f1160q;
        this.f1160q = r42;
        boolean r12 = false;
        if (r02 != 0) goto L5;
        boolean r03 = true;
    L6:
        if (r42 != 0) goto L8;
        r12 = true;
    L8:
        if (r03 == r12) goto L18;
        F r04 = this.f1146a.s();
        if (r04 == null) goto L12;
        N r05 = r04.f1053C;
    L13:
        if (r05 == null) goto L19;
        if (r42 != 0) goto L16;
        r05.c(r05.f1160q - 1);
        return;
    L16:
        r05.c(r05.f1160q + 1);
        return;
    L19:
        return;
    L12:
        r05 = null;
        goto L13
    L18:
        return;
    L5:
        r03 = false;
        goto L6
    }

    public final void d(boolean r22) {
        if (this.f1156m == r22) goto L14;
        this.f1156m = r22;
        if (r22 == true) goto L7;
    L9:
        if (r22 == false) goto L11;
        return;
    L11:
        if (this.f1155l == true) goto L17;
        b(this.f1157n - 1);
        return;
    L17:
        return;
    L7:
        if (this.f1155l == true) goto L9;
        b(this.f1157n + 1);
        return;
    }

    public final void e(boolean r22) {
        if (this.f1155l == r22) goto L14;
        this.f1155l = r22;
        if (r22 == true) goto L7;
    L9:
        if (r22 == false) goto L11;
        return;
    L11:
        if (this.f1156m == true) goto L17;
        b(this.f1157n - 1);
        return;
    L17:
        return;
    L7:
        if (this.f1156m == true) goto L9;
        b(this.f1157n + 1);
        return;
    }

    public final void f(boolean r22) {
        if (this.f1159p == r22) goto L14;
        this.f1159p = r22;
        if (r22 == true) goto L7;
    L9:
        if (r22 == false) goto L11;
        return;
    L11:
        if (this.f1158o == true) goto L17;
        c(this.f1160q - 1);
        return;
    L17:
        return;
    L7:
        if (this.f1158o == true) goto L9;
        c(this.f1160q + 1);
        return;
    }

    public final void g(boolean r22) {
        if (this.f1158o == r22) goto L14;
        this.f1158o = r22;
        if (r22 == true) goto L7;
    L9:
        if (r22 == false) goto L11;
        return;
    L11:
        if (this.f1159p == true) goto L17;
        c(this.f1160q - 1);
        return;
    L17:
        return;
    L7:
        if (this.f1159p == true) goto L9;
        c(this.f1160q + 1);
        return;
    }

    public final void h() {
        L r02 = this.f1161r;
        Object r12 = r02.f1138v;
        F r42 = this.f1146a;
        N r52 = r02.f1126K;
        if (r12 != null) goto L8;
        if (r52.a().j() != null) goto L8;
    L13:
        K r03 = this.f1162s;
        if (r03 == null) goto L32;
        Object r13 = r03.f1097A;
        N r53 = r03.f1099C;
        if (r13 != null) goto L21;
        S r14 = r53.a().B0();
        kotlin.jvm.internal.l.d(r14);
        if (r14.f1177q.j() != null) goto L21;
        return;
    L21:
        if (r03.f1115z == false) goto L37;
        r03.f1115z = false;
        S r15 = r53.a().B0();
        kotlin.jvm.internal.l.d(r15);
        r03.f1097A = r15.f1177q.j();
        if (AbstractC0124f.r(r42) == false) goto L28;
        F r04 = r42.s();
        if (r04 == null) goto L33;
        F.T(r04, false, 7);
        return;
    L33:
        return;
    L28:
        F r05 = r42.s();
        if (r05 == null) goto L35;
        F.R(r05, false, 7);
        return;
    L35:
        return;
    L37:
        return;
    L32:
        return;
    L8:
        if (r02.f1137u == false) goto L13;
        r02.f1137u = false;
        r02.f1138v = r52.a().j();
        F r06 = r42.s();
        if (r06 == null) goto L13;
        F.T(r06, false, 7);
        goto L13
    }
}
