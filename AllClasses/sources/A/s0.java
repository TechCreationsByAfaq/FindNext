package A;

import D0.InterfaceC0142y;
import a.AbstractC0552a;
import e0.AbstractC1005p;
import p5.C1554t;

/* loaded from: classes.dex */
public final class s0 extends AbstractC1005p implements InterfaceC0142y {

    /* renamed from: s, reason: collision with root package name */
    public float f201s;

    /* renamed from: t, reason: collision with root package name */
    public float f202t;

    @Override // D0.InterfaceC0142y
    public final int a(D0.Q r22, B0.E r32, int r42) {
        int r33 = r32.R(r42);
        if (Y0.e.a(this.f201s, Float.NaN) == true) goto L5;
        int r23 = S0.r.c(this.f201s, r22);
    L6:
        if (r33 < r23) goto L8;
        return r33;
    L8:
        return r23;
    L5:
        r23 = 0;
        goto L6
    }

    @Override // D0.InterfaceC0142y
    public final int d(D0.Q r22, B0.E r32, int r42) {
        int r33 = r32.U(r42);
        if (Y0.e.a(this.f202t, Float.NaN) == true) goto L5;
        int r23 = S0.r.c(this.f202t, r22);
    L6:
        if (r33 < r23) goto L8;
        return r33;
    L8:
        return r23;
    L5:
        r23 = 0;
        goto L6
    }

    @Override // D0.InterfaceC0142y
    public final int f(D0.Q r22, B0.E r32, int r42) {
        int r33 = r32.T(r42);
        if (Y0.e.a(this.f201s, Float.NaN) == true) goto L5;
        int r23 = S0.r.c(this.f201s, r22);
    L6:
        if (r33 < r23) goto L8;
        return r33;
    L8:
        return r23;
    L5:
        r23 = 0;
        goto L6
    }

    @Override // D0.InterfaceC0142y
    public final B0.G g(B0.H r6, B0.E r7, long r8) {
        int r22 = 0;
        if (Y0.e.a(this.f201s, Float.NaN) == false) goto L5;
    L11:
        int r02 = Y0.a.j(r8);
    L12:
        int r32 = Y0.a.h(r8);
        if (Y0.e.a(this.f202t, Float.NaN) == false) goto L15;
    L22:
        r22 = Y0.a.i(r8);
    L23:
        B0.O r72 = r7.a(AbstractC0552a.k(r02, r32, r22, Y0.a.g(r8)));
        return r6.i(r72.f423a, r72.f424b, C1554t.f14915a, new B(r72, 3));
    L15:
        if (Y0.a.i(r8) != 0) goto L22;
        int r12 = r6.G(this.f202t);
        int r42 = Y0.a.g(r8);
        if (r12 <= r42) goto L19;
        r12 = r42;
    L19:
        if (r12 < 0) goto L23;
        r22 = r12;
        goto L23
    L5:
        if (Y0.a.j(r8) != 0) goto L11;
        r02 = r6.G(this.f201s);
        int r33 = Y0.a.h(r8);
        if (r02 <= r33) goto L9;
        r02 = r33;
    L9:
        if (r02 >= 0) goto L12;
        r02 = 0;
        goto L12
    }

    @Override // D0.InterfaceC0142y
    public final int h(D0.Q r22, B0.E r32, int r42) {
        int r33 = r32.c(r42);
        if (Y0.e.a(this.f202t, Float.NaN) == true) goto L5;
        int r23 = S0.r.c(this.f202t, r22);
    L6:
        if (r33 < r23) goto L8;
        return r33;
    L8:
        return r23;
    L5:
        r23 = 0;
        goto L6
    }
}
