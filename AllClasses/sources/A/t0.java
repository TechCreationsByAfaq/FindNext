package A;

import S.C0464d;
import S.C0467e0;

/* loaded from: classes.dex */
public final class t0 implements v0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f204a;

    /* renamed from: b, reason: collision with root package name */
    public final C0467e0 f205b;

    public t0(C0004a0 r12, String r22) {
        this.f204a = r22;
        this.f205b = C0464d.M(r12, S.Q.f6396f);
    }

    @Override // A.v0
    public final int a(Y0.b r12) {
        return e().f98b;
    }

    @Override // A.v0
    public final int b(Y0.b r12, Y0.k r22) {
        return e().f97a;
    }

    @Override // A.v0
    public final int c(Y0.b r12, Y0.k r22) {
        return e().f99c;
    }

    @Override // A.v0
    public final int d(Y0.b r12) {
        return e().f100d;
    }

    public final C0004a0 e() {
        return (C0004a0) this.f205b.getValue();
    }

    public final boolean equals(Object r22) {
        if (r22 != this) goto L6;
        return true;
    L6:
        if ((r22 instanceof t0) == true) goto L10;
        return false;
    L10:
        return kotlin.jvm.internal.l.c(e(), ((t0) r22).e());
    }

    public final void f(C0004a0 r22) {
        this.f205b.setValue(r22);
    }

    public final int hashCode() {
        return this.f204a.hashCode();
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder();
        r02.append(this.f204a);
        r02.append("(left=");
        r02.append(e().f97a);
        r02.append(", top=");
        r02.append(e().f98b);
        r02.append(", right=");
        r02.append(e().f99c);
        r02.append(", bottom=");
        return S0.r.t(r02, e().f100d, ')');
    }
}
