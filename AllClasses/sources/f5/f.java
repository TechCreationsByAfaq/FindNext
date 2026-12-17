package f5;

import D0.C0126h;
import D0.H;
import S.C0488p;
import a.AbstractC0552a;
import android.graphics.Path;
import android.graphics.RectF;
import k0.AbstractC1241a;
import k0.C1243c;
import k0.C1244d;
import k0.C1245e;
import k0.C1246f;
import l0.AbstractC1288p;
import l0.C1278f;
import l0.C1279g;
import l0.C1281i;
import l0.C1284l;
import l0.C1292u;
import l0.L;
import l0.U;
import n0.AbstractC1390e;
import n0.C1392g;
import n0.C1393h;
import n0.InterfaceC1389d;
import u.AbstractC1756i;
import u5.AbstractC1781a;
import v.AbstractC1812s;
import x0.EnumC1919h;
import x0.y;

/* loaded from: classes.dex */
public abstract /* synthetic */ class f {

    /* renamed from: a, reason: collision with root package name */
    public static final int f11989a = 1;

    public static /* synthetic */ String A(int r12) {
        if (r12 != 1) goto L5;
        return "TLS";
    L5:
        if (r12 == 2) goto L8;
        return "null";
    L8:
        return "PLAINTEXT";
    }

    public static /* synthetic */ String B(int r12) {
        if (r12 != 1) goto L5;
        return "INBOUND";
    L5:
        if (r12 == 2) goto L8;
        return "null";
    L8:
        return "OUTBOUND";
    }

    public static long a(long r22, long r42) {
        return AbstractC0552a.r(C1246f.d(r22) - C1243c.d(r42), C1246f.b(r22) - C1243c.e(r42));
    }

    public static void b(L r42, C1244d r52) {
        C1281i r43 = (C1281i) r42;
        float r02 = r52.f12875a;
        if (Float.isNaN(r02) == true) goto L23;
        float r12 = r52.f12876b;
        if (Float.isNaN(r12) == true) goto L23;
        float r22 = r52.f12877c;
        if (Float.isNaN(r22) == true) goto L23;
        float r53 = r52.f12878d;
        if (Float.isNaN(r53) == true) goto L23;
        if (r43.f13052b != null) goto L13;
        r43.f13052b = new RectF();
    L13:
        RectF r32 = r43.f13052b;
        kotlin.jvm.internal.l.d(r32);
        r32.set(r02, r12, r22, r53);
        RectF r54 = r43.f13052b;
        kotlin.jvm.internal.l.d(r54);
        int r13 = AbstractC1756i.e(1);
        if (r13 == 0) goto L19;
        if (r13 != 1) goto L18;
        Path.Direction r03 = Path.Direction.CW;
    L20:
        r43.f13051a.addRect(r54, r03);
        return;
    L18:
        throw new I0.f();
    L19:
        r03 = Path.Direction.CCW;
    L23:
        throw new IllegalStateException("Invalid rectangle, make sure no value is NaN");
    }

    public static void c(L r6, C1245e r7) {
        C1281i r62 = (C1281i) r6;
        if (r62.f13052b != null) goto L5;
        r62.f13052b = new RectF();
    L5:
        RectF r02 = r62.f13052b;
        kotlin.jvm.internal.l.d(r02);
        float r12 = r7.f12882d;
        float r22 = r7.f12880b;
        r02.set(r7.f12879a, r22, r7.f12881c, r12);
        if (r62.f13053c != null) goto L8;
        r62.f13053c = new float[8];
    L8:
        float[] r03 = r62.f13053c;
        kotlin.jvm.internal.l.d(r03);
        long r13 = r7.f12883e;
        r03[0] = AbstractC1241a.b(r13);
        r03[1] = AbstractC1241a.c(r13);
        long r32 = r7.f12884f;
        r03[2] = AbstractC1241a.b(r32);
        r03[3] = AbstractC1241a.c(r32);
        long r33 = r7.g;
        r03[4] = AbstractC1241a.b(r33);
        r03[5] = AbstractC1241a.c(r33);
        long r34 = r7.f12885h;
        r03[6] = AbstractC1241a.b(r34);
        r03[7] = AbstractC1241a.c(r34);
        RectF r72 = r62.f13052b;
        kotlin.jvm.internal.l.d(r72);
        float[] r04 = r62.f13053c;
        kotlin.jvm.internal.l.d(r04);
        int r14 = AbstractC1756i.e(1);
        if (r14 == 0) goto L14;
        if (r14 != 1) goto L13;
        Path.Direction r15 = Path.Direction.CW;
    L15:
        r62.f13051a.addRoundRect(r72, r04, r15);
        return;
    L13:
        throw new I0.f();
    L14:
        r15 = Path.Direction.CCW;
        goto L15
    }

    public static /* synthetic */ Object d(y r12, AbstractC1781a r22) {
        return r12.a(EnumC1919h.f16739b, r22);
    }

    public static /* synthetic */ void e(l0.r r02, L r12) {
        r02.s(r12);
    }

    public static /* synthetic */ void f(InterfaceC1389d r7, long r8, float r10, long r11, AbstractC1390e r13, int r14) {
        if ((r14 & 4) == 0) goto L5;
        r11 = r7.M();
    L5:
        long r42 = r11;
        if ((r14 & 16) == 0) goto L8;
        r13 = C1392g.f13602a;
    L8:
        r7.x(r8, r10, r42, r13);
    }

    public static void g(InterfaceC1389d r13, C1279g r14, long r15, long r17, float r19, C1284l r20, int r21, int r22) {
        if ((r22 & 16) == 0) goto L5;
        long r8 = r15;
    L7:
        if ((r22 & 32) == 0) goto L9;
        float r10 = 1.0f;
    L11:
        if ((r22 & 512) == 0) goto L13;
        int r12 = 1;
    L14:
        r13.F(r14, 0, r15, r8, r10, r20, r12);
        return;
    L13:
        r12 = r21;
        goto L14
    L9:
        r10 = r19;
        goto L11
    L5:
        r8 = r17;
        goto L7
    }

    public static /* synthetic */ void h(InterfaceC1389d r10, long r11, long r13, long r15, float r17, int r18, int r19) {
        if ((r19 & 16) == 0) goto L5;
        int r9 = 0;
    L6:
        r10.K(r11, r13, r15, r17, r9);
        return;
    L5:
        r9 = r18;
        goto L6
    }

    public static /* synthetic */ void i(InterfaceC1389d r6, L r7, AbstractC1288p r8, float r9, C1393h r10, int r11) {
        if ((r11 & 4) == 0) goto L5;
        r9 = 1.0f;
    L5:
        float r32 = r9;
        AbstractC1390e r102 = r10;
        if ((r11 & 8) == 0) goto L8;
        r102 = C1392g.f13602a;
    L8:
        AbstractC1390e r42 = r102;
        if ((r11 & 32) == 0) goto L12;
        int r92 = 3;
    L13:
        r6.L(r7, r8, r32, r42, r92);
        return;
    L12:
        r92 = 0;
        goto L13
    }

    public static /* synthetic */ void j(H r10, AbstractC1288p r11, long r12, long r14, float r16, AbstractC1390e r17, int r18) {
        if ((r18 & 2) == 0) goto L5;
        long r42 = 0;
    L7:
        if ((r18 & 4) == 0) goto L9;
        long r6 = a(r10.e(), r42);
    L11:
        if ((r18 & 8) == 0) goto L13;
        float r8 = 1.0f;
    L15:
        if ((r18 & 16) == 0) goto L17;
        AbstractC1390e r9 = C1392g.f13602a;
    L18:
        r10.d(r11, r42, r6, r8, r9);
        return;
    L17:
        r9 = r17;
        goto L18
    L13:
        r8 = r16;
        goto L15
    L9:
        r6 = r14;
        goto L11
    L5:
        r42 = r12;
        goto L7
    }

    public static /* synthetic */ void k(InterfaceC1389d r9, long r10, long r12, int r14) {
        if ((r14 & 4) == 0) goto L5;
        r12 = a(r9.e(), 0);
    L5:
        long r6 = r12;
        if ((r14 & 64) == 0) goto L9;
        int r122 = 3;
    L10:
        r9.B(r10, 0, r6, r122);
        return;
    L9:
        r122 = 0;
        goto L10
    }

    public static void l(H r12, U r13, long r14, long r16, long r18, AbstractC1390e r20, int r21) {
        if ((r21 & 2) == 0) goto L5;
        long r42 = 0;
    L7:
        if ((r21 & 4) == 0) goto L9;
        long r6 = a(r12.e(), r42);
    L11:
        if ((r21 & 32) == 0) goto L13;
        AbstractC1390e r11 = C1392g.f13602a;
    L14:
        r12.f(r13, r42, r6, r18, 1.0f, r11);
        return;
    L13:
        r11 = r20;
        goto L14
    L9:
        r6 = r16;
        goto L11
    L5:
        r42 = r14;
        goto L7
    }

    public static void m(InterfaceC1389d r11, long r12, long r14, long r16, long r18, int r20) {
        if ((r20 & 4) == 0) goto L5;
        long r7 = a(r11.e(), r14);
    L6:
        r11.r(r12, r14, r7, r18);
        return;
    L5:
        r7 = r16;
        goto L6
    }

    public static /* synthetic */ int n(int r12) {
        if (r12 != 1) goto L5;
        return 1;
    L5:
        if (r12 != 2) goto L9;
        return -1;
    L9:
        throw null;
    }

    public static int o(float r02, int r12, int r22) {
        return (Float.floatToIntBits(r02) + r12) * r22;
    }

    public static int p(int r02, long r12, int r32) {
        return (C1292u.i(r12) + r02) * r32;
    }

    public static String q(int r12, String r22) {
        return r22 + r12;
    }

    public static String r(String r12, String r22) {
        return r12 + r22;
    }

    public static String s(String r12, String r22, String r32) {
        return r12 + r22 + r32;
    }

    public static String t(StringBuilder r02, float r12, char r22) {
        r02.append(r12);
        r02.append(r22);
        return r02.toString();
    }

    public static StringBuilder u(String r12, int r22, String r32) {
        StringBuilder r02 = new StringBuilder(r12);
        r02.append(r22);
        r02.append(r32);
        return r02;
    }

    public static void v(int r02, int r12, int r22, int r32, int r42) {
        AbstractC1812s.a(r02);
        AbstractC1812s.a(r12);
        AbstractC1812s.a(r22);
        AbstractC1812s.a(r32);
        AbstractC1812s.a(r42);
    }

    public static void w(int r02, C0488p r12, int r22, C0126h r32) {
        r12.c0(Integer.valueOf(r02));
        r12.b(Integer.valueOf(r22), r32);
    }

    public static /* synthetic */ void x(int r52, String r6) {
        if (r52 != 0) goto L12;
        StackTraceElement[] r02 = Thread.currentThread().getStackTrace();
        String r22 = kotlin.jvm.internal.l.class.getName();
        int r32 = 0;
    L5:
        if (r02[r32].getClassName().equals(r22) == true) goto L8;
        r32 = r32 + 1;
    L8:
        if (r02[r32].getClassName().equals(r22) == false) goto L10;
        r32 = r32 + 1;
        goto L8
    L10:
        StackTraceElement r03 = r02[r32];
        NullPointerException r53 = new NullPointerException("Parameter specified as non-null is null: method " + r03.getClassName() + "." + r03.getMethodName() + ", parameter " + r6);
        kotlin.jvm.internal.l.j(r53, kotlin.jvm.internal.l.class.getName());
        throw r53;
    }

    public static void y(long r02, StringBuilder r22, String r32) {
        r22.append(C1292u.j(r02));
        r22.append(r32);
    }

    public static void z(C1278f r12, long r22) {
        r12.o().m();
        r12.N(r22);
    }
}
