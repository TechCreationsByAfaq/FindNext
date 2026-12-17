package P;

import A.AbstractC0028w;
import D0.AbstractC0124f;
import D0.InterfaceC0130l;
import D0.InterfaceC0142y;
import d4.AbstractC0984a;
import e0.AbstractC1005p;
import p5.C1554t;

/* renamed from: P.g0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0408g0 extends AbstractC1005p implements InterfaceC0130l, InterfaceC0142y {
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
    public final B0.G g(B0.H r42, B0.E r52, long r6) {
        int r12 = 0;
        float r22 = 0;
        float r02 = AbstractC0984a.p(((Y0.e) AbstractC0124f.i(this, AbstractC0396a0.f5022a)).f7350a, r22);
        B0.O r53 = r52.a(r6);
        if (this.f11180r == true) goto L5;
    L9:
        boolean r62 = false;
    L11:
        if (Float.isNaN(r02) == true) goto L13;
        r12 = r42.G(r02);
    L13:
        if (r62 == false) goto L15;
        int r7 = Math.max(r53.f423a, r12);
    L16:
        if (r62 == false) goto L18;
        int r63 = Math.max(r53.f424b, r12);
    L20:
        return r42.i(r7, r63, C1554t.f14915a, new A.X(r7, r53, r63));
    L18:
        r63 = r53.f424b;
        goto L20
    L15:
        r7 = r53.f423a;
        goto L16
    L5:
        if (Float.isNaN(r02) == true) goto L9;
        if (Float.compare(r02, r22) <= 0) goto L9;
        r62 = true;
        goto L11
    }

    @Override // D0.InterfaceC0142y
    public final /* synthetic */ int h(D0.Q r12, B0.E r22, int r32) {
        return AbstractC0028w.c(this, r12, r22, r32);
    }
}
