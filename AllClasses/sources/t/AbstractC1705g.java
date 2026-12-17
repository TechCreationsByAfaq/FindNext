package t;

import S.C0480l;
import S.C0488p;
import S.Q0;
import i0.C1180c;
import l0.C1292u;
import m0.AbstractC1336c;
import u.AbstractC1754g;
import u.l0;
import u.m0;
import u.n0;

/* renamed from: t.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1705g {
    public static final Q0 a(long r8, l0 r10, C0488p r11) {
        boolean r02 = r11.f(C1292u.f(r8));
        Object r12 = r11.I();
        if (r02 == false) goto L5;
    L6:
        AbstractC1336c r03 = C1292u.f(r8);
        C1701c r13 = C1701c.f15475a;
        C1180c r22 = new C1180c(r03, 6);
        m0 r04 = n0.f15798a;
        m0 r05 = new m0(r13, r22);
        r11.c0(r05);
        r12 = r05;
    L7:
        C1292u r23 = new C1292u(r8);
        return AbstractC1754g.b(r23, (m0) r12, r10, "ColorAnimation", r11, 384);
    L5:
        if (r12 != C0480l.f6456a) goto L7;
        goto L6
    }

    static {
    }
}
