package com.google.protobuf;

import java.util.Arrays;
import java.util.List;
import java.util.logging.Logger;

/* renamed from: com.google.protobuf.t0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0929t0 {

    /* renamed from: a, reason: collision with root package name */
    public static final Class f10879a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final D0 f10880b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final D0 f10881c = null;

    static {
        D0 r02 = null;
        Class<?> r12 = Class.forName("com.google.protobuf.GeneratedMessageV3");     // Catch: Throwable -> L5
    L6:
        f10879a = r12;
        Class<?> r13 = Class.forName("com.google.protobuf.UnknownFieldSetSchema");     // Catch: Throwable -> L9
    L10:
        if (r13 != null) goto L20;
    L15:
        f10880b = r02;
        f10881c = new D0();
        return;
    L20:
        r02 = (D0) r13.getConstructor(new Class[0]).newInstance(new Object[0]);     // Catch: Throwable -> L17
    L9:
        r13 = null;
    L5:
        r12 = null;
        goto L6
    }

    public static void A(D0 r6, Object r7, Object r8) {
        r6.getClass();
        D r72 = (D) r7;
        C0 r62 = r72.unknownFields;
        C0 r82 = ((D) r8).unknownFields;
        C0 r02 = C0.f10710f;
        if (r02.equals(r82) == false) goto L6;
    L14:
        r72.unknownFields = r62;
        return;
    L6:
        if (r02.equals(r62) == false) goto L8;
        int r03 = r62.f10711a + r82.f10711a;
        int[] r12 = Arrays.copyOf(r62.f10712b, r03);
        System.arraycopy(r82.f10712b, 0, r12, r62.f10711a, r82.f10711a);
        Object[] r32 = Arrays.copyOf(r62.f10713c, r03);
        System.arraycopy(r82.f10713c, 0, r32, r62.f10711a, r82.f10711a);
        r62 = new C0(r03, r12, r32, true);
        goto L14
    L8:
        r62.getClass();
        if (r82.equals(r02) == true) goto L14;
        if (r62.f10715e == false) goto L17;
        int r04 = r62.f10711a + r82.f10711a;
        r62.a(r04);
        System.arraycopy(r82.f10712b, 0, r62.f10712b, r62.f10711a, r82.f10711a);
        System.arraycopy(r82.f10713c, 0, r62.f10713c, r62.f10711a, r82.f10711a);
        r62.f10711a = r04;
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

    public static void C(int r22, List r32, X r42, boolean r52) {
        if (r32 != null) goto L4;
        return;
    L4:
        if (r32.isEmpty() == true) goto L22;
        r r43 = (r) r42.f10781a;
        int r02 = 0;
        if (r52 == false) goto L16;
        r43.K0(r22, 2);
        int r23 = 0;
        int r53 = 0;
    L9:
        if (r23 >= r32.size()) goto L11;
        ((Boolean) r32.get(r23)).getClass();
        Logger r12 = r.f10869d;
        r53 = r53 + 1;
        r23 = r23 + 1;
        goto L9
    L11:
        r43.M0(r53);
    L13:
        if (r02 >= r32.size()) goto L23;
        r43.v0(((Boolean) r32.get(r02)).booleanValue() ? 1 : 0);
        r02 = r02 + 1;
        goto L13
    L23:
        return;
    L16:
        if (r02 >= r32.size()) goto L24;
        r43.w0(r22, ((Boolean) r32.get(r02)).booleanValue());
        r02 = r02 + 1;
        goto L16
    L24:
        return;
    }

    public static void D(int r32, List r42, X r52) {
        if (r42 != null) goto L4;
        return;
    L4:
        if (r42.isEmpty() == true) goto L11;
        r52.getClass();
        int r02 = 0;
    L7:
        if (r02 >= r42.size()) goto L12;
        AbstractC0911k r12 = (AbstractC0911k) r42.get(r02);
        ((r) r52.f10781a).y0(r32, r12);
        r02 = r02 + 1;
        goto L7
    L12:
        return;
    }

    public static void E(int r32, List r42, X r52, boolean r6) {
        if (r42 != null) goto L4;
        return;
    L4:
        if (r42.isEmpty() == true) goto L22;
        r r53 = (r) r52.f10781a;
        int r02 = 0;
        if (r6 == false) goto L16;
        r53.K0(r32, 2);
        int r33 = 0;
        int r62 = 0;
    L9:
        if (r33 >= r42.size()) goto L11;
        ((Double) r42.get(r33)).getClass();
        Logger r12 = r.f10869d;
        r62 = r62 + 8;
        r33 = r33 + 1;
        goto L9
    L11:
        r53.M0(r62);
    L13:
        if (r02 >= r42.size()) goto L23;
        r53.D0(Double.doubleToRawLongBits(((Double) r42.get(r02)).doubleValue()));
        r02 = r02 + 1;
        goto L13
    L23:
        return;
    L16:
        if (r02 >= r42.size()) goto L24;
        double r13 = ((Double) r42.get(r02)).doubleValue();
        r53.getClass();
        r53.C0(r32, Double.doubleToRawLongBits(r13));
        r02 = r02 + 1;
        goto L16
    L24:
        return;
    }

    public static void F(int r22, List r32, X r42, boolean r52) {
        if (r32 != null) goto L4;
        return;
    L4:
        if (r32.isEmpty() == true) goto L22;
        r r43 = (r) r42.f10781a;
        int r02 = 0;
        if (r52 == false) goto L16;
        r43.K0(r22, 2);
        int r23 = 0;
        int r53 = 0;
    L9:
        if (r23 >= r32.size()) goto L11;
        r53 = r53 + r.h0(((Integer) r32.get(r23)).intValue());
        r23 = r23 + 1;
        goto L9
    L11:
        r43.M0(r53);
    L13:
        if (r02 >= r32.size()) goto L23;
        r43.F0(((Integer) r32.get(r02)).intValue());
        r02 = r02 + 1;
        goto L13
    L23:
        return;
    L16:
        if (r02 >= r32.size()) goto L24;
        r43.E0(r22, ((Integer) r32.get(r02)).intValue());
        r02 = r02 + 1;
        goto L16
    L24:
        return;
    }

    public static void G(int r22, List r32, X r42, boolean r52) {
        if (r32 != null) goto L4;
        return;
    L4:
        if (r32.isEmpty() == true) goto L22;
        r r43 = (r) r42.f10781a;
        int r02 = 0;
        if (r52 == false) goto L16;
        r43.K0(r22, 2);
        int r23 = 0;
        int r53 = 0;
    L9:
        if (r23 >= r32.size()) goto L11;
        ((Integer) r32.get(r23)).getClass();
        Logger r12 = r.f10869d;
        r53 = r53 + 4;
        r23 = r23 + 1;
        goto L9
    L11:
        r43.M0(r53);
    L13:
        if (r02 >= r32.size()) goto L23;
        r43.B0(((Integer) r32.get(r02)).intValue());
        r02 = r02 + 1;
        goto L13
    L23:
        return;
    L16:
        if (r02 >= r32.size()) goto L24;
        r43.A0(r22, ((Integer) r32.get(r02)).intValue());
        r02 = r02 + 1;
        goto L16
    L24:
        return;
    }

    public static void H(int r32, List r42, X r52, boolean r6) {
        if (r42 != null) goto L4;
        return;
    L4:
        if (r42.isEmpty() == true) goto L22;
        r r53 = (r) r52.f10781a;
        int r02 = 0;
        if (r6 == false) goto L16;
        r53.K0(r32, 2);
        int r33 = 0;
        int r62 = 0;
    L9:
        if (r33 >= r42.size()) goto L11;
        ((Long) r42.get(r33)).getClass();
        Logger r12 = r.f10869d;
        r62 = r62 + 8;
        r33 = r33 + 1;
        goto L9
    L11:
        r53.M0(r62);
    L13:
        if (r02 >= r42.size()) goto L23;
        r53.D0(((Long) r42.get(r02)).longValue());
        r02 = r02 + 1;
        goto L13
    L23:
        return;
    L16:
        if (r02 >= r42.size()) goto L24;
        r53.C0(r32, ((Long) r42.get(r02)).longValue());
        r02 = r02 + 1;
        goto L16
    L24:
        return;
    }

    public static void I(int r22, List r32, X r42, boolean r52) {
        if (r32 != null) goto L4;
        return;
    L4:
        if (r32.isEmpty() == true) goto L22;
        r r43 = (r) r42.f10781a;
        int r02 = 0;
        if (r52 == false) goto L16;
        r43.K0(r22, 2);
        int r23 = 0;
        int r53 = 0;
    L9:
        if (r23 >= r32.size()) goto L11;
        ((Float) r32.get(r23)).getClass();
        Logger r12 = r.f10869d;
        r53 = r53 + 4;
        r23 = r23 + 1;
        goto L9
    L11:
        r43.M0(r53);
    L13:
        if (r02 >= r32.size()) goto L23;
        r43.B0(Float.floatToRawIntBits(((Float) r32.get(r02)).floatValue()));
        r02 = r02 + 1;
        goto L13
    L23:
        return;
    L16:
        if (r02 >= r32.size()) goto L24;
        float r54 = ((Float) r32.get(r02)).floatValue();
        r43.getClass();
        r43.A0(r22, Float.floatToRawIntBits(r54));
        r02 = r02 + 1;
        goto L16
    L24:
        return;
    }

    public static void J(int r22, List r32, X r42, InterfaceC0927s0 r52) {
        if (r32 != null) goto L4;
        return;
    L4:
        if (r32.isEmpty() == true) goto L11;
        r42.getClass();
        int r02 = 0;
    L7:
        if (r02 >= r32.size()) goto L12;
        r42.i(r22, r32.get(r02), r52);
        r02 = r02 + 1;
        goto L7
    L12:
        return;
    }

    public static void K(int r22, List r32, X r42, boolean r52) {
        if (r32 != null) goto L4;
        return;
    L4:
        if (r32.isEmpty() == true) goto L22;
        r r43 = (r) r42.f10781a;
        int r02 = 0;
        if (r52 == false) goto L16;
        r43.K0(r22, 2);
        int r23 = 0;
        int r53 = 0;
    L9:
        if (r23 >= r32.size()) goto L11;
        r53 = r53 + r.h0(((Integer) r32.get(r23)).intValue());
        r23 = r23 + 1;
        goto L9
    L11:
        r43.M0(r53);
    L13:
        if (r02 >= r32.size()) goto L23;
        r43.F0(((Integer) r32.get(r02)).intValue());
        r02 = r02 + 1;
        goto L13
    L23:
        return;
    L16:
        if (r02 >= r32.size()) goto L24;
        r43.E0(r22, ((Integer) r32.get(r02)).intValue());
        r02 = r02 + 1;
        goto L16
    L24:
        return;
    }

    public static void L(int r32, List r42, X r52, boolean r6) {
        if (r42 != null) goto L4;
        return;
    L4:
        if (r42.isEmpty() == true) goto L22;
        r r53 = (r) r52.f10781a;
        int r02 = 0;
        if (r6 == false) goto L16;
        r53.K0(r32, 2);
        int r33 = 0;
        int r62 = 0;
    L9:
        if (r33 >= r42.size()) goto L11;
        r62 = r62 + r.t0(((Long) r42.get(r33)).longValue());
        r33 = r33 + 1;
        goto L9
    L11:
        r53.M0(r62);
    L13:
        if (r02 >= r42.size()) goto L23;
        r53.O0(((Long) r42.get(r02)).longValue());
        r02 = r02 + 1;
        goto L13
    L23:
        return;
    L16:
        if (r02 >= r42.size()) goto L24;
        r53.N0(r32, ((Long) r42.get(r02)).longValue());
        r02 = r02 + 1;
        goto L16
    L24:
        return;
    }

    public static void M(int r22, List r32, X r42, InterfaceC0927s0 r52) {
        if (r32 != null) goto L4;
        return;
    L4:
        if (r32.isEmpty() == true) goto L11;
        r42.getClass();
        int r02 = 0;
    L7:
        if (r02 >= r32.size()) goto L12;
        r42.l(r22, r32.get(r02), r52);
        r02 = r02 + 1;
        goto L7
    L12:
        return;
    }

    public static void N(int r22, List r32, X r42, boolean r52) {
        if (r32 != null) goto L4;
        return;
    L4:
        if (r32.isEmpty() == true) goto L22;
        r r43 = (r) r42.f10781a;
        int r02 = 0;
        if (r52 == false) goto L16;
        r43.K0(r22, 2);
        int r23 = 0;
        int r53 = 0;
    L9:
        if (r23 >= r32.size()) goto L11;
        ((Integer) r32.get(r23)).getClass();
        Logger r12 = r.f10869d;
        r53 = r53 + 4;
        r23 = r23 + 1;
        goto L9
    L11:
        r43.M0(r53);
    L13:
        if (r02 >= r32.size()) goto L23;
        r43.B0(((Integer) r32.get(r02)).intValue());
        r02 = r02 + 1;
        goto L13
    L23:
        return;
    L16:
        if (r02 >= r32.size()) goto L24;
        r43.A0(r22, ((Integer) r32.get(r02)).intValue());
        r02 = r02 + 1;
        goto L16
    L24:
        return;
    }

    public static void O(int r32, List r42, X r52, boolean r6) {
        if (r42 != null) goto L4;
        return;
    L4:
        if (r42.isEmpty() == true) goto L22;
        r r53 = (r) r52.f10781a;
        int r02 = 0;
        if (r6 == false) goto L16;
        r53.K0(r32, 2);
        int r33 = 0;
        int r62 = 0;
    L9:
        if (r33 >= r42.size()) goto L11;
        ((Long) r42.get(r33)).getClass();
        Logger r12 = r.f10869d;
        r62 = r62 + 8;
        r33 = r33 + 1;
        goto L9
    L11:
        r53.M0(r62);
    L13:
        if (r02 >= r42.size()) goto L23;
        r53.D0(((Long) r42.get(r02)).longValue());
        r02 = r02 + 1;
        goto L13
    L23:
        return;
    L16:
        if (r02 >= r42.size()) goto L24;
        r53.C0(r32, ((Long) r42.get(r02)).longValue());
        r02 = r02 + 1;
        goto L16
    L24:
        return;
    }

    public static void P(int r32, List r42, X r52, boolean r6) {
        if (r42 != null) goto L4;
        return;
    L4:
        if (r42.isEmpty() == true) goto L22;
        r r53 = (r) r52.f10781a;
        int r02 = 0;
        if (r6 == false) goto L16;
        r53.K0(r32, 2);
        int r33 = 0;
        int r62 = 0;
    L9:
        if (r33 >= r42.size()) goto L11;
        int r12 = ((Integer) r42.get(r33)).intValue();
        r62 = r62 + r.r0((r12 >> 31) ^ (r12 << 1));
        r33 = r33 + 1;
        goto L9
    L11:
        r53.M0(r62);
    L13:
        if (r02 >= r42.size()) goto L23;
        int r34 = ((Integer) r42.get(r02)).intValue();
        r53.M0((r34 >> 31) ^ (r34 << 1));
        r02 = r02 + 1;
        goto L13
    L23:
        return;
    L16:
        if (r02 >= r42.size()) goto L24;
        int r63 = ((Integer) r42.get(r02)).intValue();
        r53.L0(r32, (r63 >> 31) ^ (r63 << 1));
        r02 = r02 + 1;
        goto L16
    L24:
        return;
    }

    public static void Q(int r7, List r8, X r9, boolean r10) {
        if (r8 != null) goto L4;
        return;
    L4:
        if (r8.isEmpty() == true) goto L22;
        r r92 = (r) r9.f10781a;
        int r22 = 0;
        if (r10 == false) goto L16;
        r92.K0(r7, 2);
        int r72 = 0;
        int r102 = 0;
    L9:
        if (r72 >= r8.size()) goto L11;
        long r32 = ((Long) r8.get(r72)).longValue();
        r102 = r102 + r.t0((r32 >> 63) ^ (r32 << 1));
        r72 = r72 + 1;
        goto L9
    L11:
        r92.M0(r102);
    L13:
        if (r22 >= r8.size()) goto L23;
        long r33 = ((Long) r8.get(r22)).longValue();
        r92.O0((r33 >> 63) ^ (r33 << 1));
        r22 = r22 + 1;
        goto L13
    L23:
        return;
    L16:
        if (r22 >= r8.size()) goto L24;
        long r34 = ((Long) r8.get(r22)).longValue();
        r92.N0(r7, (r34 >> 63) ^ (r34 << 1));
        r22 = r22 + 1;
        goto L16
    L24:
        return;
    }

    public static void R(int r42, List r52, X r6) {
        if (r52 != null) goto L4;
        return;
    L4:
        if (r52.isEmpty() == true) goto L23;
        r6.getClass();
        boolean r02 = r52 instanceof Q;
        r r62 = (r) r6.f10781a;
        int r12 = 0;
        if (r02 == false) goto L16;
        Q r03 = (Q) r52;
    L9:
        if (r12 >= r52.size()) goto L24;
        Object r22 = r03.j(r12);
        if ((r22 instanceof String) == false) goto L13;
        r62.I0(r42, (String) r22);
    L14:
        r12 = r12 + 1;
        goto L9
    L13:
        r62.y0(r42, (AbstractC0911k) r22);
        goto L14
    L24:
        return;
    L16:
        if (r12 >= r52.size()) goto L25;
        r62.I0(r42, (String) r52.get(r12));
        r12 = r12 + 1;
        goto L16
    L25:
        return;
    }

    public static void S(int r22, List r32, X r42, boolean r52) {
        if (r32 != null) goto L4;
        return;
    L4:
        if (r32.isEmpty() == true) goto L22;
        r r43 = (r) r42.f10781a;
        int r02 = 0;
        if (r52 == false) goto L16;
        r43.K0(r22, 2);
        int r23 = 0;
        int r53 = 0;
    L9:
        if (r23 >= r32.size()) goto L11;
        r53 = r53 + r.r0(((Integer) r32.get(r23)).intValue());
        r23 = r23 + 1;
        goto L9
    L11:
        r43.M0(r53);
    L13:
        if (r02 >= r32.size()) goto L23;
        r43.M0(((Integer) r32.get(r02)).intValue());
        r02 = r02 + 1;
        goto L13
    L23:
        return;
    L16:
        if (r02 >= r32.size()) goto L24;
        r43.L0(r22, ((Integer) r32.get(r02)).intValue());
        r02 = r02 + 1;
        goto L16
    L24:
        return;
    }

    public static void T(int r32, List r42, X r52, boolean r6) {
        if (r42 != null) goto L4;
        return;
    L4:
        if (r42.isEmpty() == true) goto L22;
        r r53 = (r) r52.f10781a;
        int r02 = 0;
        if (r6 == false) goto L16;
        r53.K0(r32, 2);
        int r33 = 0;
        int r62 = 0;
    L9:
        if (r33 >= r42.size()) goto L11;
        r62 = r62 + r.t0(((Long) r42.get(r33)).longValue());
        r33 = r33 + 1;
        goto L9
    L11:
        r53.M0(r62);
    L13:
        if (r02 >= r42.size()) goto L23;
        r53.O0(((Long) r42.get(r02)).longValue());
        r02 = r02 + 1;
        goto L13
    L23:
        return;
    L16:
        if (r02 >= r42.size()) goto L24;
        r53.N0(r32, ((Long) r42.get(r02)).longValue());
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
        return r.X(r02) * r13;
    }

    public static int b(List r02) {
        return r02.size();
    }

    public static int c(int r22, List r32) {
        int r02 = r32.size();
        int r12 = 0;
        if (r02 != 0) goto L5;
        return 0;
    L5:
        int r23 = r.p0(r22) * r02;
    L7:
        if (r12 >= r32.size()) goto L9;
        r23 = r23 + r.Z((AbstractC0911k) r32.get(r12));
        r12 = r12 + 1;
        goto L7
    L9:
        return r23;
    }

    public static int d(int r12, List r22) {
        int r02 = r22.size();
        if (r02 != 0) goto L6;
        return 0;
    L6:
        int r23 = e(r22);
        return (r.p0(r12) * r02) + r23;
    }

    public static int e(List r42) {
        int r02 = r42.size();
        int r12 = 0;
        if (r02 != 0) goto L6;
        return 0;
    L6:
        if ((r42 instanceof G) == false) goto L10;
        G r43 = (G) r42;
        int r22 = 0;
    L8:
        if (r12 >= r02) goto L13;
        r43.e(r12);
        r22 = r22 + r.h0(r43.f10719b[r12]);
        r12 = r12 + 1;
    L13:
        return r22;
    L10:
        r22 = 0;
    L11:
        if (r12 >= r02) goto L13;
        r22 = r22 + r.h0(((Integer) r42.get(r12)).intValue());
        r12 = r12 + 1;
        goto L11
    }

    public static int f(int r02, List r12) {
        int r13 = r12.size();
        if (r13 != 0) goto L7;
        return 0;
    L7:
        return r.c0(r02) * r13;
    }

    public static int g(List r02) {
        return r02.size() * 4;
    }

    public static int h(int r02, List r12) {
        int r13 = r12.size();
        if (r13 != 0) goto L7;
        return 0;
    L7:
        return r.d0(r02) * r13;
    }

    public static int i(List r02) {
        return r02.size() * 8;
    }

    public static int j(int r42, List r52, InterfaceC0927s0 r6) {
        int r02 = r52.size();
        int r12 = 0;
        if (r02 != 0) goto L5;
        return 0;
    L5:
        int r22 = 0;
    L6:
        if (r12 >= r02) goto L8;
        r22 = r22 + r.f0(r42, (AbstractC0891a) r52.get(r12), r6);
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
        return (r.p0(r12) * r02) + r23;
    }

    public static int l(List r42) {
        int r02 = r42.size();
        int r12 = 0;
        if (r02 != 0) goto L6;
        return 0;
    L6:
        if ((r42 instanceof G) == false) goto L10;
        G r43 = (G) r42;
        int r22 = 0;
    L8:
        if (r12 >= r02) goto L13;
        r43.e(r12);
        r22 = r22 + r.h0(r43.f10719b[r12]);
        r12 = r12 + 1;
    L13:
        return r22;
    L10:
        r22 = 0;
    L11:
        if (r12 >= r02) goto L13;
        r22 = r22 + r.h0(((Integer) r42.get(r12)).intValue());
        r12 = r12 + 1;
        goto L11
    }

    public static int m(int r12, List r22) {
        if (r22.size() != 0) goto L6;
        return 0;
    L6:
        int r02 = n(r22);
        int r23 = r22.size();
        return (r.p0(r12) * r23) + r02;
    }

    public static int n(List r52) {
        int r02 = r52.size();
        int r12 = 0;
        if (r02 != 0) goto L6;
        return 0;
    L6:
        if ((r52 instanceof V) == false) goto L12;
        V r53 = (V) r52;
        if (r02 <= 0) goto L18;
        r53.e(0);
        throw null;
    L18:
        return 0;
    L12:
        int r22 = 0;
    L13:
        if (r12 >= r02) goto L16;
        r22 = r22 + r.t0(((Long) r52.get(r12)).longValue());
        r12 = r12 + 1;
        goto L13
    L16:
        return r22;
    }

    public static int o(int r02, Object r12, InterfaceC0927s0 r22) {
        int r03 = r.p0(r02);
        int r13 = ((AbstractC0891a) r12).c(r22);
        return (r.r0(r13) + r13) + r03;
    }

    public static int p(int r42, List r52, InterfaceC0927s0 r6) {
        int r02 = r52.size();
        int r12 = 0;
        if (r02 != 0) goto L5;
        return 0;
    L5:
        int r43 = r.p0(r42) * r02;
    L6:
        if (r12 >= r02) goto L8;
        int r22 = ((AbstractC0891a) r52.get(r12)).c(r6);
        r43 = r43 + (r.r0(r22) + r22);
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
        return (r.p0(r12) * r02) + r23;
    }

    public static int r(List r52) {
        int r02 = r52.size();
        int r12 = 0;
        if (r02 != 0) goto L6;
        return 0;
    L6:
        if ((r52 instanceof G) == false) goto L10;
        G r53 = (G) r52;
        int r22 = 0;
    L8:
        if (r12 >= r02) goto L13;
        r53.e(r12);
        int r32 = r53.f10719b[r12];
        r22 = r22 + r.r0((r32 >> 31) ^ (r32 << 1));
        r12 = r12 + 1;
    L13:
        return r22;
    L10:
        r22 = 0;
    L11:
        if (r12 >= r02) goto L13;
        int r33 = ((Integer) r52.get(r12)).intValue();
        r22 = r22 + r.r0((r33 >> 31) ^ (r33 << 1));
        r12 = r12 + 1;
        goto L11
    }

    public static int s(int r12, List r22) {
        int r02 = r22.size();
        if (r02 != 0) goto L6;
        return 0;
    L6:
        int r23 = t(r22);
        return (r.p0(r12) * r02) + r23;
    }

    public static int t(List r9) {
        int r02 = r9.size();
        int r12 = 0;
        if (r02 != 0) goto L6;
        return 0;
    L6:
        if ((r9 instanceof V) == false) goto L12;
        V r92 = (V) r9;
        if (r02 <= 0) goto L18;
        r92.e(0);
        throw null;
    L18:
        return 0;
    L12:
        int r22 = 0;
    L13:
        if (r12 >= r02) goto L16;
        long r52 = ((Long) r9.get(r12)).longValue();
        r22 = r22 + r.t0((r52 >> 63) ^ (r52 << 1));
        r12 = r12 + 1;
        goto L13
    L16:
        return r22;
    }

    public static int u(int r42, List r52) {
        int r02 = r52.size();
        int r12 = 0;
        if (r02 != 0) goto L5;
        return 0;
    L5:
        int r43 = r.p0(r42) * r02;
        if ((r52 instanceof Q) == false) goto L15;
        Q r53 = (Q) r52;
    L8:
        if (r12 >= r02) goto L22;
        Object r22 = r53.j(r12);
        if ((r22 instanceof AbstractC0911k) == false) goto L13;
        int r23 = r.Z((AbstractC0911k) r22);
    L12:
        r43 = r23 + r43;
        r12 = r12 + 1;
        goto L8
    L13:
        r23 = r.o0((String) r22);
    L22:
        return r43;
    L15:
        if (r12 >= r02) goto L22;
        Object r24 = r52.get(r12);
        if ((r24 instanceof AbstractC0911k) == false) goto L20;
        int r25 = r.Z((AbstractC0911k) r24);
    L19:
        r43 = r25 + r43;
        r12 = r12 + 1;
        goto L15
    L20:
        r25 = r.o0((String) r24);
        goto L19
    }

    public static int v(int r12, List r22) {
        int r02 = r22.size();
        if (r02 != 0) goto L6;
        return 0;
    L6:
        int r23 = w(r22);
        return (r.p0(r12) * r02) + r23;
    }

    public static int w(List r42) {
        int r02 = r42.size();
        int r12 = 0;
        if (r02 != 0) goto L6;
        return 0;
    L6:
        if ((r42 instanceof G) == false) goto L10;
        G r43 = (G) r42;
        int r22 = 0;
    L8:
        if (r12 >= r02) goto L13;
        r43.e(r12);
        r22 = r22 + r.r0(r43.f10719b[r12]);
        r12 = r12 + 1;
    L13:
        return r22;
    L10:
        r22 = 0;
    L11:
        if (r12 >= r02) goto L13;
        r22 = r22 + r.r0(((Integer) r42.get(r12)).intValue());
        r12 = r12 + 1;
        goto L11
    }

    public static int x(int r12, List r22) {
        int r02 = r22.size();
        if (r02 != 0) goto L6;
        return 0;
    L6:
        int r23 = y(r22);
        return (r.p0(r12) * r02) + r23;
    }

    public static int y(List r52) {
        int r02 = r52.size();
        int r12 = 0;
        if (r02 != 0) goto L6;
        return 0;
    L6:
        if ((r52 instanceof V) == false) goto L12;
        V r53 = (V) r52;
        if (r02 <= 0) goto L18;
        r53.e(0);
        throw null;
    L18:
        return 0;
    L12:
        int r22 = 0;
    L13:
        if (r12 >= r02) goto L16;
        r22 = r22 + r.t0(((Long) r52.get(r12)).longValue());
        r12 = r12 + 1;
        goto L13
    L16:
        return r22;
    }

    public static Object z(Object r02, int r12, List r22, Object r32, D0 r42) {
        return r32;
    }
}
