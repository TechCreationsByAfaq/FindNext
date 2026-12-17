package l0;

import A.AbstractC0028w;
import D0.InterfaceC0142y;
import e0.AbstractC1005p;
import p5.C1554t;

/* renamed from: l0.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1287o extends AbstractC1005p implements InterfaceC0142y {

    /* renamed from: s, reason: collision with root package name */
    public B5.c f13062s;

    public C1287o(B5.c r12) {
        this.f13062s = r12;
    }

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
    public final B0.G g(B0.H r32, B0.E r42, long r52) {
        B0.O r43 = r42.a(r52);
        int r53 = r43.f423a;
        int r6 = r43.f424b;
        C1286n r02 = new C1286n(0, r43, this);
        return r32.i(r53, r6, C1554t.f14915a, r02);
    }

    @Override // D0.InterfaceC0142y
    public final /* synthetic */ int h(D0.Q r12, B0.E r22, int r32) {
        return AbstractC0028w.c(this, r12, r22, r32);
    }

    @Override // e0.AbstractC1005p
    public final boolean j0() {
        return false;
    }

    public final String toString() {
        return "BlockGraphicsLayerModifier(block=" + this.f13062s + ')';
    }
}
