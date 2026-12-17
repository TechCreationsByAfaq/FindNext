package R1;

import K2.h;
import androidx.lifecycle.A;
import androidx.lifecycle.B;
import x2.C1932d;

/* loaded from: classes.dex */
public final class a extends A {

    /* renamed from: l, reason: collision with root package name */
    public final C1932d f6262l;

    /* renamed from: m, reason: collision with root package name */
    public Object f6263m;

    /* renamed from: n, reason: collision with root package name */
    public b f6264n;

    public a(C1932d r22) {
        this.f6262l = r22;
        if (r22.f16836a != null) goto L7;
        r22.f16836a = this;
        return;
    L7:
        throw new IllegalStateException("There is already a listener registered");
    }

    @Override // androidx.lifecycle.A
    public final void e() {
        C1932d r02 = this.f6262l;
        r02.f16837b = true;
        r02.f16839d = false;
        r02.f16838c = false;
        r02.f16843i.drainPermits();
        r02.a();
        r02.g = new S1.a(r02);
        r02.c();
    }

    @Override // androidx.lifecycle.A
    public final void f() {
        this.f6262l.f16837b = false;
    }

    @Override // androidx.lifecycle.A
    public final void g(B r12) {
        super.g(r12);
        this.f6263m = null;
        this.f6264n = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.lifecycle.t, java.lang.Object] */
    public final void i() {
        ?? r02 = this.f6263m;
        b r12 = this.f6264n;
        if (r02 == 0) goto L7;
        if (r12 == null) goto L8;
        super.g(r12);
        d(r02, r12);
        return;
    L8:
        return;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder(64);
        r02.append("LoaderInfo{");
        r02.append(Integer.toHexString(System.identityHashCode(this)));
        r02.append(" #0 : ");
        h.m(this.f6262l, r02);
        r02.append("}}");
        return r02.toString();
    }
}
