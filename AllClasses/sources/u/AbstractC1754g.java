package u;

import C.C0110l;
import S.C0464d;
import S.C0480l;
import S.C0488p;
import S.Q0;
import a.AbstractC0552a;

/* renamed from: u.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1754g {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f15748a = 0;

    static {
        Object r02 = t0.f15848a;
        new Y0.e(0.1f);
        AbstractC0552a.r(0.5f, 0.5f);
        I2.b.j(0.5f, 0.5f);
    }

    public static final Q0 a(float r6, l0 r7, C0488p r8) {
        return b(new Y0.e(r6), n0.f15800c, r7, "DpAnimation", r8, 384);
    }

    public static final Q0 b(Object r8, m0 r9, l0 r10, String r11, C0488p r12, int r13) {
        Object r112 = C0480l.f6456a;
        Object r132 = r12.I();
        if (r132 != r112) goto L5;
        r132 = C0464d.M(null, S.Q.f6396f);
        r12.c0(r132);
    L5:
        S.X r133 = (S.X) r132;
        Object r14 = r12.I();
        if (r14 != r112) goto L8;
        r14 = new C1750c(r8, r9, null);
        r12.c0(r14);
    L8:
        C1750c r15 = (C1750c) r14;
        S.X r6 = C0464d.P(null, r12);
        S.X r52 = C0464d.P(r10, r12);
        Object r92 = r12.I();
        if (r92 != r112) goto L11;
        r92 = I2.b.b(-1, 6, null);
        r12.c0(r92);
    L11:
        N5.g r93 = (N5.g) r92;
        boolean r102 = r12.h(r93) | r12.h(r8);
        Object r02 = r12.I();
        if (r102 == true) goto L14;
        if (r02 == r112) goto L14;
    L15:
        C0464d.i((B5.a) r02, r12);
        boolean r82 = ((r12.h(r93) | r12.h(r15)) | r12.f(r52)) | r12.f(r6);
        Object r103 = r12.I();
        if (r82 == true) goto L18;
        if (r103 == r112) goto L18;
    L19:
        C0464d.f((B5.e) r103, r12, r93);
        Q0 r83 = (Q0) r133.getValue();
        if (r83 == null) goto L22;
        return r83;
    L22:
        return r15.f15698c;
    L18:
        r103 = new C1753f(r93, r15, r52, r6, null);
        r12.c0(r103);
    L14:
        r02 = new C0110l(22, r93, r8);
        r12.c0(r02);
        goto L15
    }
}
