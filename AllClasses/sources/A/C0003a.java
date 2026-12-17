package A;

import S.C0464d;
import S.C0467e0;
import j1.C1226c;

/* renamed from: A.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0003a implements v0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f93a;

    /* renamed from: b, reason: collision with root package name */
    public final String f94b;

    /* renamed from: c, reason: collision with root package name */
    public final C0467e0 f95c;

    /* renamed from: d, reason: collision with root package name */
    public final C0467e0 f96d;

    public C0003a(int r12, String r22) {
        this.f93a = r12;
        this.f94b = r22;
        C1226c r13 = C1226c.f12667e;
        S.Q r23 = S.Q.f6396f;
        this.f95c = C0464d.M(r13, r23);
        this.f96d = C0464d.M(Boolean.TRUE, r23);
    }

    @Override // A.v0
    public final int a(Y0.b r12) {
        return e().f12669b;
    }

    @Override // A.v0
    public final int b(Y0.b r12, Y0.k r22) {
        return e().f12668a;
    }

    @Override // A.v0
    public final int c(Y0.b r12, Y0.k r22) {
        return e().f12670c;
    }

    @Override // A.v0
    public final int d(Y0.b r12) {
        return e().f12671d;
    }

    public final C1226c e() {
        return (C1226c) this.f95c.getValue();
    }

    public final boolean equals(Object r42) {
        if (this != r42) goto L6;
        return true;
    L6:
        if ((r42 instanceof C0003a) == true) goto L8;
        return false;
    L8:
        int r43 = ((C0003a) r42).f93a;
        if (this.f93a != r43) goto L12;
        return true;
    L12:
        return false;
    }

    public final void f(r1.u0 r32, int r42) {
        int r02 = this.f93a;
        if (r42 != 0) goto L5;
    L6:
        C1226c r43 = r32.f15355a.f(r02);
        this.f95c.setValue(r43);
        Boolean r33 = Boolean.valueOf(r32.f15355a.p(r02));
        this.f96d.setValue(r33);
        return;
    L5:
        if ((r42 & r02) != 0) goto L6;
    }

    public final int hashCode() {
        return this.f93a;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder();
        r02.append(this.f94b);
        r02.append('(');
        r02.append(e().f12668a);
        r02.append(", ");
        r02.append(e().f12669b);
        r02.append(", ");
        r02.append(e().f12670c);
        r02.append(", ");
        return S0.r.t(r02, e().f12671d, ')');
    }
}
