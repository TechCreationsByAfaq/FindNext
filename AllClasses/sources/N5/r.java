package N5;

import C.y;
import L5.AbstractC0283a;
import L5.C0304k0;
import L5.C0318w;
import L5.F;
import L5.p0;
import L5.v0;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import o5.C1514n;
import s5.InterfaceC1690d;
import s5.InterfaceC1696j;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class r extends AbstractC0283a implements s, g {

    /* renamed from: d, reason: collision with root package name */
    public final c f4348d;

    public r(InterfaceC1696j r22, c r32) {
        super(r22, true);
        this.f4348d = r32;
    }

    @Override // L5.AbstractC0283a
    public final void X(Throwable r32, boolean r42) {
        if (this.f4348d.j(r32, false) == true) goto L7;
        if (r42 == true) goto L8;
        F.q(r32, this.f3579c);
        return;
    L8:
        return;
    }

    @Override // L5.AbstractC0283a
    public final void Y(Object r22) {
        C1514n r23 = (C1514n) r22;
        this.f4348d.c(null);
    }

    @Override // N5.t
    public final Object a(AbstractC1789i r22) {
        return this.f4348d.a(r22);
    }

    public final void a0(q r6) {
        c r02 = this.f4348d;
        r02.getClass();
    L3:
        AtomicReferenceFieldUpdater r12 = c.f4310o;
        if (r12.compareAndSet(r02, null, r6) == true) goto L31;
        if (r12.get(r02) == null) goto L3;
    L8:
        Object r22 = r12.get(r02);
        y r32 = e.f4327q;
        if (r22 != r32) goto L19;
        y r42 = e.f4328r;
    L12:
        if (r12.compareAndSet(r02, r32, r42) == true) goto L13;
        if (r12.get(r02) == r32) goto L12;
    L13:
        r6.invoke(r02.o());
        return;
    L19:
        if (r22 != e.f4328r) goto L23;
        throw new IllegalStateException("Another handler was already registered and successfully invoked");
    L23:
        throw new IllegalStateException(("Another handler is already registered: " + r22).toString());
    }

    @Override // N5.u
    public final boolean c(Throwable r32) {
        return this.f4348d.j(r32, false);
    }

    @Override // L5.v0, L5.InterfaceC0302j0
    public final void cancel(CancellationException r32) {
        Object r02 = v0.f3647a.get(this);
        if ((r02 instanceof C0318w) == false) goto L5;
        return;
    L5:
        if ((r02 instanceof p0) == true) goto L7;
    L9:
        if (r32 != null) goto L11;
        r32 = new C0304k0(t(), null, this);
    L11:
        r(r32);
        return;
    L7:
        if (((p0) r02).d() == false) goto L9;
    }

    @Override // N5.t
    public final Object e() {
        return this.f4348d.e();
    }

    @Override // N5.u
    public final Object g(Object r22) {
        return this.f4348d.g(r22);
    }

    @Override // N5.u
    public final Object i(Object r22, InterfaceC1690d r32) {
        return this.f4348d.i(r22, r32);
    }

    @Override // N5.t
    public final b iterator() {
        c r02 = this.f4348d;
        r02.getClass();
        return new b(r02);
    }

    @Override // L5.v0
    public final void r(CancellationException r32) {
        CancellationException r33 = v0.U(this, r32);
        this.f4348d.j(r33, true);
        q(r33);
    }
}
