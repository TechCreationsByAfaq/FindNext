package A;

import D0.InterfaceC0142y;
import a.AbstractC0552a;
import e0.AbstractC1005p;
import p5.C1554t;

/* loaded from: classes.dex */
public final class g0 extends AbstractC1005p implements InterfaceC0142y {

    /* renamed from: s, reason: collision with root package name */
    public float f126s;

    /* renamed from: t, reason: collision with root package name */
    public float f127t;

    /* renamed from: u, reason: collision with root package name */
    public float f128u;

    /* renamed from: v, reason: collision with root package name */
    public float f129v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f130w;

    @Override // D0.InterfaceC0142y
    public final /* synthetic */ int a(D0.Q r12, B0.E r22, int r32) {
        return AbstractC0028w.l(this, r12, r22, r32);
    }

    @Override // D0.InterfaceC0142y
    public final /* synthetic */ int d(D0.Q r12, B0.E r22, int r32) {
        return AbstractC0028w.i(this, r12, r22, r32);
    }

    @Override // D0.InterfaceC0142y
    public final /* synthetic */ int f(D0.Q r12, B0.E r22, int r32) {
        return AbstractC0028w.f(this, r12, r22, r32);
    }

    @Override // D0.InterfaceC0142y
    public final B0.G g(B0.H r6, B0.E r7, long r8) {
        int r02 = r6.G(this.f126s);
        int r12 = r6.G(this.f128u) + r02;
        int r03 = r6.G(this.f127t);
        int r22 = r6.G(this.f129v) + r03;
        B0.O r72 = r7.a(AbstractC0552a.O(-r12, r8, -r22));
        int r04 = AbstractC0552a.C(r72.f423a + r12, r8);
        int r82 = AbstractC0552a.B(r72.f424b + r22, r8);
        e0 r9 = new e0(this, r72, r6, 1);
        return r6.i(r04, r82, C1554t.f14915a, r9);
    }

    @Override // D0.InterfaceC0142y
    public final /* synthetic */ int h(D0.Q r12, B0.E r22, int r32) {
        return AbstractC0028w.c(this, r12, r22, r32);
    }
}
