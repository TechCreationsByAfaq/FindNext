package P;

import S.C0464d;
import S.C0480l;
import S.C0481l0;
import S.C0488p;
import e0.C1003n;
import e0.InterfaceC1006q;
import l0.C1292u;
import t.AbstractC1705g;
import u.AbstractC1751d;
import u.AbstractC1754g;
import v.AbstractC1817x;

/* loaded from: classes.dex */
public abstract class C0 {

    /* renamed from: a, reason: collision with root package name */
    public static final float f4794a = 0.0f;

    /* renamed from: b, reason: collision with root package name */
    public static final float f4795b = 0.0f;

    /* renamed from: c, reason: collision with root package name */
    public static final float f4796c = 0.0f;

    static {
        float r02 = 2;
        f4794a = r02;
        f4795b = 12;
        f4796c = r02;
    }

    public static final void a(boolean r18, InterfaceC1006q r19, boolean r20, A0 r21, C0488p r22, int r23) {
        int r24 = 18;
        boolean r32 = true;
        r22.U(408580840);
        if (r22.g(r18) == false) goto L5;
        int r42 = 4;
    L7:
        if ((((r23 | r42) | 207872) & 74899) == 74898) goto L9;
    L12:
        r22.P();
        int r43 = r23 & 1;
        C1003n r6 = C1003n.f11167a;
        if (r43 != 0) goto L15;
    L19:
        G r44 = (G) r22.k(I.f4895a);
        A0 r7 = r44.f4841S;
        if (r7 == null) goto L21;
    L18:
        C1003n r17 = r6;
    L22:
        r22.q();
        if (r18 == false) goto L25;
        float r52 = f4795b / 2;
    L26:
        S.Q0 r53 = AbstractC1754g.a(r52, AbstractC1751d.o(100, 6, null), r22);
        r7.getClass();
        if (r32 == false) goto L30;
        if (r18 == false) goto L30;
        long r10 = r7.f4769a;
    L37:
        if (r32 == false) goto L39;
        r22.T(350067971);
        Object r62 = AbstractC1705g.a(r10, AbstractC1751d.o(100, 6, null), r22);
        r22.p(false);
    L40:
        r22.T(1327106656);
        r22.p(false);
        C1003n r9 = r17;
        InterfaceC1006q r92 = androidx.compose.foundation.layout.b.h(androidx.compose.foundation.layout.c.q(r19.e(r9).e(r9)), f4794a);
        float r102 = R.n.f6130a;
        InterfaceC1006q r93 = androidx.compose.foundation.layout.c.f(r92);
        boolean r103 = r22.f(r62) | r22.f(r53);
        Object r11 = r22.I();
        if (r103 == false) goto L43;
    L44:
        r11 = new A.x0(r24, r62, r53);
        r22.c0(r11);
    L45:
        AbstractC1817x.a(r93, (B5.c) r11, r22, 0);
        A0 r45 = r7;
    L46:
        C0481l0 r63 = r22.s();
        if (r63 == null) goto L50;
        r63.f6460d = new B0(r18, r19, r32, r45, r23);
        return;
    L50:
        return;
    L43:
        if (r11 != C0480l.f6456a) goto L45;
    L39:
        r22.T(350170674);
        r62 = C0464d.P(new C1292u(r10), r22);
        r22.p(false);
    L30:
        if (r32 == false) goto L33;
        if (r18 == true) goto L33;
        r10 = r7.f4770b;
    L33:
        if (r32 == true) goto L36;
        if (r18 == false) goto L36;
        r10 = r7.f4771c;
    L36:
        r10 = r7.f4772d;
        goto L37
    L25:
        r52 = 0;
        goto L26
    L21:
        float r8 = R.n.f6130a;
        r17 = r6;
        r7 = new A0(I.c(r44, 26), I.c(r44, 19), C1292u.b(0.38f, I.c(r44, 18)), C1292u.b(0.38f, I.c(r44, 18)));
        r44.f4841S = r7;
        goto L22
    L15:
        if (r22.x() == true) goto L19;
        r22.N();
        r32 = r20;
        r7 = r21;
        goto L18
    L9:
        if (r22.z() == false) goto L12;
        r22.N();
        r32 = r20;
        r45 = r21;
        goto L46
    L5:
        r42 = 2;
        goto L7
    }
}
