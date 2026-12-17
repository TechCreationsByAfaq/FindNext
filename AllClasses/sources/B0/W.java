package B0;

import D0.C0126h;
import D0.C0127i;
import D0.C0128j;
import D0.InterfaceC0129k;
import D0.d0;
import S.C0464d;
import S.C0480l;
import S.C0481l0;
import S.C0484n;
import S.C0488p;
import S.InterfaceC0473h0;
import a.AbstractC0552a;
import e0.AbstractC0990a;
import e0.InterfaceC1006q;
import k0.C1243c;
import k0.C1244d;
import k0.C1246f;

/* loaded from: classes.dex */
public abstract class W {

    /* renamed from: a, reason: collision with root package name */
    public static final J f442a = null;

    static {
        f442a = new J(4);
    }

    public static final long a(float r42, float r52) {
        long r02 = Float.floatToRawIntBits(r42);
        long r43 = (Float.floatToRawIntBits(r52) & 4294967295L) | (r02 << 32);
        int r03 = U.f437b;
        return r43;
    }

    public static final void b(Z r7, InterfaceC1006q r8, B5.e r9, C0488p r10, int r11) {
        r10.U(-511989831);
        if ((r11 & 6) == 0) goto L5;
        int r02 = r11;
    L11:
        if ((r11 & 48) != 0) goto L18;
        if (r10.f(r8) == false) goto L15;
        int r12 = 32;
    L16:
        r02 = r02 | r12;
        goto L18
    L15:
        r12 = 16;
    L18:
        if ((r11 & 384) != 0) goto L25;
        if (r10.h(r9) == false) goto L22;
        int r13 = 256;
    L23:
        r02 = r02 | r13;
        goto L25
    L22:
        r13 = 128;
    L25:
        if ((r02 & 147) == 146) goto L27;
    L30:
        int r03 = r10.f6496P;
        C0484n r14 = C0464d.O(r10);
        InterfaceC1006q r22 = AbstractC0990a.d(r10, r8);
        InterfaceC0473h0 r32 = r10.m();
        C0127i r42 = C0127i.f1280d;
        r10.W();
        if (r10.f6495O == false) goto L33;
        r10.l(r42);
    L34:
        C0464d.T(r7.f447c, r10, r7);
        C0464d.T(r7.f448d, r10, r14);
        C0464d.T(r7.f449e, r10, r9);
        InterfaceC0129k.g.getClass();
        C0464d.T(C0128j.f1286e, r10, r32);
        C0464d.T(C0128j.f1285d, r10, r22);
        C0126h r15 = C0128j.g;
        if (r10.f6495O == false) goto L37;
    L38:
        f5.f.w(r03, r10, r03, r15);
    L39:
        r10.p(true);
        if (r10.z() == true) goto L47;
        r10.T(-26580342);
        boolean r04 = r10.h(r7);
        Object r23 = r10.I();
        if (r04 == false) goto L44;
    L45:
        r23 = new B.J(r7, 1);
        r10.c0(r23);
    L46:
        C0464d.i((B5.a) r23, r10);
        r10.p(false);
    L48:
        C0481l0 r102 = r10.s();
        if (r102 == null) goto L52;
        r102.f6460d = new B.H(r7, r8, r9, r11, 1);
        return;
    L52:
        return;
    L44:
        if (r23 != C0480l.f6456a) goto L46;
    L47:
        r10.T(-26502501);
        r10.p(false);
        goto L48
    L37:
        if (kotlin.jvm.internal.l.c(r10.I(), Integer.valueOf(r03)) == true) goto L39;
    L33:
        r10.f0();
        goto L34
    L27:
        if (r10.z() == false) goto L30;
        r10.N();
        goto L48
    L5:
        if (r10.h(r7) == false) goto L7;
        int r05 = 4;
    L8:
        r02 = r05 | r11;
        goto L11
    L7:
        r05 = 2;
        goto L8
    }

    public static final void c(InterfaceC1006q r32, B5.e r42, C0488p r52, int r6) {
        r52.U(-1298353104);
        if ((r6 & 6) == 0) goto L5;
        int r02 = r6;
    L11:
        if ((r6 & 48) != 0) goto L18;
        if (r52.h(r42) == false) goto L15;
        int r12 = 32;
    L16:
        r02 = r02 | r12;
        goto L18
    L15:
        r12 = 16;
    L18:
        if ((r02 & 19) == 18) goto L20;
    L23:
        Object r13 = r52.I();
        if (r13 != C0480l.f6456a) goto L26;
        r13 = new Z(J.f416b);
        r52.c0(r13);
    L26:
        b((Z) r13, r32, r42, r52, (r02 << 3) & 1008);
    L27:
        C0481l0 r53 = r52.s();
        if (r53 == null) goto L31;
        r53.f6460d = new V(r32, r6, 0, r42);
        return;
    L31:
        return;
    L20:
        if (r52.z() == false) goto L23;
        r52.N();
        goto L27
    L5:
        if (r52.f(r32) == false) goto L7;
        int r03 = 4;
    L8:
        r02 = r03 | r6;
        goto L11
    L7:
        r03 = 2;
        goto L8
    }

    public static final C1244d d(InterfaceC0066p r6) {
        InterfaceC0066p r02 = r6.k();
        if (r02 == null) goto L6;
        return r02.m(r6, true);
    L6:
        return new C1244d(0.0f, 0.0f, (int) (r6.N() >> 32), (int) (r6.N() & 4294967295L));
    }

    public static final C1244d e(InterfaceC0066p r12) {
        InterfaceC0066p r02 = g(r12);
        float r13 = (int) (r02.N() >> 32);
        float r22 = (int) (r02.N() & 4294967295L);
        C1244d r122 = g(r12).m(r12, true);
        float r32 = r122.f12875a;
        float r42 = 0.0f;
        if (r32 >= 0.0f) goto L6;
        r32 = 0.0f;
    L6:
        if (r32 <= r13) goto L8;
        r32 = r13;
    L8:
        float r52 = r122.f12876b;
        if (r52 >= 0.0f) goto L12;
        r52 = 0.0f;
    L12:
        if (r52 <= r22) goto L14;
        r52 = r22;
    L14:
        float r6 = r122.f12877c;
        if (r6 >= 0.0f) goto L18;
        r6 = 0.0f;
    L18:
        if (r6 > r13) goto L21;
        r13 = r6;
    L21:
        float r123 = r122.f12878d;
        if (r123 < 0.0f) goto L26;
        r42 = r123;
    L26:
        if (r42 > r22) goto L30;
        r22 = r42;
    L30:
        if (r32 == r13) goto L35;
        if (r52 == r22) goto L35;
        long r62 = r02.h(I2.b.j(r32, r52));
        long r43 = r02.h(I2.b.j(r13, r52));
        long r8 = r02.h(I2.b.j(r13, r22));
        long r03 = r02.h(I2.b.j(r32, r22));
        float r124 = C1243c.d(r62);
        float r23 = C1243c.d(r43);
        float r33 = C1243c.d(r03);
        float r10 = C1243c.d(r8);
        float r11 = Math.min(r124, Math.min(r23, Math.min(r33, r10)));
        float r125 = Math.max(r124, Math.max(r23, Math.max(r33, r10)));
        float r24 = C1243c.e(r62);
        float r34 = C1243c.e(r43);
        float r04 = C1243c.e(r03);
        float r14 = C1243c.e(r8);
        return new C1244d(r11, Math.min(r24, Math.min(r34, Math.min(r04, r14))), r125, Math.max(r24, Math.max(r34, Math.max(r04, r14))));
    L35:
        return C1244d.f12874e;
    }

    public static final boolean f(int r02, int r12) {
        if (r02 != r12) goto L4;
        return true;
    L4:
        return false;
    }

    public static final InterfaceC0066p g(InterfaceC0066p r22) {
        InterfaceC0066p r02 = r22.k();
    L3:
        InterfaceC0066p r12 = r02;
        InterfaceC0066p r03 = r22;
        r22 = r12;
        if (r22 == null) goto L7;
        r02 = r22.k();
        goto L3
    L7:
        if ((r03 instanceof d0) == false) goto L9;
        d0 r23 = (d0) r03;
    L10:
        if (r23 != null) goto L12;
        return r03;
    L12:
        d0 r04 = r23.f1244s;
    L13:
        d0 r13 = r04;
        d0 r05 = r23;
        r23 = r13;
        if (r23 == null) goto L16;
        r04 = r23.f1244s;
        goto L13
    L16:
        return r05;
    L9:
        r23 = null;
        goto L10
    }

    public static final D0.S h(D0.S r22) {
        D0.F r23 = r22.f1177q.f1242q;
    L3:
        D0.F r02 = r23.s();
        D0.F r12 = null;
        if (r02 == null) goto L6;
        D0.F r03 = r02.f1064c;
    L7:
        if (r03 == null) goto L12;
        D0.F r04 = r23.s();
        if (r04 == null) goto L11;
        r12 = r04.f1064c;
    L11:
        kotlin.jvm.internal.l.d(r12);
        D0.F r24 = r23.s();
        kotlin.jvm.internal.l.d(r24);
        r23 = r24.f1064c;
        kotlin.jvm.internal.l.d(r23);
        goto L3
    L12:
        D0.S r25 = ((d0) r23.f1052B.f1203d).B0();
        kotlin.jvm.internal.l.d(r25);
        return r25;
    L6:
        r03 = null;
        goto L7
    }

    public static final long i(long r6, long r8) {
        float r02 = C1246f.d(r6);
        long r12 = U.f436a;
        if (r8 == r12) goto L10;
        float r42 = Float.intBitsToFloat((int) (r8 >> 32)) * r02;
        float r62 = C1246f.b(r6);
        if (r8 != r12) goto L7;
        D5.b.P("ScaleFactor is unspecified");
        throw null;
    L7:
        return AbstractC0552a.r(r42, Float.intBitsToFloat((int) (r8 & 4294967295L)) * r62);
    L10:
        D5.b.P("ScaleFactor is unspecified");
        throw null;
    }
}
