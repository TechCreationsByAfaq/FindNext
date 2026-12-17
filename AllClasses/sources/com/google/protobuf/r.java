package com.google.protobuf;

import androidx.datastore.preferences.protobuf.C0670k;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public abstract class r extends x0 {

    /* renamed from: d, reason: collision with root package name */
    public static final Logger f10869d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final boolean f10870e = false;

    /* renamed from: c, reason: collision with root package name */
    public X f10871c;

    static {
        f10869d = Logger.getLogger(r.class.getName());
        f10870e = L0.f10731e;
    }

    public static int X(int r02) {
        return p0(r02) + 1;
    }

    public static int Y(int r02, AbstractC0911k r12) {
        int r03 = p0(r02);
        return Z(r12) + r03;
    }

    public static int Z(AbstractC0911k r12) {
        int r13 = r12.size();
        return r0(r13) + r13;
    }

    public static int a0(int r02) {
        return p0(r02) + 8;
    }

    public static int b0(int r02, int r12) {
        int r03 = p0(r02);
        return h0(r12) + r03;
    }

    public static int c0(int r02) {
        return p0(r02) + 4;
    }

    public static int d0(int r02) {
        return p0(r02) + 8;
    }

    public static int e0(int r02) {
        return p0(r02) + 4;
    }

    public static int f0(int r02, AbstractC0891a r12, InterfaceC0927s0 r22) {
        int r03 = p0(r02) * 2;
        return r12.c(r22) + r03;
    }

    public static int g0(int r02, int r12) {
        int r03 = p0(r02);
        return h0(r12) + r03;
    }

    public static int h0(int r02) {
        if (r02 >= 0) goto L4;
        return 10;
    L4:
        return r0(r02);
    }

    public static int i0(int r02, long r12) {
        int r03 = p0(r02);
        return t0(r12) + r03;
    }

    public static int j0(int r02) {
        return p0(r02) + 4;
    }

    public static int k0(int r02) {
        return p0(r02) + 8;
    }

    public static int l0(int r12, int r22) {
        int r13 = p0(r12);
        int r02 = r22 << 1;
        return r0((r22 >> 31) ^ r02) + r13;
    }

    public static int m0(int r32, long r42) {
        int r33 = p0(r32);
        long r02 = r42 << 1;
        return t0((r42 >> 63) ^ r02) + r33;
    }

    public static int n0(int r02, String r12) {
        int r03 = p0(r02);
        return o0(r12) + r03;
    }

    public static int o0(String r12) {
        int r13 = O0.c(r12);     // Catch: N0 -> L4
    L6:
        return r0(r13) + r13;
    L4:
        r13 = r12.getBytes(K.f10723a).length;
        goto L6
    }

    public static int p0(int r02) {
        return r0(r02 << 3);
    }

    public static int q0(int r02, int r12) {
        int r03 = p0(r02);
        return r0(r12) + r03;
    }

    public static int r0(int r12) {
        if ((r12 & (-128)) != 0) goto L7;
        return 1;
    L7:
        if ((r12 & (-16384)) != 0) goto L11;
        return 2;
    L11:
        if (((-2097152) & r12) != 0) goto L15;
        return 3;
    L15:
        if ((r12 & (-268435456)) != 0) goto L18;
        return 4;
    L18:
        return 5;
    }

    public static int s0(int r02, long r12) {
        int r03 = p0(r02);
        return t0(r12) + r03;
    }

    public static int t0(long r6) {
        if (((-128) & r6) != 0) goto L7;
        return 1;
    L7:
        if (r6 >= 0) goto L11;
        return 10;
    L11:
        if (((-34359738368L) & r6) == 0) goto L13;
        r6 = r6 >>> 28;
        int r02 = 6;
    L15:
        if (((-2097152) & r6) == 0) goto L18;
        r02 = r02 + 2;
        r6 = r6 >>> 14;
    L18:
        if ((r6 & (-16384)) != 0) goto L20;
        return r02;
    L20:
        return r02 + 1;
    L13:
        r02 = 2;
        goto L15
    }

    public abstract void A0(int r12, int r22);

    public abstract void B0(int r12);

    public abstract void C0(int r12, long r22);

    public abstract void D0(long r12);

    public abstract void E0(int r12, int r22);

    public abstract void F0(int r12);

    public abstract void G0(int r12, AbstractC0891a r22, InterfaceC0927s0 r32);

    public abstract void H0(AbstractC0891a r12);

    public abstract void I0(int r12, String r22);

    public abstract void J0(String r12);

    public abstract void K0(int r12, int r22);

    public abstract void L0(int r12, int r22);

    public abstract void M0(int r12);

    public abstract void N0(int r12, long r22);

    public abstract void O0(long r12);

    public final void u0(String r42, N0 r52) {
        Level r02 = Level.WARNING;
        f10869d.log(r02, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", r52);
        byte[] r43 = r42.getBytes(K.f10723a);
        M0(r43.length);     // Catch: IndexOutOfBoundsException -> L5
        W(r43, 0, r43.length);     // Catch: IndexOutOfBoundsException -> L5
        return;
    L5:
        e = move-exception;
        throw new C0670k(e);
    }

    public abstract void v0(byte r12);

    public abstract void w0(int r12, boolean r22);

    public abstract void x0(byte[] r12, int r22);

    public abstract void y0(int r12, AbstractC0911k r22);

    public abstract void z0(AbstractC0911k r12);
}
