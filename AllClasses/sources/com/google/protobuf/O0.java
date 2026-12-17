package com.google.protobuf;

import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public abstract class O0 {

    /* renamed from: a, reason: collision with root package name */
    public static final x0 f10757a = null;

    static {
        if (L0.f10731e == true) goto L5;
    L9:
        M0 r02 = new M0(0);
    L10:
        f10757a = r02;
        return;
    L5:
        if (L0.f10730d == false) goto L9;
        if (AbstractC0895c.a() == true) goto L9;
        r02 = new M0(1);
        goto L10
    }

    public static int a(byte[] r32, int r42, int r52) {
        byte r02 = r32[r42 - 1];
        int r53 = r52 - r42;
        if (r53 == 0) goto L13;
        if (r53 == 1) goto L18;
        if (r53 != 2) goto L10;
        return e(r02, r32[r42], r32[r42 + 1]);
    L10:
        throw new AssertionError();
    L18:
        return d(r02, r32[r42]);
    L13:
        if (r02 <= (-12)) goto L16;
        r02 = -1;
    L16:
        return r02;
    }

    public static String b(ByteBuffer r22, int r32, int r42) {
        x0 r02 = f10757a;
        r02.getClass();
        if (r22.hasArray() == false) goto L6;
        int r12 = r22.arrayOffset();
        return r02.H(r22.array(), r12 + r32, r42);
    L6:
        if (r22.isDirect() == false) goto L9;
        return r02.J(r22, r32, r42);
    L9:
        return x0.I(r22, r32, r42);
    }

    public static int c(String r8) {
        int r02 = r8.length();
        int r12 = 0;
        int r22 = 0;
    L3:
        if (r22 >= r02) goto L7;
        if (r8.charAt(r22) >= 128) goto L7;
        r22 = r22 + 1;
    L7:
        int r32 = r02;
    L8:
        if (r22 >= r02) goto L28;
        char r42 = r8.charAt(r22);
        if (r42 >= 2048) goto L12;
        r32 = r32 + ((127 - r42) >>> 31);
        r22 = r22 + 1;
        goto L8
    L12:
        int r43 = r8.length();
    L13:
        if (r22 >= r43) goto L27;
        char r6 = r8.charAt(r22);
        if (r6 >= 2048) goto L17;
        r12 = r12 + ((127 - r6) >>> 31);
    L26:
        r22 = r22 + 1;
        goto L13
    L17:
        r12 = r12 + 2;
        if (55296 > r6) goto L26;
        if (r6 > 57343) goto L26;
        if (Character.codePointAt(r8, r22) < 65536) goto L25;
        r22 = r22 + 1;
        goto L26
    L25:
        throw new N0(r22, r43);
    L27:
        r32 = r32 + r12;
    L28:
        if (r32 < r02) goto L31;
        return r32;
    L31:
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (r32 + 4294967296L));
    }

    public static int d(int r12, int r22) {
        if (r12 <= (-12)) goto L5;
    L8:
        return -1;
    L5:
        if (r22 > (-65)) goto L8;
        return r12 ^ (r22 << 8);
    }

    public static int e(int r12, int r22, int r32) {
        if (r12 <= (-12)) goto L5;
    L9:
        return -1;
    L5:
        if (r22 > (-65)) goto L9;
        if (r32 > (-65)) goto L9;
        return (r12 ^ (r22 << 8)) ^ (r32 << 16);
    }

    public static boolean f(byte[] r22, int r32, int r42) {
        if (f10757a.U(0, r22, r32, r42) != 0) goto L6;
        return true;
    L6:
        return false;
    }
}
