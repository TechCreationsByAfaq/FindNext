package O;

import B0.InterfaceC0066p;
import D0.AbstractC0124f;
import D0.H;
import D0.InterfaceC0130l;
import D0.InterfaceC0133o;
import D0.InterfaceC0141x;
import P.N;
import P.O;
import e0.AbstractC1005p;
import p5.AbstractC1544j;

/* loaded from: classes.dex */
public abstract class w extends AbstractC1005p implements InterfaceC0130l, InterfaceC0133o, InterfaceC0141x {

    /* renamed from: A, reason: collision with root package name */
    public boolean f4442A;

    /* renamed from: B, reason: collision with root package name */
    public final r.x f4443B;

    /* renamed from: s, reason: collision with root package name */
    public final z.j f4444s;

    /* renamed from: t, reason: collision with root package name */
    public final boolean f4445t;

    /* renamed from: u, reason: collision with root package name */
    public final float f4446u;

    /* renamed from: v, reason: collision with root package name */
    public final N f4447v;

    /* renamed from: w, reason: collision with root package name */
    public final O f4448w;

    /* renamed from: x, reason: collision with root package name */
    public D f4449x;

    /* renamed from: y, reason: collision with root package name */
    public float f4450y;

    /* renamed from: z, reason: collision with root package name */
    public long f4451z;

    public w(z.j r12, boolean r22, float r32, N r42, O r52) {
        this.f4444s = r12;
        this.f4445t = r22;
        this.f4446u = r32;
        this.f4447v = r42;
        this.f4448w = r52;
        this.f4451z = 0;
        this.f4443B = new r.x();
    }

    @Override // D0.InterfaceC0133o
    public final /* synthetic */ void a0() {
    }

    @Override // D0.InterfaceC0133o
    public final void c(H r52) {
        r52.a();
        D r02 = this.f4449x;
        if (r02 == null) goto L5;
        r02.g(r52, this.f4450y, this.f4447v.a());
    L5:
        v0(r52);
    }

    @Override // D0.InterfaceC0141x
    public final /* synthetic */ void d0(InterfaceC0066p r12) {
    }

    @Override // e0.AbstractC1005p
    public final boolean j0() {
        return false;
    }

    @Override // e0.AbstractC1005p
    public final void m0() {
        L5.F.x(i0(), null, new v(this, null), 3);
    }

    @Override // D0.InterfaceC0141x
    public final void p(long r52) {
        this.f4442A = true;
        Y0.b r02 = AbstractC0124f.v(this).f1079w;
        this.f4451z = I2.b.V(r52);
        float r53 = this.f4446u;
        if (Float.isNaN(r53) == false) goto L5;
        float r54 = q.a(r02, this.f4445t, this.f4451z);
    L6:
        this.f4450y = r54;
        r.x r55 = this.f4443B;
        Object[] r6 = r55.f15083a;
        int r03 = r55.f15084b;
        int r22 = 0;
    L7:
        if (r22 >= r03) goto L9;
        w0((z.n) r6[r22]);
        r22 = r22 + 1;
        goto L7
    L9:
        AbstractC1544j.c0(r55.f15083a, 0, r55.f15084b);
        r55.f15084b = 0;
        return;
    L5:
        r54 = r02.t(r53);
        goto L6
    }

    public abstract void u0(z.l r12, long r22, float r42);

    public abstract void v0(H r12);

    public final void w0(z.n r42) {
        if ((r42 instanceof z.l) == false) goto L6;
        u0((z.l) r42, this.f4451z, this.f4450y);
        return;
    L6:
        if ((r42 instanceof z.m) == false) goto L9;
        x0(((z.m) r42).f17131a);
        return;
    L9:
        if ((r42 instanceof z.k) == false) goto L14;
        x0(((z.k) r42).f17129a);
        return;
    }

    public abstract void x0(z.l r12);
}
