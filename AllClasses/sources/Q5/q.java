package Q5;

import L5.AbstractC0283a;
import L5.F;
import s5.AbstractC1693g;
import s5.InterfaceC1690d;
import s5.InterfaceC1696j;
import u5.InterfaceC1784d;

/* loaded from: classes.dex */
public class q extends AbstractC0283a implements InterfaceC1784d {

    /* renamed from: d, reason: collision with root package name */
    public final InterfaceC1690d f5995d;

    public q(InterfaceC1690d r22, InterfaceC1696j r32) {
        super(r32, true);
        this.f5995d = r22;
    }

    @Override // L5.v0
    public final boolean I() {
        return true;
    }

    @Override // u5.InterfaceC1784d
    public final InterfaceC1784d getCallerFrame() {
        InterfaceC1690d r02 = this.f5995d;
        if ((r02 instanceof InterfaceC1784d) == true) goto L7;
        return null;
    L7:
        return (InterfaceC1784d) r02;
    }

    @Override // L5.v0
    public void l(Object r22) {
        InterfaceC1690d r02 = AbstractC1693g.H(this.f5995d);
        a.h(F.z(r22), r02);
    }

    @Override // L5.v0
    public void n(Object r22) {
        this.f5995d.resumeWith(F.z(r22));
    }

    public void a0() {
    }
}
