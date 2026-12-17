package androidx.datastore.preferences.protobuf;

import java.util.Arrays;
import java.util.List;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public abstract class Y {

    /* renamed from: a, reason: collision with root package name */
    public static final Class f9205a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final f0 f9206b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final f0 f9207c = null;

    static {
        U r02 = U.f9195c;
        f0 r03 = null;
        Class<?> r12 = Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessage");     // Catch: Throwable -> L5
    L6:
        f9205a = r12;
        U r13 = U.f9195c;     // Catch: Throwable -> L18
        Class<?> r14 = Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");     // Catch: Throwable -> L10
    L11:
        if (r14 == null) goto L16;
        r03 = (f0) r14.getConstructor(new Class[0]).newInstance(new Object[0]);     // Catch: Throwable -> L18
    L10:
        r14 = null;
    L16:
        f9206b = r03;
        f9207c = new f0();
        return;
    L5:
        r12 = null;
        goto L6
    }

    public static void A(f0 r6, Object r7, Object r8) {
        r6.getClass();
        AbstractC0680v r72 = (AbstractC0680v) r7;
        e0 r62 = r72.unknownFields;
        e0 r82 = ((AbstractC0680v) r8).unknownFields;
        e0 r02 = e0.f9231f;
        if (r02.equals(r82) == false) goto L6;
    L14:
        r72.unknownFields = r62;
        return;
    L6:
        if (r02.equals(r62) == false) goto L8;
        int r03 = r62.f9232a + r82.f9232a;
        int[] r12 = Arrays.copyOf(r62.f9233b, r03);
        System.arraycopy(r82.f9233b, 0, r12, r62.f9232a, r82.f9232a);
        Object[] r32 = Arrays.copyOf(r62.f9234c, r03);
        System.arraycopy(r82.f9234c, 0, r32, r62.f9232a, r82.f9232a);
        r62 = new e0(r03, r12, r32, true);
        goto L14
    L8:
        r62.getClass();
        if (r82.equals(r02) == true) goto L14;
        if (r62.f9236e == false) goto L17;
        int r04 = r62.f9232a + r82.f9232a;
        r62.a(r04);
        System.arraycopy(r82.f9233b, 0, r62.f9233b, r62.f9232a, r82.f9232a);
        System.arraycopy(r82.f9234c, 0, r62.f9234c, r62.f9232a, r82.f9232a);
        r62.f9232a = r04;
        goto L14
    L17:
        throw new UnsupportedOperationException();
    }

    public static boolean B(Object r02, Object r12) {
        if (r02 == r12) goto L8;
        if (r02 != null) goto L5;
    L7:
        return false;
    L5:
        if (r02.equals(r12) == false) goto L7;
    L8:
        return true;
    }

    public static void C(int r22, List r32, F r42, boolean r52) {
        if (r32 != null) goto L4;
        return;
    L4:
        if (r32.isEmpty() == true) goto L22;
        C0671l r43 = (C0671l) r42.f9167a;
        int r02 = 0;
        if (r52 == false) goto L16;
        r43.Q0(r22, 2);
        int r23 = 0;
        int r53 = 0;
    L9:
        if (r23 >= r32.size()) goto L11;
        ((Boolean) r32.get(r23)).getClass();
        Logger r12 = C0671l.j;
        r53 = r53 + 1;
        r23 = r23 + 1;
        goto L9
    L11:
        r43.S0(r53);
    L13:
        if (r02 >= r32.size()) goto L23;
        r43.D0(((Boolean) r32.get(r02)).booleanValue() ? 1 : 0);
        r02 = r02 + 1;
        goto L13
    L23:
        return;
    L16:
        if (r02 >= r32.size()) goto L24;
        r43.F0(r22, ((Boolean) r32.get(r02)).booleanValue());
        r02 = r02 + 1;
        goto L16
    L24:
        return;
    }

    public static void D(int r32, List r42, F r52) {
        if (r42 != null) goto L4;
        return;
    L4:
        if (r42.isEmpty() == true) goto L11;
        r52.getClass();
        int r02 = 0;
    L7:
        if (r02 >= r42.size()) goto L12;
        C0666g r12 = (C0666g) r42.get(r02);
        ((C0671l) r52.f9167a).G0(r32, r12);
        r02 = r02 + 1;
        goto L7
    L12:
        return;
    }

    public static void E(int r32, List r42, F r52, boolean r6) {
        if (r42 != null) goto L4;
        return;
    L4:
        if (r42.isEmpty() == true) goto L22;
        C0671l r53 = (C0671l) r52.f9167a;
        int r02 = 0;
        if (r6 == false) goto L16;
        r53.Q0(r32, 2);
        int r33 = 0;
        int r62 = 0;
    L9:
        if (r33 >= r42.size()) goto L11;
        ((Double) r42.get(r33)).getClass();
        Logger r12 = C0671l.j;
        r62 = r62 + 8;
        r33 = r33 + 1;
        goto L9
    L11:
        r53.S0(r62);
    L13:
        if (r02 >= r42.size()) goto L23;
        r53.L0(Double.doubleToRawLongBits(((Double) r42.get(r02)).doubleValue()));
        r02 = r02 + 1;
        goto L13
    L23:
        return;
    L16:
        if (r02 >= r42.size()) goto L24;
        double r13 = ((Double) r42.get(r02)).doubleValue();
        r53.getClass();
        r53.K0(r32, Double.doubleToRawLongBits(r13));
        r02 = r02 + 1;
        goto L16
    L24:
        return;
    }

    public static void F(int r32, List r42, F r52, boolean r6) {
        if (r42 != null) goto L4;
        return;
    L4:
        if (r42.isEmpty() == true) goto L22;
        C0671l r53 = (C0671l) r52.f9167a;
        int r02 = 0;
        if (r6 == false) goto L16;
        r53.Q0(r32, 2);
        int r33 = 0;
        int r62 = 0;
    L9:
        if (r33 >= r42.size()) goto L11;
        r62 = r62 + C0671l.A0(((Integer) r42.get(r33)).intValue());
        r33 = r33 + 1;
        goto L9
    L11:
        r53.S0(r62);
    L13:
        if (r02 >= r42.size()) goto L23;
        r53.N0(((Integer) r42.get(r02)).intValue());
        r02 = r02 + 1;
        goto L13
    L23:
        return;
    L16:
        if (r02 >= r42.size()) goto L24;
        r53.M0(r32, ((Integer) r42.get(r02)).intValue());
        r02 = r02 + 1;
        goto L16
    L24:
        return;
    }

    public static void G(int r22, List r32, F r42, boolean r52) {
        if (r32 != null) goto L4;
        return;
    L4:
        if (r32.isEmpty() == true) goto L22;
        C0671l r43 = (C0671l) r42.f9167a;
        int r02 = 0;
        if (r52 == false) goto L16;
        r43.Q0(r22, 2);
        int r23 = 0;
        int r53 = 0;
    L9:
        if (r23 >= r32.size()) goto L11;
        ((Integer) r32.get(r23)).getClass();
        Logger r12 = C0671l.j;
        r53 = r53 + 4;
        r23 = r23 + 1;
        goto L9
    L11:
        r43.S0(r53);
    L13:
        if (r02 >= r32.size()) goto L23;
        r43.J0(((Integer) r32.get(r02)).intValue());
        r02 = r02 + 1;
        goto L13
    L23:
        return;
    L16:
        if (r02 >= r32.size()) goto L24;
        r43.I0(r22, ((Integer) r32.get(r02)).intValue());
        r02 = r02 + 1;
        goto L16
    L24:
        return;
    }

    public static void H(int r32, List r42, F r52, boolean r6) {
        if (r42 != null) goto L4;
        return;
    L4:
        if (r42.isEmpty() == true) goto L22;
        C0671l r53 = (C0671l) r52.f9167a;
        int r02 = 0;
        if (r6 == false) goto L16;
        r53.Q0(r32, 2);
        int r33 = 0;
        int r62 = 0;
    L9:
        if (r33 >= r42.size()) goto L11;
        ((Long) r42.get(r33)).getClass();
        Logger r12 = C0671l.j;
        r62 = r62 + 8;
        r33 = r33 + 1;
        goto L9
    L11:
        r53.S0(r62);
    L13:
        if (r02 >= r42.size()) goto L23;
        r53.L0(((Long) r42.get(r02)).longValue());
        r02 = r02 + 1;
        goto L13
    L23:
        return;
    L16:
        if (r02 >= r42.size()) goto L24;
        r53.K0(r32, ((Long) r42.get(r02)).longValue());
        r02 = r02 + 1;
        goto L16
    L24:
        return;
    }

    public static void I(int r22, List r32, F r42, boolean r52) {
        if (r32 != null) goto L4;
        return;
    L4:
        if (r32.isEmpty() == true) goto L22;
        C0671l r43 = (C0671l) r42.f9167a;
        int r02 = 0;
        if (r52 == false) goto L16;
        r43.Q0(r22, 2);
        int r23 = 0;
        int r53 = 0;
    L9:
        if (r23 >= r32.size()) goto L11;
        ((Float) r32.get(r23)).getClass();
        Logger r12 = C0671l.j;
        r53 = r53 + 4;
        r23 = r23 + 1;
        goto L9
    L11:
        r43.S0(r53);
    L13:
        if (r02 >= r32.size()) goto L23;
        r43.J0(Float.floatToRawIntBits(((Float) r32.get(r02)).floatValue()));
        r02 = r02 + 1;
        goto L13
    L23:
        return;
    L16:
        if (r02 >= r32.size()) goto L24;
        float r54 = ((Float) r32.get(r02)).floatValue();
        r43.getClass();
        r43.I0(r22, Float.floatToRawIntBits(r54));
        r02 = r02 + 1;
        goto L16
    L24:
        return;
    }

    public static void J(int r22, List r32, F r42, X r52) {
        if (r32 != null) goto L4;
        return;
    L4:
        if (r32.isEmpty() == true) goto L11;
        r42.getClass();
        int r02 = 0;
    L7:
        if (r02 >= r32.size()) goto L12;
        r42.h(r22, r32.get(r02), r52);
        r02 = r02 + 1;
        goto L7
    L12:
        return;
    }

    public static void K(int r32, List r42, F r52, boolean r6) {
        if (r42 != null) goto L4;
        return;
    L4:
        if (r42.isEmpty() == true) goto L22;
        C0671l r53 = (C0671l) r52.f9167a;
        int r02 = 0;
        if (r6 == false) goto L16;
        r53.Q0(r32, 2);
        int r33 = 0;
        int r62 = 0;
    L9:
        if (r33 >= r42.size()) goto L11;
        r62 = r62 + C0671l.A0(((Integer) r42.get(r33)).intValue());
        r33 = r33 + 1;
        goto L9
    L11:
        r53.S0(r62);
    L13:
        if (r02 >= r42.size()) goto L23;
        r53.N0(((Integer) r42.get(r02)).intValue());
        r02 = r02 + 1;
        goto L13
    L23:
        return;
    L16:
        if (r02 >= r42.size()) goto L24;
        r53.M0(r32, ((Integer) r42.get(r02)).intValue());
        r02 = r02 + 1;
        goto L16
    L24:
        return;
    }

    public static void L(int r32, List r42, F r52, boolean r6) {
        if (r42 != null) goto L4;
        return;
    L4:
        if (r42.isEmpty() == true) goto L22;
        C0671l r53 = (C0671l) r52.f9167a;
        int r02 = 0;
        if (r6 == false) goto L16;
        r53.Q0(r32, 2);
        int r33 = 0;
        int r62 = 0;
    L9:
        if (r33 >= r42.size()) goto L11;
        r62 = r62 + C0671l.A0(((Long) r42.get(r33)).longValue());
        r33 = r33 + 1;
        goto L9
    L11:
        r53.S0(r62);
    L13:
        if (r02 >= r42.size()) goto L23;
        r53.U0(((Long) r42.get(r02)).longValue());
        r02 = r02 + 1;
        goto L13
    L23:
        return;
    L16:
        if (r02 >= r42.size()) goto L24;
        r53.T0(r32, ((Long) r42.get(r02)).longValue());
        r02 = r02 + 1;
        goto L16
    L24:
        return;
    }

    public static void M(int r22, List r32, F r42, X r52) {
        if (r32 != null) goto L4;
        return;
    L4:
        if (r32.isEmpty() == true) goto L11;
        r42.getClass();
        int r02 = 0;
    L7:
        if (r02 >= r32.size()) goto L12;
        r42.k(r22, r32.get(r02), r52);
        r02 = r02 + 1;
        goto L7
    L12:
        return;
    }

    public static void N(int r22, List r32, F r42, boolean r52) {
        if (r32 != null) goto L4;
        return;
    L4:
        if (r32.isEmpty() == true) goto L22;
        C0671l r43 = (C0671l) r42.f9167a;
        int r02 = 0;
        if (r52 == false) goto L16;
        r43.Q0(r22, 2);
        int r23 = 0;
        int r53 = 0;
    L9:
        if (r23 >= r32.size()) goto L11;
        ((Integer) r32.get(r23)).getClass();
        Logger r12 = C0671l.j;
        r53 = r53 + 4;
        r23 = r23 + 1;
        goto L9
    L11:
        r43.S0(r53);
    L13:
        if (r02 >= r32.size()) goto L23;
        r43.J0(((Integer) r32.get(r02)).intValue());
        r02 = r02 + 1;
        goto L13
    L23:
        return;
    L16:
        if (r02 >= r32.size()) goto L24;
        r43.I0(r22, ((Integer) r32.get(r02)).intValue());
        r02 = r02 + 1;
        goto L16
    L24:
        return;
    }

    public static void O(int r32, List r42, F r52, boolean r6) {
        if (r42 != null) goto L4;
        return;
    L4:
        if (r42.isEmpty() == true) goto L22;
        C0671l r53 = (C0671l) r52.f9167a;
        int r02 = 0;
        if (r6 == false) goto L16;
        r53.Q0(r32, 2);
        int r33 = 0;
        int r62 = 0;
    L9:
        if (r33 >= r42.size()) goto L11;
        ((Long) r42.get(r33)).getClass();
        Logger r12 = C0671l.j;
        r62 = r62 + 8;
        r33 = r33 + 1;
        goto L9
    L11:
        r53.S0(r62);
    L13:
        if (r02 >= r42.size()) goto L23;
        r53.L0(((Long) r42.get(r02)).longValue());
        r02 = r02 + 1;
        goto L13
    L23:
        return;
    L16:
        if (r02 >= r42.size()) goto L24;
        r53.K0(r32, ((Long) r42.get(r02)).longValue());
        r02 = r02 + 1;
        goto L16
    L24:
        return;
    }

    public static void P(int r32, List r42, F r52, boolean r6) {
        if (r42 != null) goto L4;
        return;
    L4:
        if (r42.isEmpty() == true) goto L22;
        C0671l r53 = (C0671l) r52.f9167a;
        int r02 = 0;
        if (r6 == false) goto L16;
        r53.Q0(r32, 2);
        int r33 = 0;
        int r62 = 0;
    L9:
        if (r33 >= r42.size()) goto L11;
        int r12 = ((Integer) r42.get(r33)).intValue();
        r62 = r62 + C0671l.y0((r12 >> 31) ^ (r12 << 1));
        r33 = r33 + 1;
        goto L9
    L11:
        r53.S0(r62);
    L13:
        if (r02 >= r42.size()) goto L23;
        int r34 = ((Integer) r42.get(r02)).intValue();
        r53.S0((r34 >> 31) ^ (r34 << 1));
        r02 = r02 + 1;
        goto L13
    L23:
        return;
    L16:
        if (r02 >= r42.size()) goto L24;
        int r63 = ((Integer) r42.get(r02)).intValue();
        r53.R0(r32, (r63 >> 31) ^ (r63 << 1));
        r02 = r02 + 1;
        goto L16
    L24:
        return;
    }

    public static void Q(int r7, List r8, F r9, boolean r10) {
        if (r8 != null) goto L4;
        return;
    L4:
        if (r8.isEmpty() == true) goto L22;
        C0671l r92 = (C0671l) r9.f9167a;
        int r22 = 0;
        if (r10 == false) goto L16;
        r92.Q0(r7, 2);
        int r72 = 0;
        int r102 = 0;
    L9:
        if (r72 >= r8.size()) goto L11;
        long r32 = ((Long) r8.get(r72)).longValue();
        r102 = r102 + C0671l.A0((r32 >> 63) ^ (r32 << 1));
        r72 = r72 + 1;
        goto L9
    L11:
        r92.S0(r102);
    L13:
        if (r22 >= r8.size()) goto L23;
        long r33 = ((Long) r8.get(r22)).longValue();
        r92.U0((r33 >> 63) ^ (r33 << 1));
        r22 = r22 + 1;
        goto L13
    L23:
        return;
    L16:
        if (r22 >= r8.size()) goto L24;
        long r34 = ((Long) r8.get(r22)).longValue();
        r92.T0(r7, (r34 >> 63) ^ (r34 << 1));
        r22 = r22 + 1;
        goto L16
    L24:
        return;
    }

    public static void R(int r32, List r42, F r52) {
        if (r42 != null) goto L4;
        return;
    L4:
        if (r42.isEmpty() == true) goto L11;
        r52.getClass();
        int r02 = 0;
    L7:
        if (r02 >= r42.size()) goto L12;
        String r12 = (String) r42.get(r02);
        ((C0671l) r52.f9167a).O0(r32, r12);
        r02 = r02 + 1;
        goto L7
    L12:
        return;
    }

    public static void S(int r22, List r32, F r42, boolean r52) {
        if (r32 != null) goto L4;
        return;
    L4:
        if (r32.isEmpty() == true) goto L22;
        C0671l r43 = (C0671l) r42.f9167a;
        int r02 = 0;
        if (r52 == false) goto L16;
        r43.Q0(r22, 2);
        int r23 = 0;
        int r53 = 0;
    L9:
        if (r23 >= r32.size()) goto L11;
        r53 = r53 + C0671l.y0(((Integer) r32.get(r23)).intValue());
        r23 = r23 + 1;
        goto L9
    L11:
        r43.S0(r53);
    L13:
        if (r02 >= r32.size()) goto L23;
        r43.S0(((Integer) r32.get(r02)).intValue());
        r02 = r02 + 1;
        goto L13
    L23:
        return;
    L16:
        if (r02 >= r32.size()) goto L24;
        r43.R0(r22, ((Integer) r32.get(r02)).intValue());
        r02 = r02 + 1;
        goto L16
    L24:
        return;
    }

    public static void T(int r32, List r42, F r52, boolean r6) {
        if (r42 != null) goto L4;
        return;
    L4:
        if (r42.isEmpty() == true) goto L22;
        C0671l r53 = (C0671l) r52.f9167a;
        int r02 = 0;
        if (r6 == false) goto L16;
        r53.Q0(r32, 2);
        int r33 = 0;
        int r62 = 0;
    L9:
        if (r33 >= r42.size()) goto L11;
        r62 = r62 + C0671l.A0(((Long) r42.get(r33)).longValue());
        r33 = r33 + 1;
        goto L9
    L11:
        r53.S0(r62);
    L13:
        if (r02 >= r42.size()) goto L23;
        r53.U0(((Long) r42.get(r02)).longValue());
        r02 = r02 + 1;
        goto L13
    L23:
        return;
    L16:
        if (r02 >= r42.size()) goto L24;
        r53.T0(r32, ((Long) r42.get(r02)).longValue());
        r02 = r02 + 1;
        goto L16
    L24:
        return;
    }

    public static int a(int r02, List r12) {
        int r13 = r12.size();
        if (r13 != 0) goto L7;
        return 0;
    L7:
        return C0671l.g0(r02) * r13;
    }

    public static int b(List r02) {
        return r02.size();
    }

    public static int c(int r32, List r42) {
        int r02 = r42.size();
        int r12 = 0;
        if (r02 != 0) goto L5;
        return 0;
    L5:
        int r33 = C0671l.w0(r32) * r02;
    L7:
        if (r12 >= r42.size()) goto L9;
        int r03 = ((C0666g) r42.get(r12)).size();
        r33 = r33 + (C0671l.y0(r03) + r03);
        r12 = r12 + 1;
        goto L7
    L9:
        return r33;
    }

    public static int d(int r12, List r22) {
        int r02 = r22.size();
        if (r02 != 0) goto L6;
        return 0;
    L6:
        int r23 = e(r22);
        return (C0671l.w0(r12) * r02) + r23;
    }

    public static int e(List r52) {
        int r02 = r52.size();
        int r12 = 0;
        if (r02 != 0) goto L5;
        return 0;
    L5:
        int r22 = 0;
    L6:
        if (r12 >= r02) goto L8;
        r22 = r22 + C0671l.A0(((Integer) r52.get(r12)).intValue());
        r12 = r12 + 1;
        goto L6
    L8:
        return r22;
    }

    public static int f(int r02, List r12) {
        int r13 = r12.size();
        if (r13 != 0) goto L7;
        return 0;
    L7:
        return C0671l.k0(r02) * r13;
    }

    public static int g(List r02) {
        return r02.size() * 4;
    }

    public static int h(int r02, List r12) {
        int r13 = r12.size();
        if (r13 != 0) goto L7;
        return 0;
    L7:
        return C0671l.l0(r02) * r13;
    }

    public static int i(List r02) {
        return r02.size() * 8;
    }

    public static int j(int r42, List r52, X r6) {
        int r02 = r52.size();
        int r12 = 0;
        if (r02 != 0) goto L5;
        return 0;
    L5:
        int r22 = 0;
    L6:
        if (r12 >= r02) goto L8;
        r22 = r22 + C0671l.n0(r42, (AbstractC0660a) r52.get(r12), r6);
        r12 = r12 + 1;
        goto L6
    L8:
        return r22;
    }

    public static int k(int r12, List r22) {
        int r02 = r22.size();
        if (r02 != 0) goto L6;
        return 0;
    L6:
        int r23 = l(r22);
        return (C0671l.w0(r12) * r02) + r23;
    }

    public static int l(List r52) {
        int r02 = r52.size();
        int r12 = 0;
        if (r02 != 0) goto L5;
        return 0;
    L5:
        int r22 = 0;
    L6:
        if (r12 >= r02) goto L8;
        r22 = r22 + C0671l.A0(((Integer) r52.get(r12)).intValue());
        r12 = r12 + 1;
        goto L6
    L8:
        return r22;
    }

    public static int m(int r12, List r22) {
        if (r22.size() != 0) goto L6;
        return 0;
    L6:
        int r02 = n(r22);
        int r23 = r22.size();
        return (C0671l.w0(r12) * r23) + r02;
    }

    public static int n(List r52) {
        int r02 = r52.size();
        int r12 = 0;
        if (r02 != 0) goto L5;
        return 0;
    L5:
        int r22 = 0;
    L6:
        if (r12 >= r02) goto L8;
        r22 = r22 + C0671l.A0(((Long) r52.get(r12)).longValue());
        r12 = r12 + 1;
        goto L6
    L8:
        return r22;
    }

    public static int o(int r02, Object r12, X r22) {
        int r03 = C0671l.w0(r02);
        int r13 = ((AbstractC0660a) r12).a(r22);
        return (C0671l.y0(r13) + r13) + r03;
    }

    public static int p(int r42, List r52, X r6) {
        int r02 = r52.size();
        int r12 = 0;
        if (r02 != 0) goto L5;
        return 0;
    L5:
        int r43 = C0671l.w0(r42) * r02;
    L6:
        if (r12 >= r02) goto L8;
        int r22 = ((AbstractC0660a) r52.get(r12)).a(r6);
        r43 = r43 + (C0671l.y0(r22) + r22);
        r12 = r12 + 1;
        goto L6
    L8:
        return r43;
    }

    public static int q(int r12, List r22) {
        int r02 = r22.size();
        if (r02 != 0) goto L6;
        return 0;
    L6:
        int r23 = r(r22);
        return (C0671l.w0(r12) * r02) + r23;
    }

    public static int r(List r52) {
        int r02 = r52.size();
        int r12 = 0;
        if (r02 != 0) goto L5;
        return 0;
    L5:
        int r22 = 0;
    L6:
        if (r12 >= r02) goto L8;
        int r32 = ((Integer) r52.get(r12)).intValue();
        r22 = r22 + C0671l.y0((r32 >> 31) ^ (r32 << 1));
        r12 = r12 + 1;
        goto L6
    L8:
        return r22;
    }

    public static int s(int r12, List r22) {
        int r02 = r22.size();
        if (r02 != 0) goto L6;
        return 0;
    L6:
        int r23 = t(r22);
        return (C0671l.w0(r12) * r02) + r23;
    }

    public static int t(List r8) {
        int r02 = r8.size();
        int r12 = 0;
        if (r02 != 0) goto L5;
        return 0;
    L5:
        int r22 = 0;
    L6:
        if (r12 >= r02) goto L8;
        long r32 = ((Long) r8.get(r12)).longValue();
        r22 = r22 + C0671l.A0((r32 >> 63) ^ (r32 << 1));
        r12 = r12 + 1;
        goto L6
    L8:
        return r22;
    }

    public static int u(int r42, List r52) {
        int r02 = r52.size();
        int r12 = 0;
        if (r02 != 0) goto L5;
        return 0;
    L5:
        int r43 = C0671l.w0(r42) * r02;
    L6:
        if (r12 >= r02) goto L12;
        Object r22 = r52.get(r12);
        if ((r22 instanceof C0666g) == false) goto L10;
        int r23 = ((C0666g) r22).size();
        r43 = (C0671l.y0(r23) + r23) + r43;
    L11:
        r12 = r12 + 1;
        goto L6
    L10:
        r43 = C0671l.v0((String) r22) + r43;
        goto L11
    L12:
        return r43;
    }

    public static int v(int r12, List r22) {
        int r02 = r22.size();
        if (r02 != 0) goto L6;
        return 0;
    L6:
        int r23 = w(r22);
        return (C0671l.w0(r12) * r02) + r23;
    }

    public static int w(List r42) {
        int r02 = r42.size();
        int r12 = 0;
        if (r02 != 0) goto L5;
        return 0;
    L5:
        int r22 = 0;
    L6:
        if (r12 >= r02) goto L8;
        r22 = r22 + C0671l.y0(((Integer) r42.get(r12)).intValue());
        r12 = r12 + 1;
        goto L6
    L8:
        return r22;
    }

    public static int x(int r12, List r22) {
        int r02 = r22.size();
        if (r02 != 0) goto L6;
        return 0;
    L6:
        int r23 = y(r22);
        return (C0671l.w0(r12) * r02) + r23;
    }

    public static int y(List r52) {
        int r02 = r52.size();
        int r12 = 0;
        if (r02 != 0) goto L5;
        return 0;
    L5:
        int r22 = 0;
    L6:
        if (r12 >= r02) goto L8;
        r22 = r22 + C0671l.A0(((Long) r52.get(r12)).longValue());
        r12 = r12 + 1;
        goto L6
    L8:
        return r22;
    }

    public static Object z(Object r02, int r12, InterfaceC0681w r22, Object r32, f0 r42) {
        return r32;
    }
}
