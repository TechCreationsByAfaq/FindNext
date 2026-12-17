package H;

import A.AbstractC0028w;
import A.X;
import B0.E;
import B0.G;
import B0.H;
import B0.O;
import D0.AbstractC0132n;
import D0.InterfaceC0142y;
import D0.Q;
import D0.o0;
import a.AbstractC0552a;
import j0.InterfaceC1214c;
import j0.q;
import p5.C1554t;
import x0.C1911A;
import x0.C1918g;
import x0.EnumC1919h;
import x0.v;

/* loaded from: classes.dex */
public final class c extends AbstractC0132n implements InterfaceC0142y, o0, InterfaceC1214c {

    /* renamed from: u, reason: collision with root package name */
    public B5.a f2756u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f2757v;

    /* renamed from: w, reason: collision with root package name */
    public final C1911A f2758w;

    public c(B5.a r32) {
        this.f2756u = r32;
        b r33 = new b(this, null);
        C1918g r12 = v.f16778a;
        C1911A r13 = new C1911A(null, null, r33);
        u0(r13);
        this.f2758w = r13;
    }

    @Override // j0.InterfaceC1214c
    public final void E(q r12) {
        this.f2757v = r12.a();
    }

    @Override // D0.o0
    public final boolean N() {
        return true;
    }

    @Override // D0.o0
    public final void P() {
        S();
    }

    @Override // D0.o0
    public final void S() {
        this.f2758w.S();
    }

    @Override // D0.InterfaceC0142y
    public final /* synthetic */ int a(Q r12, E r22, int r32) {
        return AbstractC0028w.l(this, r12, r22, r32);
    }

    @Override // D0.o0
    public final /* synthetic */ void b0() {
    }

    @Override // D0.InterfaceC0142y
    public final /* synthetic */ int d(Q r12, E r22, int r32) {
        return AbstractC0028w.i(this, r12, r22, r32);
    }

    @Override // D0.InterfaceC0142y
    public final /* synthetic */ int f(Q r12, E r22, int r32) {
        return AbstractC0028w.f(this, r12, r22, r32);
    }

    @Override // D0.InterfaceC0142y
    public final G g(H r52, E r6, long r7) {
        int r02 = r52.G(androidx.compose.foundation.text.handwriting.a.f9025a);
        int r12 = r52.G(androidx.compose.foundation.text.handwriting.a.f9026b);
        int r22 = r12 * 2;
        int r32 = r02 * 2;
        O r62 = r6.a(AbstractC0552a.O(r22, r7, r32));
        int r72 = r62.f424b - r32;
        int r8 = r62.f423a - r22;
        X r23 = new X(r62, r12, r02, 1);
        return r52.i(r8, r72, C1554t.f14915a, r23);
    }

    @Override // D0.InterfaceC0142y
    public final /* synthetic */ int h(Q r12, E r22, int r32) {
        return AbstractC0028w.c(this, r12, r22, r32);
    }

    @Override // D0.o0
    public final void k() {
        S();
    }

    @Override // D0.o0
    public final void m(C1918g r22, EnumC1919h r32, long r42) {
        this.f2758w.m(r22, r32, r42);
    }
}
