package A;

import D0.InterfaceC0142y;
import a.AbstractC0552a;
import d4.AbstractC0984a;
import e0.AbstractC1005p;
import p5.C1554t;

/* loaded from: classes.dex */
public final class C extends AbstractC1005p implements InterfaceC0142y {

    /* renamed from: s, reason: collision with root package name */
    public int f7s;

    /* renamed from: t, reason: collision with root package name */
    public float f8t;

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
    public final B0.G g(B0.H r52, B0.E r6, long r7) {
        if (Y0.a.d(r7) == true) goto L5;
    L7:
        int r02 = Y0.a.j(r7);
        int r12 = Y0.a.h(r7);
    L9:
        if (Y0.a.c(r7) == true) goto L11;
    L13:
        int r22 = Y0.a.i(r7);
        int r8 = Y0.a.g(r7);
        int r72 = r22;
    L14:
        B0.O r62 = r6.a(AbstractC0552a.k(r02, r12, r72, r8));
        return r52.i(r62.f423a, r62.f424b, C1554t.f14915a, new B(r62, 0));
    L11:
        if (this.f7s == 2) goto L13;
        r72 = AbstractC0984a.w(Math.round(Y0.a.g(r7) * this.f8t), Y0.a.i(r7), Y0.a.g(r7));
        r8 = r72;
        goto L14
    L5:
        if (this.f7s == 1) goto L7;
        r02 = AbstractC0984a.w(Math.round(Y0.a.h(r7) * this.f8t), Y0.a.j(r7), Y0.a.h(r7));
        r12 = r02;
        goto L9
    }

    @Override // D0.InterfaceC0142y
    public final /* synthetic */ int h(D0.Q r12, B0.E r22, int r32) {
        return AbstractC0028w.c(this, r12, r22, r32);
    }
}
