package B;

import C.C0102d;
import C.C0111m;
import D0.q0;
import e0.AbstractC1005p;

/* loaded from: classes.dex */
public final class E extends AbstractC1005p implements q0 {

    /* renamed from: s, reason: collision with root package name */
    public I5.g f274s;

    /* renamed from: t, reason: collision with root package name */
    public C0111m f275t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f276u;

    /* renamed from: v, reason: collision with root package name */
    public K0.h f277v;

    /* renamed from: w, reason: collision with root package name */
    public final C f278w;

    /* renamed from: x, reason: collision with root package name */
    public C f279x;

    public E(I5.g r12, C0111m r22, boolean r32) {
        this.f274s = r12;
        this.f275t = r22;
        this.f276u = r32;
        this.f278w = new C(this, 0);
        u0();
    }

    @Override // D0.q0
    public final /* synthetic */ boolean T() {
        return false;
    }

    @Override // D0.q0
    public final /* synthetic */ boolean V() {
        return false;
    }

    @Override // D0.q0
    public final void X(K0.j r8) {
        I5.j[] r02 = K0.t.f3427a;
        K0.u r03 = K0.r.f3411l;
        I5.j[] r12 = K0.t.f3427a;
        I5.j r22 = r12[6];
        r03.a(r8, Boolean.TRUE);
        C r04 = this.f278w;
        r8.k(K0.r.f3399E, r04);
        K0.h r05 = this.f277v;
        if (r05 == null) goto L13;
        K0.u r32 = K0.r.f3414o;
        I5.j r42 = r12[10];
        r32.a(r8, r05);
        C r06 = this.f279x;
        if (r06 == null) goto L7;
        r8.k(K0.i.f3347f, new K0.a(null, r06));
    L7:
        B r07 = new B(this, 0);
        r8.k(K0.i.f3341A, new K0.a(null, new C0045n(r07, 19)));
        C0111m r08 = this.f275t;
        boolean r23 = r08.f833b;
        C0102d r09 = r08.f832a;
        if (r23 == false) goto L10;
        K0.b r24 = new K0.b(r09.l(), 1);
    L11:
        K0.u r010 = K0.r.f3407f;
        I5.j r13 = r12[20];
        r010.a(r8, r24);
        return;
    L10:
        r24 = new K0.b(1, r09.l());
        goto L11
    L13:
        kotlin.jvm.internal.l.l("scrollAxisRange");
        throw null;
    }

    @Override // e0.AbstractC1005p
    public final boolean j0() {
        return false;
    }

    public final void u0() {
        this.f277v = new K0.h(new B(this, 1), new B(this, 2));
        if (this.f276u == false) goto L5;
        C r02 = new C(this, 1);
    L6:
        this.f279x = r02;
        return;
    L5:
        r02 = null;
        goto L6
    }
}
