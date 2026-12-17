package A;

import D0.InterfaceC0142y;
import a.AbstractC0552a;
import e0.AbstractC1005p;
import p5.C1554t;

/* renamed from: A.b0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0006b0 extends AbstractC1005p implements InterfaceC0142y {

    /* renamed from: s, reason: collision with root package name */
    public int f107s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f108t;

    @Override // D0.InterfaceC0142y
    public final int a(D0.Q r22, B0.E r32, int r42) {
        if (this.f107s != 1) goto L6;
        return r32.R(r42);
    L6:
        return r32.T(r42);
    }

    @Override // D0.InterfaceC0142y
    public final int d(D0.Q r12, B0.E r22, int r32) {
        return r22.U(r32);
    }

    @Override // D0.InterfaceC0142y
    public final int f(D0.Q r22, B0.E r32, int r42) {
        if (this.f107s != 1) goto L6;
        return r32.R(r42);
    L6:
        return r32.T(r42);
    }

    @Override // D0.InterfaceC0142y
    public final B0.G g(B0.H r42, B0.E r52, long r6) {
        if (this.f107s != 1) goto L5;
        int r02 = r52.R(Y0.a.g(r6));
    L7:
        if (r02 >= 0) goto L9;
        r02 = 0;
    L9:
        if (r02 < 0) goto L15;
        long r03 = AbstractC0552a.E(r02, r02, 0, com.google.android.gms.common.api.f.API_PRIORITY_OTHER);
        if (this.f108t == false) goto L13;
        r03 = AbstractC0552a.A(r6, r03);
    L13:
        B0.O r53 = r52.a(r03);
        return r42.i(r53.f423a, r53.f424b, C1554t.f14915a, new B(r53, 1));
    L15:
        v0.c.Y("width(" + r02 + ") must be >= 0");
        throw null;
    L5:
        r02 = r52.T(Y0.a.g(r6));
        goto L7
    }

    @Override // D0.InterfaceC0142y
    public final int h(D0.Q r12, B0.E r22, int r32) {
        return r22.c(r32);
    }
}
