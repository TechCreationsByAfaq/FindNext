package l5;

import S.N;
import c5.AbstractC0816d;
import c5.AbstractC0834w;
import d4.AbstractC0984a;
import java.util.List;

/* renamed from: l5.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1310b extends AbstractC0834w {
    @Override // c5.AbstractC0834w
    public final List b() {
        return q().b();
    }

    @Override // c5.AbstractC0834w
    public final AbstractC0816d d() {
        return q().d();
    }

    @Override // c5.AbstractC0834w
    public final Object e() {
        return q().e();
    }

    @Override // c5.AbstractC0834w
    public final void m() {
        q().m();
    }

    @Override // c5.AbstractC0834w
    public void n() {
        q().n();
    }

    @Override // c5.AbstractC0834w
    public void p(List r22) {
        q().p(r22);
    }

    public abstract AbstractC0834w q();

    public String toString() {
        N r02 = AbstractC0984a.W(this);
        r02.a(q(), "delegate");
        return r02.toString();
    }
}
