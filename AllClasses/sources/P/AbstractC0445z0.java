package P;

import S.C0480l;
import S.C0481l0;
import S.C0488p;
import a.AbstractC0552a;
import d4.AbstractC0984a;
import e0.InterfaceC1006q;
import k0.C1246f;
import l0.C1292u;
import n0.C1393h;
import n0.InterfaceC1389d;
import u.AbstractC1742A;
import u.AbstractC1751d;
import u.C1768v;
import v.AbstractC1817x;
import v.C1811q;

/* renamed from: P.z0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0445z0 {

    /* renamed from: a, reason: collision with root package name */
    public static final float f5531a = 0.0f;

    /* renamed from: b, reason: collision with root package name */
    public static final InterfaceC1006q f5532b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final float f5533c = 0.0f;

    /* renamed from: d, reason: collision with root package name */
    public static final float f5534d = 0.0f;

    /* renamed from: e, reason: collision with root package name */
    public static final float f5535e = 0.0f;

    /* renamed from: f, reason: collision with root package name */
    public static final C1768v f5536f = null;
    public static final C1768v g = null;

    /* renamed from: h, reason: collision with root package name */
    public static final C1768v f5537h = null;

    /* renamed from: i, reason: collision with root package name */
    public static final C1768v f5538i = null;
    public static final C1768v j = null;

    static {
        float r02 = 10;
        f5531a = r02;
        f5532b = androidx.compose.foundation.layout.b.j(K0.k.a(androidx.compose.ui.layout.a.b(K.f4908c), true, C0432t.f5424f), 0.0f, r02, 1);
        f5533c = 240;
        float r03 = R.m.f6128b;
        f5534d = r03;
        f5535e = R.m.f6129c - (r03 * 2);
        f5536f = new C1768v(0.2f, 0.0f, 0.8f);
        g = new C1768v(0.4f, 0.0f, 1.0f);
        f5537h = new C1768v(0.0f, 0.0f, 0.65f);
        f5538i = new C1768v(0.1f, 0.0f, 0.45f);
        j = new C1768v(0.4f, 0.0f, 0.2f);
    }

    public static final void a(float r34, int r35, int r36, long r37, long r39, C0488p r41, InterfaceC1006q r42) {
        r41.U(-115871647);
        if (((r36 | 25616) & 9363) == 9362) goto L5;
    L8:
        r41.P();
        if ((r36 & 1) != 0) goto L11;
    L14:
        int r02 = AbstractC0435u0.f5445a;
        float r03 = R.m.f6127a;
        long r04 = I.d(26, r41);
        long r22 = C1292u.f13070f;
        int r18 = AbstractC0435u0.f5446b;
        long r43 = r04;
    L15:
        r41.q();
        C1393h r222 = new C1393h(((Y0.b) r41.k(E0.A0.f1706f)).t(r34), 0.0f, r18, 0, 26);
        u.J r19 = AbstractC1751d.m(1, r41);
        u.m0 r12 = u.n0.f15799b;
        k3.o r15 = AbstractC1742A.f15599c;
        u.G r9 = AbstractC1751d.g(r19, 0, 5, r12, AbstractC1751d.l(AbstractC1751d.o(6660, 2, r15)), null, r41, 33208, 16);
        long r30 = r22;
        u.G r7 = AbstractC1751d.f(r19, 286.0f, AbstractC1751d.l(AbstractC1751d.o(1332, 2, r15)), r41, 4536, 8);
        u.L r13 = new u.L();
        r13.f15630a = 1332;
        u.K r23 = r13.a(Float.valueOf(0.0f), 0);
        C1768v r132 = j;
        r23.f15629b = r132;
        r13.a(Float.valueOf(290.0f), 666);
        u.G r24 = AbstractC1751d.f(r19, 290.0f, AbstractC1751d.l(new u.M(r13)), r41, 4536, 8);
        u.L r14 = new u.L();
        r14.f15630a = 1332;
        r14.a(Float.valueOf(0.0f), 666).f15629b = r132;
        r14.a(Float.valueOf(290.0f), r14.f15630a);
        u.G r05 = AbstractC1751d.f(r19, 290.0f, AbstractC1751d.l(new u.M(r14)), r41, 4536, 8);
        InterfaceC1006q r16 = androidx.compose.foundation.layout.c.i(K0.k.a(r42, true, C1811q.f16064e), f5535e);
        boolean r52 = ((((r41.e(r30) | r41.h(r222)) | r41.f(r9)) | r41.f(r24)) | r41.f(r05)) | r41.f(r7);
        long r11 = r43;
        boolean r53 = r52 | r41.e(r11);
        Object r133 = r41.I();
        if (r53 == false) goto L18;
    L19:
        r133 = new C0437v0(r30, r222, r9, r24, r05, r7, r34, r11);
        r41.c0(r133);
    L20:
        AbstractC1817x.a(r16, (B5.c) r133, r41, 0);
        long r92 = r30;
        int r72 = r18;
    L21:
        C0481l0 r134 = r41.s();
        if (r134 == null) goto L25;
        r134.f6460d = new C0439w0(r42, r11, r34, r92, r72, r36);
        return;
    L25:
        return;
    L18:
        if (r133 != C0480l.f6456a) goto L20;
    L11:
        if (r41.x() == true) goto L14;
        r41.N();
        r18 = r35;
        r43 = r37;
        r22 = r39;
        goto L15
    L5:
        if (r41.z() == false) goto L8;
        r41.N();
        r72 = r35;
        r11 = r37;
        r92 = r39;
        goto L21
    }

    public static final void b(float r24, int r25, int r26, long r27, long r29, C0488p r31, InterfaceC1006q r32) {
        r31.U(567589233);
        if (((r26 | 27792) & 9363) == 9362) goto L5;
    L8:
        r31.P();
        if ((r26 & 1) != 0) goto L11;
    L14:
        int r02 = AbstractC0435u0.f5445a;
        float r03 = R.m.f6127a;
        long r04 = I.d(26, r31);
        long r22 = I.d(32, r31);
        int r42 = AbstractC0435u0.f5445a;
        long r13 = r04;
        long r11 = r22;
        int r21 = r42;
        float r20 = AbstractC0435u0.f5447c;
    L15:
        r31.q();
        u.J r9 = AbstractC1751d.m(1, r31);
        u.L r12 = new u.L();
        r12.f15630a = 1800;
        u.K r23 = r12.a(Float.valueOf(0.0f), 0);
        r23.f15629b = f5536f;
        r12.a(Float.valueOf(1.0f), 750);
        u.G r52 = AbstractC1751d.f(r9, 1.0f, AbstractC1751d.l(new u.M(r12)), r31, 4536, 8);
        u.L r14 = new u.L();
        r14.f15630a = 1800;
        u.K r28 = r14.a(Float.valueOf(0.0f), 333);
        r28.f15629b = g;
        r14.a(Float.valueOf(1.0f), 1183);
        u.G r53 = AbstractC1751d.f(r9, 1.0f, AbstractC1751d.l(new u.M(r14)), r31, 4536, 8);
        u.L r15 = new u.L();
        r15.f15630a = 1800;
        u.K r210 = r15.a(Float.valueOf(0.0f), 1000);
        r210.f15629b = f5537h;
        r15.a(Float.valueOf(1.0f), 1567);
        u.G r18 = AbstractC1751d.f(r9, 1.0f, AbstractC1751d.l(new u.M(r15)), r31, 4536, 8);
        u.L r16 = new u.L();
        r16.f15630a = 1800;
        u.K r211 = r16.a(Float.valueOf(0.0f), 1267);
        r211.f15629b = f5538i;
        r16.a(Float.valueOf(1.0f), 1800);
        u.G r05 = AbstractC1751d.f(r9, 1.0f, AbstractC1751d.l(new u.M(r16)), r31, 4536, 8);
        InterfaceC1006q r17 = androidx.compose.foundation.layout.c.j(K0.k.a(r32.e(f5532b), true, C1811q.f16064e), f5533c, f5534d);
        boolean r43 = ((((r31.f(r52) | r31.e(r11)) | r31.f(r53)) | r31.e(r13)) | r31.f(r18)) | r31.f(r05);
        Object r7 = r31.I();
        if (r43 == false) goto L18;
    L21:
        long r222 = r11;
        long r33 = r13;
        r7 = new C0443y0(r21, r20, r52, r222, r53, r33, r18, r05);
        r31.c0(r7);
    L22:
        AbstractC1817x.a(r17, (B5.c) r7, r31, 0);
        float r72 = r20;
    L23:
        C0481l0 r92 = r31.s();
        if (r92 == null) goto L27;
        r92.f6460d = new C0439w0(r32, r33, r222, r21, r72, r26);
        return;
    L27:
        return;
    L18:
        if (r7 == C0480l.f6456a) goto L21;
        r222 = r11;
        r33 = r13;
        goto L22
    L11:
        if (r31.x() == true) goto L14;
        r31.N();
        r20 = r24;
        r21 = r25;
        r13 = r27;
        r11 = r29;
        goto L15
    L5:
        if (r31.z() == false) goto L8;
        r31.N();
        r72 = r24;
        r21 = r25;
        r33 = r27;
        r222 = r29;
        goto L23
    }

    public static final void c(InterfaceC1389d r18, float r19, float r20, long r21, float r23, int r24) {
        float r02 = C1246f.d(r18.e());
        float r12 = C1246f.b(r18.e());
        float r22 = 2;
        float r32 = r12 / r22;
        if (r18.getLayoutDirection() != Y0.k.f7360a) goto L5;
        boolean r42 = true;
    L7:
        if (r42 == false) goto L9;
        float r7 = r19;
    L10:
        float r72 = r7 * r02;
        if (r42 == false) goto L13;
        float r52 = r20;
    L14:
        float r53 = r52 * r02;
        if (l0.M.r(r24, 0) == false) goto L17;
    L22:
        f5.f.h(r18, r21, I2.b.j(r72, r32), I2.b.j(r53, r32), r23, 0, 496);
        return;
    L17:
        if (r12 > r02) goto L22;
        float r13 = r23 / r22;
        H5.d r25 = new H5.d(r13, r02 - r13);
        float r03 = ((Number) AbstractC0984a.y(Float.valueOf(r72), r25)).floatValue();
        float r14 = ((Number) AbstractC0984a.y(Float.valueOf(r53), r25)).floatValue();
        if (Math.abs(r20 - r19) <= 0.0f) goto L24;
        f5.f.h(r18, r21, I2.b.j(r03, r32), I2.b.j(r14, r32), r23, r24, 480);
        return;
    L24:
        return;
    L13:
        r52 = 1.0f - r19;
        goto L14
    L9:
        r7 = 1.0f - r20;
        goto L10
    L5:
        r42 = false;
        goto L7
    }

    public static final void d(InterfaceC1389d r11, float r12, float r13, long r14, C1393h r16) {
        float r02 = 2;
        float r15 = r16.f13603a / r02;
        float r22 = C1246f.d(r11.e()) - (r02 * r15);
        r11.D(r14, r12, r13, I2.b.j(r15, r15), AbstractC0552a.r(r22, r22), r16);
    }
}
