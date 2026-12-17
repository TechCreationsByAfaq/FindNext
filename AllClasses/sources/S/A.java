package S;

import B.C0045n;
import E0.ChoreographerFrameCallbackC0201m0;
import L5.C0309n;
import android.view.Choreographer;
import d4.AbstractC0984a;
import s5.AbstractC1693g;
import s5.InterfaceC1694h;
import s5.InterfaceC1695i;
import s5.InterfaceC1696j;
import t5.EnumC1740a;
import u5.AbstractC1783c;

/* loaded from: classes.dex */
public final class A implements S {

    /* renamed from: a, reason: collision with root package name */
    public static final A f6292a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final Choreographer f6293b = null;

    static {
        f6292a = new A();
        S5.e r02 = L5.P.f3565a;
        f6293b = (Choreographer) L5.F.B(Q5.m.f5990a.f4068d, new C0503z(2, null));
    }

    @Override // S.S
    public final Object b(B5.c r32, AbstractC1783c r42) {
        C0309n r02 = new C0309n(1, AbstractC1693g.H(r42));
        r02.s();
        ChoreographerFrameCallbackC0201m0 r43 = new ChoreographerFrameCallbackC0201m0(r32, r02);
        f6293b.postFrameCallback(r43);
        r02.u(new C0045n(r43, 22));
        Object r33 = r02.r();
        EnumC1740a r44 = EnumC1740a.f15587a;
        return r33;
    }

    @Override // s5.InterfaceC1696j
    public final Object fold(Object r12, B5.e r22) {
        return r22.invoke(r12, this);
    }

    @Override // s5.InterfaceC1696j
    public final InterfaceC1694h get(InterfaceC1695i r12) {
        return AbstractC0984a.D(this, r12);
    }

    @Override // s5.InterfaceC1694h
    public final InterfaceC1695i getKey() {
        return Q.f6392b;
    }

    @Override // s5.InterfaceC1696j
    public final InterfaceC1696j minusKey(InterfaceC1695i r12) {
        return AbstractC0984a.K(this, r12);
    }

    @Override // s5.InterfaceC1696j
    public final InterfaceC1696j plus(InterfaceC1696j r12) {
        return AbstractC0984a.M(this, r12);
    }
}
