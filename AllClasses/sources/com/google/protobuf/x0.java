package com.google.protobuf;

import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public abstract class x0 {

    /* renamed from: a, reason: collision with root package name */
    public static final v0 f10896a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final w0 f10897b = null;

    static {
        f10896a = new v0();
        f10897b = new w0();
    }

    public static int A(int r22, byte[] r32, int r42, int r52, J r6, A.G r7) {
        G r62 = (G) r6;
        int r43 = L(r32, r42, r7);
        r62.d(AbstractC0919o.b(r7.f22a));
    L3:
        if (r43 >= r52) goto L8;
        int r02 = L(r32, r43, r7);
        if (r22 != r7.f22a) goto L8;
        r43 = L(r32, r02, r7);
        r62.d(AbstractC0919o.b(r7.f22a));
    L8:
        return r43;
    }

    public static int B(int r22, byte[] r32, int r42, int r52, J r6, A.G r7) {
        V r62 = (V) r6;
        int r43 = N(r32, r42, r7);
        r62.d(AbstractC0919o.c(r7.f23b));
    L3:
        if (r43 >= r52) goto L8;
        int r02 = L(r32, r43, r7);
        if (r22 != r7.f22a) goto L8;
        r43 = N(r32, r02, r7);
        r62.d(AbstractC0919o.c(r7.f23b));
    L8:
        return r43;
    }

    public static int C(byte[] r32, int r42, A.G r52) {
        int r43 = L(r32, r42, r52);
        int r02 = r52.f22a;
        if (r02 < 0) goto L10;
        if (r02 != 0) goto L7;
        r52.f25d = "";
        return r43;
    L7:
        r52.f25d = new String(r32, r43, r02, K.f10723a);
        return r43 + r02;
    L10:
        throw M.f();
    }

    public static int D(int r42, byte[] r52, int r6, int r7, J r8, A.G r9) {
        int r62 = L(r52, r6, r9);
        int r02 = r9.f22a;
        if (r02 < 0) goto L22;
        if (r02 != 0) goto L7;
        r8.add("");
    L9:
        if (r62 >= r7) goto L20;
        int r03 = L(r52, r62, r9);
        if (r42 != r9.f22a) goto L20;
        r62 = L(r52, r03, r9);
        int r04 = r9.f22a;
        if (r04 < 0) goto L19;
        if (r04 == 0) goto L16;
        r8.add(new String(r52, r62, r04, K.f10723a));
        r62 = r62 + r04;
        goto L9
    L16:
        r8.add("");
        goto L9
    L19:
        throw M.f();
    L20:
        return r62;
    L7:
        r8.add(new String(r52, r62, r02, K.f10723a));
        r62 = r62 + r02;
        goto L9
    L22:
        throw M.f();
    }

    public static int E(int r6, byte[] r7, int r8, int r9, J r10, A.G r11) {
        int r82 = L(r7, r8, r11);
        int r02 = r11.f22a;
        if (r02 < 0) goto L30;
        if (r02 != 0) goto L7;
        r10.add("");
    L11:
        if (r82 >= r9) goto L26;
        int r03 = L(r7, r82, r11);
        if (r6 != r11.f22a) goto L26;
        r82 = L(r7, r03, r11);
        int r04 = r11.f22a;
        if (r04 < 0) goto L25;
        if (r04 == 0) goto L18;
        int r32 = r82 + r04;
        if (O0.f10757a.U(0, r7, r82, r32) != 0) goto L23;
        r10.add(new String(r7, r82, r04, K.f10723a));
        r82 = r32;
        goto L11
    L23:
        throw M.c();
    L18:
        r10.add("");
        goto L11
    L25:
        throw M.f();
    L26:
        return r82;
    L7:
        int r33 = r82 + r02;
        if (O0.f10757a.U(0, r7, r82, r33) != 0) goto L28;
        r10.add(new String(r7, r82, r02, K.f10723a));
        r82 = r33;
        goto L11
    L28:
        throw M.c();
    L30:
        throw M.f();
    }

    public static int F(byte[] r22, int r32, A.G r42) {
        int r33 = L(r22, r32, r42);
        int r02 = r42.f22a;
        if (r02 < 0) goto L10;
        if (r02 != 0) goto L7;
        r42.f25d = "";
        return r33;
    L7:
        r42.f25d = O0.f10757a.H(r22, r33, r02);
        return r33 + r02;
    L10:
        throw M.f();
    }

    public static int G(int r10, byte[] r11, int r12, int r13, C0 r14, A.G r15) {
        if ((r10 >>> 3) == 0) goto L53;
        int r02 = r10 & 7;
        if (r02 != 0) goto L7;
        int r112 = N(r11, r12, r15);
        r14.d(r10, Long.valueOf(r15.f23b));
        return r112;
    L7:
        if (r02 != 1) goto L9;
        r14.d(r10, Long.valueOf(l(r11, r12)));
        return r12 + 8;
    L9:
        if (r02 != 2) goto L11;
        int r122 = L(r11, r12, r15);
        int r132 = r15.f22a;
        if (r132 < 0) goto L47;
        if (r132 > (r11.length - r122)) goto L45;
        if (r132 != 0) goto L41;
        r14.d(r10, AbstractC0911k.f10824b);
    L43:
        return r122 + r132;
    L41:
        r14.d(r10, AbstractC0911k.k(r11, r122, r132));
        goto L43
    L45:
        throw M.h();
    L47:
        throw M.f();
    L11:
        if (r02 != 3) goto L13;
        C0 r03 = C0.c();
        int r8 = (r10 & (-8)) | 4;
        int r22 = r15.f24c + 1;
        r15.f24c = r22;
        if (r22 >= 100) goto L34;
        int r23 = 0;
    L21:
        if (r12 >= r13) goto L26;
        int r42 = L(r11, r12, r15);
        int r123 = r15.f22a;
        if (r123 == r8) goto L24;
        r23 = r123;
        r12 = G(r123, r11, r42, r13, r03, r15);
        goto L21
    L24:
        r23 = r123;
        r12 = r42;
    L26:
        r15.f24c--;
        if (r12 > r13) goto L32;
        if (r23 != r8) goto L32;
        r14.d(r10, r03);
        return r12;
    L32:
        throw M.g();
    L34:
        throw new M("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    L13:
        if (r02 != 5) goto L17;
        r14.d(r10, Integer.valueOf(j(r11, r12)));
        return r12 + 4;
    L17:
        throw M.b();
    L53:
        throw M.b();
    }

    public static String I(ByteBuffer r12, int r13, int r14) {
        if (((r13 | r14) | ((r12.limit() - r13) - r14)) < 0) goto L42;
        int r42 = r13 + r14;
        char[] r142 = new char[r14];
        int r52 = 0;
    L5:
        if (r13 >= r42) goto L10;
        byte r6 = r12.get(r13);
        if (b(r6) == false) goto L10;
        r13 = r13 + 1;
        r142[r52] = (char) r6;
        r52 = r52 + 1;
    L10:
        int r11 = r52;
    L11:
        if (r13 >= r42) goto L40;
        int r53 = r13 + 1;
        byte r62 = r12.get(r13);
        if (b(r62) == true) goto L14;
        if (r62 < (-32)) goto L23;
        if (r62 < (-16)) goto L30;
        if (r53 >= (r42 - 2)) goto L38;
        byte r8 = r12.get(r53);
        int r54 = r13 + 3;
        byte r7 = r12.get(r13 + 2);
        r13 = r13 + 4;
        a(r62, r8, r7, r12.get(r54), r142, r11);
        r11 = r11 + 2;
        goto L11
    L38:
        throw M.c();
    L30:
        if (r53 >= (r42 - 1)) goto L33;
        int r72 = r13 + 2;
        r13 = r13 + 3;
        d(r62, r12.get(r53), r12.get(r72), r142, r11);
        r11 = r11 + 1;
        goto L11
    L33:
        throw M.c();
    L23:
        if (r53 >= r42) goto L26;
        r13 = r13 + 2;
        c(r62, r12.get(r53), r142, r11);
        r11 = r11 + 1;
        goto L11
    L26:
        throw M.c();
    L14:
        int r132 = r11 + 1;
        r142[r11] = (char) r62;
    L15:
        if (r53 >= r42) goto L20;
        byte r63 = r12.get(r53);
        if (b(r63) == false) goto L20;
        r53 = r53 + 1;
        r142[r132] = (char) r63;
        r132 = r132 + 1;
    L20:
        r11 = r132;
        r13 = r53;
        goto L11
    L40:
        return new String(r142, 0, r11);
    L42:
        throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", new Object[]{Integer.valueOf(r12.limit()), Integer.valueOf(r13), Integer.valueOf(r14)}));
    }

    public static int K(int r22, byte[] r32, int r42, A.G r52) {
        int r23 = r22 & 127;
        int r02 = r42 + 1;
        byte r12 = r32[r42];
        if (r12 < 0) goto L6;
        r52.f22a = r23 | (r12 << 7);
        return r02;
    L6:
        int r24 = r23 | ((r12 & 127) << 7);
        int r13 = r42 + 2;
        byte r03 = r32[r02];
        if (r03 < 0) goto L10;
        r52.f22a = r24 | (r03 << 14);
        return r13;
    L10:
        int r25 = r24 | ((r03 & 127) << 14);
        int r04 = r42 + 3;
        byte r14 = r32[r13];
        if (r14 < 0) goto L14;
        r52.f22a = r25 | (r14 << 21);
        return r04;
    L14:
        int r26 = r25 | ((r14 & 127) << 21);
        int r43 = r42 + 4;
        byte r05 = r32[r04];
        if (r05 < 0) goto L18;
        r52.f22a = r26 | (r05 << 28);
        return r43;
    L18:
        int r27 = r26 | ((r05 & 127) << 28);
    L19:
        int r06 = r43 + 1;
        if (r32[r43] >= 0) goto L22;
        r43 = r06;
        goto L19
    L22:
        r52.f22a = r27;
        return r06;
    }

    public static int L(byte[] r12, int r22, A.G r32) {
        int r02 = r22 + 1;
        byte r23 = r12[r22];
        if (r23 < 0) goto L7;
        r32.f22a = r23;
        return r02;
    L7:
        return K(r23, r12, r02, r32);
    }

    public static int M(int r22, byte[] r32, int r42, int r52, J r6, A.G r7) {
        G r62 = (G) r6;
        int r43 = L(r32, r42, r7);
        r62.d(r7.f22a);
    L3:
        if (r43 >= r52) goto L8;
        int r02 = L(r32, r43, r7);
        if (r22 != r7.f22a) goto L8;
        r43 = L(r32, r02, r7);
        r62.d(r7.f22a);
    L8:
        return r43;
    }

    public static int N(byte[] r9, int r10, A.G r11) {
        int r02 = r10 + 1;
        long r12 = r9[r10];
        if (r12 < 0) goto L6;
        r11.f23b = r12;
        return r02;
    L6:
        int r102 = r10 + 2;
        byte r03 = r9[r02];
        long r13 = (r12 & 127) | ((r03 & 127) << 7);
        int r32 = 7;
    L7:
        if (r03 >= 0) goto L9;
        int r04 = r102 + 1;
        r32 = r32 + 7;
        r13 = r13 | ((r10 & 127) << r32);
        r03 = r9[r102];
        r102 = r04;
        goto L7
    L9:
        r11.f23b = r13;
        return r102;
    }

    public static int O(int r22, byte[] r32, int r42, int r52, J r6, A.G r7) {
        V r62 = (V) r6;
        int r43 = N(r32, r42, r7);
        r62.d(r7.f23b);
    L3:
        if (r43 >= r52) goto L8;
        int r02 = L(r32, r43, r7);
        if (r22 != r7.f22a) goto L8;
        r43 = N(r32, r02, r7);
        r62.d(r7.f23b);
    L8:
        return r43;
    }

    public static String Q(AbstractC0911k r52) {
        StringBuilder r02 = new StringBuilder(r52.size());
        int r12 = 0;
    L4:
        if (r12 >= r52.size()) goto L30;
        byte r22 = r52.d(r12);
        if (r22 != 34) goto L8;
        r02.append("\\\"");
    L28:
        r12 = r12 + 1;
        goto L4
    L8:
        if (r22 != 39) goto L10;
        r02.append("\\'");
        goto L28
    L10:
        if (r22 == 92) goto L25;
        switch(r22) {
            case 7: goto L24;
            case 8: goto L23;
            case 9: goto L22;
            case 10: goto L21;
            case 11: goto L20;
            case 12: goto L19;
            case 13: goto L18;
            default: goto L13;
        };
    L18:
        r02.append("\\r");
        goto L28
    L19:
        r02.append("\\f");
        goto L28
    L20:
        r02.append("\\v");
        goto L28
    L21:
        r02.append("\\n");
        goto L28
    L22:
        r02.append("\\t");
        goto L28
    L23:
        r02.append("\\b");
        goto L28
    L24:
        r02.append("\\a");
        goto L28
    L13:
        if (r22 >= 32) goto L15;
    L17:
        r02.append('\\');
        r02.append((char) (((r22 >>> 6) & 3) + 48));
        r02.append((char) (((r22 >>> 3) & 7) + 48));
        r02.append((char) ((r22 & 7) + 48));
        goto L28
    L15:
        if (r22 > 126) goto L17;
        r02.append((char) r22);
        goto L28
    L25:
        r02.append("\\\\");
        goto L28
    L30:
        return r02.toString();
    }

    public static boolean R(byte r12) {
        if (r12 <= (-65)) goto L5;
        return true;
    L5:
        return false;
    }

    public static int S(Object r7, InterfaceC0927s0 r8, byte[] r9, int r10, int r11, int r12, A.G r13) {
        C0902f0 r02 = (C0902f0) r8;
        int r82 = r13.f24c + 1;
        r13.f24c = r82;
        if (r82 >= 100) goto L7;
        int r83 = r02.H(r7, r9, r10, r11, r12, r13);
        r13.f24c--;
        r13.f25d = r7;
        return r83;
    L7:
        throw new M("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }

    public static int T(Object r6, InterfaceC0927s0 r7, byte[] r8, int r9, int r10, A.G r11) {
        int r02 = r9 + 1;
        int r92 = r8[r9];
        if (r92 >= 0) goto L5;
        r02 = K(r92, r8, r02, r11);
        r92 = r11.f22a;
    L5:
        int r32 = r02;
        if (r92 < 0) goto L16;
        if (r92 > (r10 - r32)) goto L16;
        int r102 = r11.f24c + 1;
        r11.f24c = r102;
        if (r102 >= 100) goto L14;
        int r93 = r92 + r32;
        r7.f(r6, r8, r32, r93, r11);
        r11.f24c--;
        r11.f25d = r6;
        return r93;
    L14:
        throw new M("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    L16:
        throw M.h();
    }

    public static int V(int r22, byte[] r32, int r42, int r52, A.G r6) {
        if ((r22 >>> 3) == 0) goto L36;
        int r02 = r22 & 7;
        if (r02 == 0) goto L34;
        if (r02 == 1) goto L32;
        if (r02 == 2) goto L30;
        if (r02 != 3) goto L13;
        int r23 = (r22 & (-8)) | 4;
        int r03 = 0;
    L19:
        if (r42 >= r52) goto L24;
        r42 = L(r32, r42, r6);
        r03 = r6.f22a;
        if (r03 == r23) goto L24;
        r42 = V(r03, r32, r42, r52, r6);
    L24:
        if (r42 > r52) goto L28;
        if (r03 != r23) goto L28;
        return r42;
    L28:
        throw M.g();
    L13:
        if (r02 != 5) goto L17;
        return r42 + 4;
    L17:
        throw M.b();
    L30:
        return L(r32, r42, r6) + r6.f22a;
    L32:
        return r42 + 8;
    L34:
        return N(r32, r42, r6);
    L36:
        throw M.b();
    }

    public static void a(byte r22, byte r32, byte r42, byte r52, char[] r6, int r7) {
        if (R(r32) == true) goto L13;
        int r12 = r32 + 112;
        if (((r12 + (r22 << 28)) >> 30) != 0) goto L13;
        if (R(r42) == true) goto L13;
        if (R(r52) == true) goto L13;
        int r23 = ((((r22 & 7) << 18) | ((r32 & 63) << 12)) | ((r42 & 63) << 6)) | (r52 & 63);
        r6[r7] = (char) ((r23 >>> 10) + 55232);
        r6[r7 + 1] = (char) ((r23 & 1023) + 56320);
        return;
    L13:
        throw M.c();
    }

    public static boolean b(byte r02) {
        if (r02 < 0) goto L4;
        return true;
    L4:
        return false;
    }

    public static void c(byte r12, byte r22, char[] r32, int r42) {
        if (r12 < (-62)) goto L9;
        if (R(r22) == true) goto L9;
        r32[r42] = (char) (((r12 & 31) << 6) | (r22 & 63));
        return;
    L9:
        throw M.c();
    }

    public static void d(byte r22, byte r32, byte r42, char[] r52, int r6) {
        if (R(r32) == true) goto L15;
        if (r22 != (-32)) goto L8;
        if (r32 < (-96)) goto L15;
    L8:
        if (r22 != (-19)) goto L11;
        if (r32 >= (-96)) goto L15;
    L11:
        if (R(r42) == true) goto L15;
        r52[r6] = (char) ((((r22 & 15) << 12) | ((r32 & 63) << 6)) | (r42 & 63));
        return;
    L15:
        throw M.c();
    }

    public static int e(int r7, byte[] r8, int r9, int r10, J r11, A.G r12) {
        AbstractC0899e r112 = (AbstractC0899e) r11;
        int r92 = N(r8, r9, r12);
        if (r12.f23b == 0) goto L5;
        boolean r02 = true;
    L6:
        r112.d(r02);
    L7:
        if (r92 >= r10) goto L16;
        int r03 = L(r8, r92, r12);
        if (r7 != r12.f22a) goto L16;
        r92 = N(r8, r03, r12);
        if (r12.f23b == 0) goto L14;
        boolean r04 = true;
    L15:
        r112.d(r04);
        goto L7
    L14:
        r04 = false;
    L16:
        return r92;
    L5:
        r02 = false;
        goto L6
    }

    public static int f(byte[] r22, int r32, A.G r42) {
        int r33 = L(r22, r32, r42);
        int r02 = r42.f22a;
        if (r02 < 0) goto L14;
        if (r02 > (r22.length - r33)) goto L12;
        if (r02 != 0) goto L9;
        r42.f25d = AbstractC0911k.f10824b;
        return r33;
    L9:
        r42.f25d = AbstractC0911k.k(r22, r33, r02);
        return r33 + r02;
    L12:
        throw M.h();
    L14:
        throw M.f();
    }

    public static int g(int r22, byte[] r32, int r42, int r52, J r6, A.G r7) {
        int r43 = L(r32, r42, r7);
        int r02 = r7.f22a;
        if (r02 < 0) goto L29;
        if (r02 > (r32.length - r43)) goto L27;
        if (r02 != 0) goto L8;
        r6.add(AbstractC0911k.f10824b);
    L10:
        if (r43 >= r52) goto L25;
        int r03 = L(r32, r43, r7);
        if (r22 != r7.f22a) goto L25;
        r43 = L(r32, r03, r7);
        int r04 = r7.f22a;
        if (r04 < 0) goto L24;
        if (r04 > (r32.length - r43)) goto L22;
        if (r04 == 0) goto L19;
        r6.add(AbstractC0911k.k(r32, r43, r04));
        r43 = r43 + r04;
        goto L10
    L19:
        r6.add(AbstractC0911k.f10824b);
        goto L10
    L22:
        throw M.h();
    L24:
        throw M.f();
    L25:
        return r43;
    L8:
        r6.add(AbstractC0911k.k(r32, r43, r02));
        r43 = r43 + r02;
        goto L10
    L27:
        throw M.h();
    L29:
        throw M.f();
    }

    public static double h(byte[] r02, int r12) {
        return Double.longBitsToDouble(l(r02, r12));
    }

    public static int i(int r32, byte[] r42, int r52, int r6, J r7, A.G r8) {
        AbstractC0926s r72 = (AbstractC0926s) r7;
        r72.d(h(r42, r52));
        int r53 = r52 + 8;
    L3:
        if (r53 >= r6) goto L8;
        int r02 = L(r42, r53, r8);
        if (r32 != r8.f22a) goto L8;
        r72.d(Double.longBitsToDouble(l(r42, r02)));
        r53 = r02 + 8;
    L8:
        return r53;
    }

    public static int j(byte[] r22, int r32) {
        int r02 = ((r22[r32] & 255) | ((r22[r32 + 1] & 255) << 8)) | ((r22[r32 + 2] & 255) << 16);
        return ((r22[r32 + 3] & 255) << 24) | r02;
    }

    public static int k(int r22, byte[] r32, int r42, int r52, J r6, A.G r7) {
        G r62 = (G) r6;
        r62.d(j(r32, r42));
        int r43 = r42 + 4;
    L3:
        if (r43 >= r52) goto L8;
        int r02 = L(r32, r43, r7);
        if (r22 != r7.f22a) goto L8;
        r62.d(j(r32, r02));
        r43 = r02 + 4;
    L8:
        return r43;
    }

    public static long l(byte[] r7, int r8) {
        return ((r7[r8 + 7] & 255) << 56) | (((((((r7[r8] & 255) | ((r7[r8 + 1] & 255) << 8)) | ((r7[r8 + 2] & 255) << 16)) | ((r7[r8 + 3] & 255) << 24)) | ((r7[r8 + 4] & 255) << 32)) | ((r7[r8 + 5] & 255) << 40)) | ((r7[r8 + 6] & 255) << 48));
    }

    public static int m(int r32, byte[] r42, int r52, int r6, J r7, A.G r8) {
        V r72 = (V) r7;
        r72.d(l(r42, r52));
        int r53 = r52 + 8;
    L3:
        if (r53 >= r6) goto L8;
        int r02 = L(r42, r53, r8);
        if (r32 != r8.f22a) goto L8;
        r72.d(l(r42, r02));
        r53 = r02 + 8;
    L8:
        return r53;
    }

    public static float n(byte[] r02, int r12) {
        return Float.intBitsToFloat(j(r02, r12));
    }

    public static int o(int r22, byte[] r32, int r42, int r52, J r6, A.G r7) {
        AbstractC0936z r62 = (AbstractC0936z) r6;
        r62.d(n(r32, r42));
        int r43 = r42 + 4;
    L3:
        if (r43 >= r52) goto L8;
        int r02 = L(r32, r43, r7);
        if (r22 != r7.f22a) goto L8;
        r62.d(Float.intBitsToFloat(j(r32, r02)));
        r43 = r02 + 4;
    L8:
        return r43;
    }

    public static int p(InterfaceC0927s0 r9, int r10, byte[] r11, int r12, int r13, J r14, A.G r15) {
        int r02 = (r10 & (-8)) | 4;
        D r8 = r9.d();
        int r122 = S(r8, r9, r11, r12, r13, r02, r15);
        r9.b(r8);
        r15.f25d = r8;
        r14.add(r8);
    L3:
        if (r122 >= r13) goto L8;
        int r42 = L(r11, r122, r15);
        if (r10 != r15.f22a) goto L8;
        D r123 = r9.d();
        int r16 = S(r123, r9, r11, r42, r13, r02, r15);
        r9.b(r123);
        r15.f25d = r123;
        r14.add(r123);
        r122 = r16;
    L8:
        return r122;
    }

    public static int q(InterfaceC0927s0 r7, int r8, byte[] r9, int r10, int r11, J r12, A.G r13) {
        D r6 = r7.d();
        int r102 = T(r6, r7, r9, r10, r11, r13);
        r7.b(r6);
        r13.f25d = r6;
        r12.add(r6);
    L3:
        if (r102 >= r11) goto L8;
        int r32 = L(r9, r102, r13);
        if (r8 != r13.f22a) goto L8;
        D r103 = r7.d();
        int r02 = T(r103, r7, r9, r32, r11, r13);
        r7.b(r103);
        r13.f25d = r103;
        r12.add(r103);
        r102 = r02;
    L8:
        return r102;
    }

    public static int r(byte[] r52, int r6, J r7, A.G r8) {
        AbstractC0899e r72 = (AbstractC0899e) r7;
        int r62 = L(r52, r6, r8);
        int r02 = r8.f22a + r62;
    L3:
        if (r62 >= r02) goto L9;
        r62 = N(r52, r62, r8);
        if (r8.f23b == 0) goto L7;
        boolean r12 = true;
    L8:
        r72.d(r12);
        goto L3
    L7:
        r12 = false;
        goto L8
    L9:
        if (r62 != r02) goto L12;
        return r62;
    L12:
        throw M.h();
    }

    public static int s(byte[] r22, int r32, J r42, A.G r52) {
        AbstractC0926s r43 = (AbstractC0926s) r42;
        int r33 = L(r22, r32, r52);
        int r53 = r52.f22a + r33;
    L3:
        if (r33 >= r53) goto L5;
        r43.d(Double.longBitsToDouble(l(r22, r33)));
        r33 = r33 + 8;
        goto L3
    L5:
        if (r33 != r53) goto L8;
        return r33;
    L8:
        throw M.h();
    }

    public static int t(byte[] r12, int r22, J r32, A.G r42) {
        G r33 = (G) r32;
        int r23 = L(r12, r22, r42);
        int r43 = r42.f22a + r23;
    L3:
        if (r23 >= r43) goto L5;
        r33.d(j(r12, r23));
        r23 = r23 + 4;
        goto L3
    L5:
        if (r23 != r43) goto L8;
        return r23;
    L8:
        throw M.h();
    }

    public static int u(byte[] r22, int r32, J r42, A.G r52) {
        V r43 = (V) r42;
        int r33 = L(r22, r32, r52);
        int r53 = r52.f22a + r33;
    L3:
        if (r33 >= r53) goto L5;
        r43.d(l(r22, r33));
        r33 = r33 + 8;
        goto L3
    L5:
        if (r33 != r53) goto L8;
        return r33;
    L8:
        throw M.h();
    }

    public static int v(byte[] r12, int r22, J r32, A.G r42) {
        AbstractC0936z r33 = (AbstractC0936z) r32;
        int r23 = L(r12, r22, r42);
        int r43 = r42.f22a + r23;
    L3:
        if (r23 >= r43) goto L5;
        r33.d(Float.intBitsToFloat(j(r12, r23)));
        r23 = r23 + 4;
        goto L3
    L5:
        if (r23 != r43) goto L8;
        return r23;
    L8:
        throw M.h();
    }

    public static int w(byte[] r22, int r32, J r42, A.G r52) {
        G r43 = (G) r42;
        int r33 = L(r22, r32, r52);
        int r02 = r52.f22a + r33;
    L3:
        if (r33 >= r02) goto L5;
        r33 = L(r22, r33, r52);
        r43.d(AbstractC0919o.b(r52.f22a));
        goto L3
    L5:
        if (r33 != r02) goto L8;
        return r33;
    L8:
        throw M.h();
    }

    public static int x(byte[] r32, int r42, J r52, A.G r6) {
        V r53 = (V) r52;
        int r43 = L(r32, r42, r6);
        int r02 = r6.f22a + r43;
    L3:
        if (r43 >= r02) goto L5;
        r43 = N(r32, r43, r6);
        r53.d(AbstractC0919o.c(r6.f23b));
        goto L3
    L5:
        if (r43 != r02) goto L8;
        return r43;
    L8:
        throw M.h();
    }

    public static int y(byte[] r22, int r32, J r42, A.G r52) {
        G r43 = (G) r42;
        int r33 = L(r22, r32, r52);
        int r02 = r52.f22a + r33;
    L3:
        if (r33 >= r02) goto L5;
        r33 = L(r22, r33, r52);
        r43.d(r52.f22a);
        goto L3
    L5:
        if (r33 != r02) goto L8;
        return r33;
    L8:
        throw M.h();
    }

    public static int z(byte[] r32, int r42, J r52, A.G r6) {
        V r53 = (V) r52;
        int r43 = L(r32, r42, r6);
        int r02 = r6.f22a + r43;
    L3:
        if (r43 >= r02) goto L5;
        r43 = N(r32, r43, r6);
        r53.d(r6.f23b);
        goto L3
    L5:
        if (r43 != r02) goto L8;
        return r43;
    L8:
        throw M.h();
    }

    public abstract String H(byte[] r12, int r22, int r32);

    public abstract String J(ByteBuffer r12, int r22, int r32);

    public abstract int P(String r12, byte[] r22, int r32, int r42);

    public abstract int U(int r12, byte[] r22, int r32, int r42);

    public abstract void W(byte[] r12, int r22, int r32);
}
