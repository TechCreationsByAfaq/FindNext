package e5;

import c5.C0810D;
import c5.C0814b;
import d4.AbstractC0984a;

/* loaded from: classes.dex */
public abstract class Y implements InterfaceC1020A {
    @Override // e5.Z0
    public void a(c5.j0 r22) {
        g().a(r22);
    }

    @Override // c5.InterfaceC0809C
    public final C0810D b() {
        return g().b();
    }

    @Override // e5.Z0
    public final Runnable d(Y0 r22) {
        return g().d(r22);
    }

    @Override // e5.InterfaceC1020A
    public final C0814b e() {
        return g().e();
    }

    @Override // e5.Z0
    public void f(c5.j0 r22) {
        g().f(r22);
    }

    public abstract InterfaceC1020A g();

    public final String toString() {
        S.N r02 = AbstractC0984a.W(this);
        r02.a(g(), "delegate");
        return r02.toString();
    }
}
