package e5;

import c5.EnumC0823k;

/* renamed from: e5.q0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC1072q0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11759a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ K.K f11760b;

    public /* synthetic */ RunnableC1072q0(K.K r12, int r22) {
        this.f11759a = r22;
        this.f11760b = r12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch(this.f11759a) {
            case 0: goto L10;
            default: goto L4;
        };
    L4:
        K.K r02 = this.f11760b;
        ((C1077s0) r02.f3188d).f11805s.remove((C1066o0) r02.f3187c);
        if (((C1077s0) this.f11760b.f3188d).f11809w.f10006a == EnumC0823k.f10002e) goto L7;
        return;
    L7:
        if (((C1077s0) this.f11760b.f3188d).f11805s.isEmpty() == false) goto L22;
        C1077s0 r03 = (C1077s0) this.f11760b.f3188d;
        r03.getClass();
        RunnableC1054k0 r12 = new RunnableC1054k0(r03, 2);
        r03.f11797k.execute(r12);
        return;
    L22:
        return;
    L10:
        K.K r04 = this.f11760b;
        C1077s0 r13 = (C1077s0) r04.f3188d;
        r13.f11800n = null;
        if (r13.f11810x != null) goto L13;
        C1066o0 r32 = r13.f11807u;
        C1066o0 r05 = (C1066o0) r04.f3187c;
        if (r32 != r05) goto L24;
        r13.f11808v = r05;
        C1077s0 r06 = (C1077s0) this.f11760b.f3188d;
        r06.f11807u = null;
        C1077s0.g(r06, EnumC0823k.f9999b);
        return;
    L24:
        return;
    L13:
        if (r13.f11808v != null) goto L15;
        boolean r07 = true;
    L16:
        v0.c.z("Unexpected non-null activeTransport", r07);
        K.K r08 = this.f11760b;
        ((C1066o0) r08.f3187c).f(((C1077s0) r08.f3188d).f11810x);
        return;
    L15:
        r07 = false;
        goto L16
    }
}
