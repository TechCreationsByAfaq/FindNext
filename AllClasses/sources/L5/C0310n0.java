package L5;

import s5.InterfaceC1690d;

/* renamed from: L5.n0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0310n0 extends C0309n {

    /* renamed from: n, reason: collision with root package name */
    public final v0 f3621n;

    public C0310n0(v0 r22, InterfaceC1690d r32) {
        super(1, r32);
        this.f3621n = r22;
    }

    @Override // L5.C0309n
    public final Throwable q(v0 r32) {
        v0 r02 = this.f3621n;
        r02.getClass();
        Object r03 = v0.f3647a.get(r02);
        if ((r03 instanceof p0) == false) goto L8;
        Throwable r12 = ((p0) r03).b();
        if (r12 == null) goto L8;
        return r12;
    L8:
        if ((r03 instanceof C0318w) == false) goto L12;
        return ((C0318w) r03).f3650a;
    L12:
        return r32.getCancellationException();
    }

    @Override // L5.C0309n
    public final String z() {
        return "AwaitContinuation";
    }
}
