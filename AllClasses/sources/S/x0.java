package S;

import D0.C0139v;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class x0 {

    /* renamed from: a, reason: collision with root package name */
    public final y0 f6598a;

    /* renamed from: b, reason: collision with root package name */
    public final int[] f6599b;

    /* renamed from: c, reason: collision with root package name */
    public final int f6600c;

    /* renamed from: d, reason: collision with root package name */
    public final Object[] f6601d;

    /* renamed from: e, reason: collision with root package name */
    public final int f6602e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f6603f;
    public int g;

    /* renamed from: h, reason: collision with root package name */
    public int f6604h;

    /* renamed from: i, reason: collision with root package name */
    public int f6605i;
    public final C0139v j;

    /* renamed from: k, reason: collision with root package name */
    public int f6606k;

    /* renamed from: l, reason: collision with root package name */
    public int f6607l;

    /* renamed from: m, reason: collision with root package name */
    public int f6608m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f6609n;

    public x0(y0 r32) {
        this.f6598a = r32;
        this.f6599b = r32.f6610a;
        int r02 = r32.f6611b;
        this.f6600c = r02;
        this.f6601d = r32.f6612c;
        this.f6602e = r32.f6613d;
        this.f6604h = r02;
        this.f6605i = -1;
        this.j = new C0139v(1, false);
    }

    public final C0462c a(int r42) {
        ArrayList r02 = this.f6598a.f6617m;
        int r12 = C0464d.S(r42, this.f6600c, r02);
        if (r12 >= 0) goto L6;
        C0462c r22 = new C0462c(r42);
        r02.add(-(r12 + 1), r22);
        return r22;
    L6:
        return (C0462c) r02.get(r12);
    }

    public final Object b(int[] r22, int r32) {
        if (C0464d.m(r22, r32) == false) goto L10;
        int r33 = r32 * 5;
        if (r33 < r22.length) goto L7;
        int r23 = r22.length;
    L11:
        return this.f6601d[r23];
    L7:
        int r02 = r22[r33 + 4];
        r23 = C0464d.z(r22[r33 + 1] >> 29) + r02;
        goto L11
    L10:
        return C0480l.f6456a;
    }

    public final void c() {
        this.f6603f = true;
        y0 r02 = this.f6598a;
        r02.getClass();
        if (this.f6598a != r02) goto L8;
        int r12 = r02.f6614e;
        if (r12 <= 0) goto L8;
        r02.f6614e = r12 - 1;
        return;
    L8:
        C0464d.x("Unexpected reader close()");
        throw null;
    }

    public final void d() {
        if (this.f6606k == 0) goto L5;
        return;
    L5:
        if (this.g != this.f6604h) goto L7;
        boolean r02 = true;
    L8:
        if (r02 == false) goto L21;
        int r03 = this.f6605i;
        int[] r12 = this.f6599b;
        int r04 = C0464d.r(r12, r03);
        this.f6605i = r04;
        int r42 = this.f6600c;
        if (r04 >= 0) goto L12;
        int r52 = r42;
    L13:
        this.f6604h = r52;
        int r53 = this.j.b();
        if (r53 >= 0) goto L16;
        this.f6607l = 0;
        this.f6608m = 0;
        return;
    L16:
        this.f6607l = r53;
        if (r04 < (r42 - 1)) goto L19;
        int r05 = this.f6602e;
    L20:
        this.f6608m = r05;
        return;
    L19:
        r05 = C0464d.k(r12, r04 + 1);
        goto L20
    L12:
        r52 = C0464d.l(r12, r04) + r04;
        goto L13
    L21:
        C0464d.x("endGroup() not called at the end of a group");
        throw null;
    L7:
        r02 = false;
        goto L8
    }

    public final Object e() {
        int r02 = this.g;
        if (r02 >= this.f6604h) goto L6;
        return b(this.f6599b, r02);
    L6:
        return 0;
    }

    public final int f() {
        int r02 = this.g;
        if (r02 >= this.f6604h) goto L5;
        int[] r12 = this.f6599b;
        return r12[r02 * 5];
    L5:
        return 0;
    }

    public final Object g(int r42, int r52) {
        int[] r02 = this.f6599b;
        int r12 = C0464d.t(r02, r42);
        int r43 = r42 + 1;
        if (r43 >= this.f6600c) goto L5;
        int r44 = r02[(r43 * 5) + 4];
    L6:
        int r13 = r12 + r52;
        if (r13 >= r44) goto L10;
        return this.f6601d[r13];
    L10:
        return C0480l.f6456a;
    L5:
        r44 = this.f6602e;
        goto L6
    }

    public final Object h() {
        if (this.f6606k > 0) goto L9;
        int r02 = this.f6607l;
        if (r02 >= this.f6608m) goto L9;
        this.f6609n = true;
        this.f6607l = r02 + 1;
        return this.f6601d[r02];
    L9:
        this.f6609n = false;
        return C0480l.f6456a;
    }

    public final Object i(int r32) {
        int[] r02 = this.f6599b;
        if (C0464d.o(r02, r32) == true) goto L5;
        return null;
    L5:
        if (C0464d.o(r02, r32) == false) goto L11;
        int r33 = r02[(r32 * 5) + 4];
        return this.f6601d[r33];
    L11:
        return C0480l.f6456a;
    }

    public final Object j(int[] r32, int r42) {
        if (C0464d.n(r32, r42) == false) goto L5;
        Object[] r02 = this.f6601d;
        int r43 = r42 * 5;
        int r12 = r32[r43 + 4];
        return r02[C0464d.z(r32[r43 + 1] >> 30) + r12];
    L5:
        return null;
    }

    public final void k(int r42) {
        if (this.f6606k != 0) goto L5;
        boolean r02 = true;
    L6:
        if (r02 == false) goto L17;
        this.g = r42;
        int[] r03 = this.f6599b;
        int r22 = this.f6600c;
        if (r42 >= r22) goto L10;
        int r43 = C0464d.r(r03, r42);
    L11:
        this.f6605i = r43;
        if (r43 >= 0) goto L14;
        this.f6604h = r22;
    L15:
        this.f6607l = 0;
        this.f6608m = 0;
        return;
    L14:
        this.f6604h = C0464d.l(r03, r43) + r43;
        goto L15
    L10:
        r43 = -1;
        goto L11
    L17:
        C0464d.x("Cannot reposition while in an empty region");
        throw null;
    L5:
        r02 = false;
        goto L6
    }

    public final int l() {
        int r12 = 1;
        if (this.f6606k != 0) goto L5;
        boolean r02 = true;
    L6:
        if (r02 == false) goto L13;
        int r03 = this.g;
        int[] r22 = this.f6599b;
        if (C0464d.o(r22, r03) == true) goto L11;
        r12 = C0464d.q(r22, this.g);
    L11:
        int r04 = this.g;
        this.g = C0464d.l(r22, r04) + r04;
        return r12;
    L13:
        C0464d.x("Cannot skip while in an empty region");
        throw null;
    L5:
        r02 = false;
        goto L6
    }

    public final void m() {
        if (this.f6606k != 0) goto L5;
        boolean r02 = true;
    L6:
        if (r02 == false) goto L9;
        this.g = this.f6604h;
        this.f6607l = 0;
        this.f6608m = 0;
        return;
    L9:
        C0464d.x("Cannot skip the enclosing group while in an empty region");
        throw null;
    L5:
        r02 = false;
        goto L6
    }

    public final void n() {
        if (this.f6606k > 0) goto L21;
        int r02 = this.f6605i;
        int r12 = this.g;
        int[] r22 = this.f6599b;
        if (C0464d.r(r22, r12) != r02) goto L7;
        boolean r03 = true;
    L8:
        if (r03 == false) goto L19;
        int r04 = this.f6607l;
        int r32 = this.f6608m;
        C0139v r52 = this.j;
        if (r04 != 0) goto L13;
        if (r32 != 0) goto L13;
        r52.c(-1);
    L14:
        this.f6605i = r12;
        this.f6604h = C0464d.l(r22, r12) + r12;
        int r05 = r12 + 1;
        this.g = r05;
        this.f6607l = C0464d.t(r22, r12);
        if (r12 < (this.f6600c - 1)) goto L17;
        int r06 = this.f6602e;
    L18:
        this.f6608m = r06;
        return;
    L17:
        r06 = C0464d.k(r22, r05);
    L13:
        r52.c(r04);
        goto L14
    L19:
        C0464d.U("Invalid slot table detected");
        throw null;
    L7:
        r03 = false;
        goto L8
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("SlotReader(current=");
        r02.append(this.g);
        r02.append(", key=");
        r02.append(f());
        r02.append(", parent=");
        r02.append(this.f6605i);
        r02.append(", end=");
        return S0.r.t(r02, this.f6604h, ')');
    }
}
