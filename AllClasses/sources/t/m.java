package T;

import B.O;
import D0.F;
import D0.Y;
import K.C0272m;
import S.A0;
import S.C0462c;
import S.C0481l0;
import S.C0498u0;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class m extends C {

    /* renamed from: d, reason: collision with root package name */
    public static final m f6843d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final m f6844e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final m f6845f = null;
    public static final m g = null;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f6846c;

    static {
        f6843d = new m(1, 2, 0);
        int r12 = 1;
        f6844e = new m(r12, r12, 1);
        f6845f = new m(1, 2, 2);
        int r13 = 1;
        g = new m(r13, r13, 3);
    }

    public /* synthetic */ m(int r12, int r22, int r32) {
        this.f6846c = r32;
        super(r12, r22);
    }

    @Override // T.C
    public final void a(C0272m r52, O r6, A0 r7, Y r8) {
        switch(this.f6846c) {
            case 0: goto L32;
            case 1: goto L30;
            case 2: goto L14;
            default: goto L4;
        };
    L4:
        Object r02 = r52.e(0);
        int r53 = r52.d(0);
        if ((r02 instanceof C0498u0) == false) goto L7;
        ((ArrayList) r8.f1202c).add(((C0498u0) r02).f6589a);
    L7:
        int r62 = r7.g(r7.F(r7.f6311t, r53));
        Object[] r12 = r7.f6296c;
        Object r22 = r12[r62];
        r12[r62] = r02;
        if ((r22 instanceof C0498u0) == false) goto L11;
        r8.h(((C0498u0) r22).f6589a, r7.o() - r7.F(r7.f6311t, r53), -1, -1);
        return;
    L11:
        if ((r22 instanceof C0481l0) == false) goto L35;
        ((C0481l0) r22).d();
        return;
    L35:
        return;
    L14:
        Object r03 = r52.e(0);
        C0462c r13 = (C0462c) r52.e(1);
        int r54 = r52.d(0);
        if ((r03 instanceof C0498u0) == false) goto L17;
        ((ArrayList) r8.f1202c).add(((C0498u0) r03).f6589a);
    L17:
        int r63 = r7.c(r13);
        int r14 = r7.g(r7.F(r63, r54));
        Object[] r23 = r7.f6296c;
        Object r32 = r23[r14];
        r23[r14] = r03;
        if ((r32 instanceof C0498u0) == false) goto L27;
        int r04 = r7.o() - r7.F(r63, r54);
        C0498u0 r33 = (C0498u0) r32;
        C0462c r55 = r33.f6590b;
        if (r55 != null) goto L22;
    L24:
        int r56 = -1;
        int r64 = -1;
    L25:
        r8.h(r33.f6589a, r04, r56, r64);
        return;
    L22:
        if (r55.a() == false) goto L24;
        r56 = r7.c(r55);
        r64 = r7.o() - r7.f(r7.f6295b, r7.p(r7.q(r56) + r56));
        goto L25
    L27:
        if ((r32 instanceof C0481l0) == false) goto L37;
        ((C0481l0) r32).d();
        return;
    L37:
        return;
    L30:
        C0462c r05 = (C0462c) r52.e(0);
        int r57 = r52.d(0);
        r6.L();
        r05.getClass();
        Object r72 = r7.w(r7.c(r05));
        r6.getClass();
        ((F) r6.f320d).y(r57, (F) r72);
        return;
    L32:
        Object r06 = ((B5.a) r52.e(0)).invoke();
        C0462c r15 = (C0462c) r52.e(1);
        r52.d(0);
        r15.getClass();
        r7.M(r7.c(r15), r06);
        r6.getClass();
        F r58 = (F) r06;
        r6.o(r06);
    }

    @Override // T.C
    public final String b(int r22) {
        switch(this.f6846c) {
            case 0: goto L20;
            case 1: goto L15;
            case 2: goto L10;
            default: goto L5;
        };
    L5:
        if (I2.b.A(r22, 0) == false) goto L8;
        return "groupSlotIndex";
    L8:
        return super.b(r22);
    L10:
        if (I2.b.A(r22, 0) == false) goto L13;
        return "groupSlotIndex";
    L13:
        return super.b(r22);
    L15:
        if (I2.b.A(r22, 0) == false) goto L18;
        return "insertIndex";
    L18:
        return super.b(r22);
    L20:
        if (I2.b.A(r22, 0) == false) goto L23;
        return "insertIndex";
    L23:
        return super.b(r22);
    }

    @Override // T.C
    public final String c(int r22) {
        switch(this.f6846c) {
            case 0: goto L23;
            case 1: goto L18;
            case 2: goto L10;
            default: goto L5;
        };
    L5:
        if (K2.h.w(r22, 0) == false) goto L8;
        return "value";
    L8:
        return super.c(r22);
    L10:
        if (K2.h.w(r22, 0) == false) goto L13;
        return "value";
    L13:
        if (K2.h.w(r22, 1) == false) goto L16;
        return "anchor";
    L16:
        return super.c(r22);
    L18:
        if (K2.h.w(r22, 0) == false) goto L21;
        return "groupAnchor";
    L21:
        return super.c(r22);
    L23:
        if (K2.h.w(r22, 0) == false) goto L26;
        return "factory";
    L26:
        if (K2.h.w(r22, 1) == false) goto L29;
        return "groupAnchor";
    L29:
        return super.c(r22);
    }
}
