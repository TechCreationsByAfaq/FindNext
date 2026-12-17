package L5;

import o5.C1510j;
import o5.C1514n;
import s5.AbstractC1693g;
import s5.InterfaceC1690d;
import s5.InterfaceC1696j;
import t5.EnumC1740a;
import u5.AbstractC1781a;

/* renamed from: L5.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0283a extends v0 implements InterfaceC1690d, D {

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC1696j f3579c;

    public AbstractC0283a(InterfaceC1696j r12, boolean r22) {
        super(r22);
        F((InterfaceC0302j0) r12.get(A.f3530b));
        this.f3579c = r12.plus(this);
    }

    @Override // L5.v0
    public final void E(I0.f r22) {
        F.q(r22, this.f3579c);
    }

    @Override // L5.v0
    public final void O(Object r32) {
        if ((r32 instanceof C0318w) == false) goto L9;
        C0318w r33 = (C0318w) r32;
        Throwable r02 = r33.f3650a;
        boolean r12 = true;
        if (C0318w.f3649b.get(r33) == 1) goto L8;
        r12 = false;
    L8:
        X(r02, r12);
        return;
    L9:
        Y(r32);
    }

    public final void Z(E r42, AbstractC0283a r52, B5.e r6) {
        int r43 = r42.ordinal();
        C1514n r02 = C1514n.f14137a;
        if (r43 != 0) goto L5;
        Q5.a.h(r02, AbstractC1693g.H(AbstractC1693g.u(r6, r52, this)));     // Catch: Throwable -> L34
        return;
    L34:
        th = th;
        if ((th instanceof L) == false) goto L38;
        th = ((L) th).f3559a;
    L38:
        resumeWith(K2.h.s(th));
        throw th;
    L5:
        if (r43 != 1) goto L7;
        return;
    L7:
        if (r43 != 2) goto L9;
        kotlin.jvm.internal.l.g(r6, "<this>");
        AbstractC1693g.H(AbstractC1693g.u(r6, r52, this)).resumeWith(r02);
        return;
    L9:
        if (r43 != 3) goto L30;
        InterfaceC1696j r44 = this.f3579c;     // Catch: Throwable -> L21
        Object r03 = Q5.a.n(r44, null);     // Catch: Throwable -> L21
    L14:
        th = move-exception;
        Q5.a.g(r44, r03);     // Catch: Throwable -> L21
        throw th;     // Catch: Throwable -> L21
    L12:
        if ((r6 instanceof AbstractC1781a) == true) goto L16;
        Object r53 = AbstractC1693g.T(r6, r52, this);     // Catch: Throwable -> L14
    L17:
        Q5.a.g(r44, r03);     // Catch: Throwable -> L21
        if (r53 == EnumC1740a.f15587a) goto L45;
        resumeWith(r53);
        return;
    L45:
        return;
    L16:
        kotlin.jvm.internal.A.d(2, r6);     // Catch: Throwable -> L14
        r53 = r6.invoke(r52, this);     // Catch: Throwable -> L14
    L21:
        th = th;
        if ((th instanceof L) == false) goto L28;
        th = ((L) th).f3559a;
    L28:
        resumeWith(K2.h.s(th));
        return;
    L30:
        throw new I0.f();
    }

    @Override // L5.D
    public final InterfaceC1696j d() {
        return this.f3579c;
    }

    @Override // s5.InterfaceC1690d
    public final InterfaceC1696j getContext() {
        return this.f3579c;
    }

    @Override // s5.InterfaceC1690d
    public final void resumeWith(Object r32) {
        Throwable r02 = C1510j.a(r32);
        if (r02 == null) goto L6;
        r32 = new C0318w(r02, false);
    L6:
        Object r33 = K(r32);
        if (r33 != F.f3545e) goto L9;
        return;
    L9:
        n(r33);
    }

    @Override // L5.v0
    public final String t() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    public void Y(Object r12) {
    }

    public void X(Throwable r12, boolean r22) {
    }
}
