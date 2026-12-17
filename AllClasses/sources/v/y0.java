package v;

import D0.InterfaceC0142y;
import S.C0461b0;
import c0.AbstractC0782g;
import e0.AbstractC1005p;
import p5.C1554t;
import x.EnumC1865P;

/* loaded from: classes.dex */
public final class y0 extends AbstractC1005p implements InterfaceC0142y {

    /* renamed from: s, reason: collision with root package name */
    public w0 f16104s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f16105t;

    @Override // D0.InterfaceC0142y
    public final int a(D0.Q r12, B0.E r22, int r32) {
        if (this.f16105t == false) goto L6;
        return r22.R(com.google.android.gms.common.api.f.API_PRIORITY_OTHER);
    L6:
        return r22.R(r32);
    }

    @Override // D0.InterfaceC0142y
    public final int d(D0.Q r12, B0.E r22, int r32) {
        if (this.f16105t == false) goto L6;
        return r22.U(r32);
    L6:
        return r22.U(com.google.android.gms.common.api.f.API_PRIORITY_OTHER);
    }

    @Override // D0.InterfaceC0142y
    public final int f(D0.Q r12, B0.E r22, int r32) {
        if (this.f16105t == false) goto L6;
        return r22.T(com.google.android.gms.common.api.f.API_PRIORITY_OTHER);
    L6:
        return r22.T(r32);
    }

    @Override // D0.InterfaceC0142y
    public final B0.G g(B0.H r10, B0.E r11, long r12) {
        if (this.f16105t == false) goto L5;
        EnumC1865P r02 = EnumC1865P.f16471a;
    L6:
        AbstractC1818y.b(r12, r02);
        boolean r03 = this.f16105t;
        int r13 = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
        if (r03 == false) goto L9;
        int r7 = Integer.MAX_VALUE;
    L11:
        if (this.f16105t == false) goto L13;
        r13 = Y0.a.h(r12);
    L13:
        B0.O r112 = r11.a(Y0.a.a(r12, 0, r13, 0, r7, 5));
        int r04 = r112.f423a;
        int r14 = Y0.a.h(r12);
        if (r04 <= r14) goto L16;
        r04 = r14;
    L16:
        int r15 = r112.f424b;
        int r122 = Y0.a.g(r12);
        if (r15 <= r122) goto L19;
        r15 = r122;
    L19:
        int r123 = r112.f424b - r15;
        int r132 = r112.f423a - r04;
        if (this.f16105t == true) goto L23;
        r123 = r132;
    L23:
        w0 r133 = this.f16104s;
        C0461b0 r22 = r133.f16100d;
        C0461b0 r134 = r133.f16097a;
        r22.g(r123);
        AbstractC0782g r23 = c0.r.c();
        if (r23 == null) goto L26;
        B5.c r32 = r23.f();
    L27:
        AbstractC0782g r42 = c0.r.d(r23);
    L32:
        th = move-exception;
        c0.r.g(r23, r42, r32);
        throw th;
    L29:
        if (r134.f() <= r123) goto L34;
        r134.g(r123);     // Catch: Throwable -> L32
    L34:
        c0.r.g(r23, r42, r32);
        w0 r135 = this.f16104s;
        if (this.f16105t == false) goto L37;
        int r24 = r15;
    L38:
        r135.f16098b.g(r24);
        return r10.i(r04, r15, C1554t.f14915a, new G.l0(this, r123, 2, r112));
    L37:
        r24 = r04;
        goto L38
    L26:
        r32 = null;
        goto L27
    L9:
        r7 = Y0.a.g(r12);
        goto L11
    L5:
        r02 = EnumC1865P.f16472b;
        goto L6
    }

    @Override // D0.InterfaceC0142y
    public final int h(D0.Q r12, B0.E r22, int r32) {
        if (this.f16105t == false) goto L6;
        return r22.c(r32);
    L6:
        return r22.c(com.google.android.gms.common.api.f.API_PRIORITY_OTHER);
    }
}
