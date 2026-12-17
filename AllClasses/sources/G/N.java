package G;

import S.C0480l;
import S.C0488p;
import S.Q0;
import e0.C1003n;
import e0.InterfaceC1006q;

/* loaded from: classes.dex */
public final class N extends kotlin.jvm.internal.m implements B5.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2364a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f2365b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ M0.J f2366c;

    public N(int r12, int r22, M0.J r32) {
        this.f2364a = r12;
        this.f2365b = r22;
        this.f2366c = r32;
        super(3);
    }

    @Override // B5.f
    public final Object invoke(Object r21, Object r22, Object r23) {
        InterfaceC1006q r12 = (InterfaceC1006q) r21;
        C0488p r13 = (C0488p) r22;
        ((Number) r23).intValue();
        r13.T(408240218);
        int r24 = this.f2364a;
        int r32 = this.f2365b;
        T.s(r24, r32);
        C1003n r42 = C1003n.f11167a;
        if (r24 != 1) goto L6;
        if (r32 != Integer.MAX_VALUE) goto L6;
        r13.p(false);
        return r42;
    L6:
        Y0.b r8 = (Y0.b) r13.k(E0.A0.f1706f);
        R0.d r9 = (R0.d) r13.k(E0.A0.f1708i);
        Y0.k r10 = (Y0.k) r13.k(E0.A0.f1710l);
        M0.J r11 = this.f2366c;
        boolean r122 = r13.f(r11) | r13.f(r10);
        Object r132 = r13.I();
        S.Q r14 = C0480l.f6456a;
        if (r122 == true) goto L9;
        if (r132 == r14) goto L9;
    L10:
        M0.J r133 = (M0.J) r132;
        boolean r123 = r13.f(r9) | r13.f(r133);
        Object r15 = r13.I();
        if (r123 == true) goto L13;
        if (r15 == r14) goto L13;
    L25:
        Q0 r152 = (Q0) r15;
        Object r52 = r152.getValue();
        boolean r53 = r13.f(r52) | (((r13.f(r8) | r13.f(r9)) | r13.f(r11)) | r13.f(r10));
        Object r6 = r13.I();
        if (r53 == true) goto L28;
        if (r6 == r14) goto L28;
    L29:
        int r54 = ((Number) r6).intValue();
        Object r62 = r152.getValue();
        boolean r63 = r13.f(r62) | (((r13.f(r8) | r13.f(r9)) | r13.f(r11)) | r13.f(r10));
        Object r7 = r13.I();
        if (r63 == true) goto L32;
        if (r7 == r14) goto L32;
    L33:
        int r64 = ((Number) r7).intValue() - r54;
        Integer r72 = null;
        if (r24 != 1) goto L37;
        Integer r25 = null;
    L38:
        if (r32 == Integer.MAX_VALUE) goto L41;
        r72 = Integer.valueOf(((r32 - 1) * r64) + r54);
    L41:
        float r33 = Float.NaN;
        if (r25 == null) goto L44;
        float r26 = r8.c0(r25.intValue());
    L45:
        if (r72 == null) goto L47;
        r33 = r8.c0(r72.intValue());
    L47:
        InterfaceC1006q r43 = androidx.compose.foundation.layout.c.e(r42, r26, r33);
        r13.p(false);
        return r43;
    L44:
        r26 = Float.NaN;
        goto L45
    L37:
        r25 = Integer.valueOf(((r24 - 1) * r64) + r54);
    L32:
        StringBuilder r65 = new StringBuilder();
        String r73 = k0.f2525a;
        r65.append(r73);
        r65.append('\n');
        r65.append(r73);
        r7 = Integer.valueOf((int) (k0.a(r133, r8, r9, r65.toString(), 2) & 4294967295L));
        r13.c0(r7);
    L28:
        r6 = Integer.valueOf((int) (k0.a(r133, r8, r9, k0.f2525a, 1) & 4294967295L));
        r13.c0(r6);
    L13:
        M0.B r124 = r133.f3716a;
        R0.o r153 = r124.f3678f;
        R0.k r66 = r124.f3675c;
        if (r66 != null) goto L16;
        r66 = R0.k.f6245c;
    L16:
        R0.i r55 = r124.f3676d;
        if (r55 == null) goto L19;
        int r56 = r55.f6242a;
    L20:
        R0.j r125 = r124.f3677e;
        if (r125 == null) goto L23;
        int r126 = r125.f6243a;
    L24:
        r15 = ((R0.e) r9).b(r153, r66, r56, r126);
        r13.c0(r15);
        goto L25
    L23:
        r126 = 1;
        goto L24
    L19:
        r56 = 0;
    L9:
        r132 = K2.h.N(r11, r10);
        r13.c0(r132);
        goto L10
    }
}
