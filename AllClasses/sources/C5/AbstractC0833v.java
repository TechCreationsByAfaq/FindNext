package c5;

import d4.AbstractC0984a;

/* renamed from: c5.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0833v extends AbstractC0817e {
    @Override // c5.AbstractC0817e
    public void a(String r22, Throwable r32) {
        f().a(r22, r32);
    }

    @Override // c5.AbstractC0817e
    public void b() {
        f().b();
    }

    @Override // c5.AbstractC0817e
    public final void c(int r22) {
        f().c(r22);
    }

    @Override // c5.AbstractC0817e
    public final void d(com.google.protobuf.D r22) {
        f().d(r22);
    }

    @Override // c5.AbstractC0817e
    public void e(AbstractC0834w r22, Z r32) {
        f().e(r22, r32);
    }

    public abstract AbstractC0817e f();

    public final String toString() {
        S.N r02 = AbstractC0984a.W(this);
        r02.a(f(), "delegate");
        return r02.toString();
    }
}
