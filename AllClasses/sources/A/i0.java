package A;

import D0.InterfaceC0142y;
import a.AbstractC0552a;
import e0.AbstractC1005p;
import p5.C1554t;

/* loaded from: classes.dex */
public final class i0 extends AbstractC1005p implements InterfaceC0142y {

    /* renamed from: s, reason: collision with root package name */
    public h0 f142s;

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
        float r12 = 0;
        if (Float.compare(this.f142s.a(r6.getLayoutDirection()), r12) < 0) goto L13;
        if (Float.compare(this.f142s.f137b, r12) < 0) goto L13;
        if (Float.compare(this.f142s.b(r6.getLayoutDirection()), r12) < 0) goto L13;
        if (Float.compare(this.f142s.f139d, r12) < 0) goto L13;
        int r13 = r6.G(this.f142s.b(r6.getLayoutDirection())) + r6.G(this.f142s.a(r6.getLayoutDirection()));
        int r22 = r6.G(this.f142s.f139d) + r6.G(this.f142s.f137b);
        B0.O r72 = r7.a(AbstractC0552a.O(-r13, r8, -r22));
        return r6.i(AbstractC0552a.C(r72.f423a + r13, r8), AbstractC0552a.B(r72.f424b + r22, r8), C1554t.f14915a, new e0(r72, r6, this));
    L13:
        throw new IllegalArgumentException("Padding must be non-negative");
    }

    @Override // D0.InterfaceC0142y
    public final /* synthetic */ int h(D0.Q r12, B0.E r22, int r32) {
        return AbstractC0028w.c(this, r12, r22, r32);
    }
}
