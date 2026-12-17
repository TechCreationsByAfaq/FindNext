package T;

import B.O;
import D0.Y;
import K.C0272m;
import S.A0;
import S.C0464d;
import S.C0481l0;
import S.C0498u0;

/* loaded from: classes.dex */
public final class x extends C {

    /* renamed from: c, reason: collision with root package name */
    public static final x f6857c = null;

    static {
        int r32 = 1;
        f6857c = new x(r32, 0, 2);
    }

    @Override // T.C
    public final void a(C0272m r8, O r9, A0 r10, Y r11) {
        boolean r92 = false;
        int r82 = r8.d(0);
        int r02 = r10.o();
        int r12 = r10.f6313v;
        int r22 = r10.E(r10.f6295b, r10.p(r12));
        int r13 = r10.f(r10.f6295b, r10.p(r12 + 1));
        int r23 = Math.max(r22, r13 - r82);
    L3:
        if (r23 >= r13) goto L11;
        Object r32 = r10.f6296c[r10.g(r23)];
        if ((r32 instanceof C0498u0) == false) goto L8;
        r11.h(((C0498u0) r32).f6589a, r02 - r23, -1, -1);
    L10:
        r23 = r23 + 1;
        goto L3
    L8:
        if ((r32 instanceof C0481l0) == false) goto L10;
        ((C0481l0) r32).d();
        goto L10
    L11:
        if (r82 <= 0) goto L13;
        boolean r112 = true;
    L14:
        C0464d.R(r112);
        int r113 = r10.f6313v;
        int r03 = r10.E(r10.f6295b, r10.p(r113));
        int r14 = r10.f(r10.f6295b, r10.p(r113 + 1)) - r82;
        if (r14 < r03) goto L17;
        r92 = true;
    L17:
        C0464d.R(r92);
        r10.C(r14, r82, r113);
        int r93 = r10.f6301i;
        if (r93 < r03) goto L25;
        r10.f6301i = r93 - r82;
        return;
    L25:
        return;
    L13:
        r112 = false;
        goto L14
    }

    @Override // T.C
    public final String b(int r22) {
        if (I2.b.A(r22, 0) == false) goto L6;
        return "count";
    L6:
        return super.b(r22);
    }
}
