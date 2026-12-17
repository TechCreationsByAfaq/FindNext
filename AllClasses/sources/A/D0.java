package A;

import D0.InterfaceC0142y;
import a.AbstractC0552a;
import d4.AbstractC0984a;
import e0.AbstractC1005p;
import p5.C1554t;

/* loaded from: classes.dex */
public final class D0 extends AbstractC1005p implements InterfaceC0142y {

    /* renamed from: s, reason: collision with root package name */
    public int f14s;

    /* renamed from: t, reason: collision with root package name */
    public kotlin.jvm.internal.m f15t;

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
    public final B0.G g(B0.H r9, B0.E r10, long r11) {
        int r22 = 0;
        if (this.f14s == 1) goto L5;
        int r02 = 0;
    L7:
        if (this.f14s != 2) goto L10;
        r22 = Y0.a.i(r11);
    L10:
        B0.O r52 = r10.a(AbstractC0552a.k(r02, Y0.a.h(r11), r22, Y0.a.g(r11)));
        int r102 = AbstractC0984a.w(r52.f423a, Y0.a.j(r11), Y0.a.h(r11));
        int r112 = AbstractC0984a.w(r52.f424b, Y0.a.i(r11), Y0.a.g(r11));
        return r9.i(r102, r112, C1554t.f14915a, new C0(this, r102, r52, r112, r9));
    L5:
        r02 = Y0.a.j(r11);
        goto L7
    }

    @Override // D0.InterfaceC0142y
    public final /* synthetic */ int h(D0.Q r12, B0.E r22, int r32) {
        return AbstractC0028w.c(this, r12, r22, r32);
    }
}
