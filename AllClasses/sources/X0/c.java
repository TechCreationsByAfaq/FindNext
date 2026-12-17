package X0;

import S0.r;
import l0.AbstractC1288p;
import l0.C1292u;

/* loaded from: classes.dex */
public final class c implements n {

    /* renamed from: a, reason: collision with root package name */
    public final long f7259a;

    public c(long r32) {
        this.f7259a = r32;
        if (r32 == 16) goto L6;
        return;
    L6:
        throw new IllegalArgumentException("ColorStyle value must be specified, use TextForegroundStyle.Unspecified instead.");
    }

    @Override // X0.n
    public final float a() {
        return C1292u.d(this.f7259a);
    }

    @Override // X0.n
    public final long b() {
        return this.f7259a;
    }

    @Override // X0.n
    public final /* synthetic */ n c(n r12) {
        return r.b(this, r12);
    }

    @Override // X0.n
    public final AbstractC1288p d() {
        return null;
    }

    @Override // X0.n
    public final n e(B5.a r22) {
        if (equals(l.f7278a) == true) goto L6;
        return this;
    L6:
        return (n) r22.invoke();
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof c) == true) goto L9;
        return false;
    L9:
        if (C1292u.c(this.f7259a, ((c) r8).f7259a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        return C1292u.i(this.f7259a);
    }

    public final String toString() {
        return "ColorStyle(value=" + C1292u.j(this.f7259a) + ')';
    }
}
