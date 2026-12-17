package v;

import e0.AbstractC1005p;

/* loaded from: classes.dex */
public final class t0 extends AbstractC1005p implements D0.q0 {

    /* renamed from: s, reason: collision with root package name */
    public w0 f16084s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f16085t;

    @Override // D0.q0
    public final /* synthetic */ boolean T() {
        return false;
    }

    @Override // D0.q0
    public final /* synthetic */ boolean V() {
        return false;
    }

    @Override // D0.q0
    public final void X(K0.j r6) {
        I5.j[] r02 = K0.t.f3427a;
        K0.u r03 = K0.r.f3411l;
        I5.j[] r12 = K0.t.f3427a;
        I5.j r22 = r12[6];
        r03.a(r6, Boolean.TRUE);
        K0.h r04 = new K0.h(new s0(this, 0), new s0(this, 1));
        if (this.f16085t == false) goto L5;
        K0.u r23 = K0.r.f3415p;
        I5.j r13 = r12[11];
        r23.a(r6, r04);
        return;
    L5:
        K0.u r24 = K0.r.f3414o;
        I5.j r14 = r12[10];
        r24.a(r6, r04);
    }
}
