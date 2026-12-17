package com.google.protobuf;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class C0 {

    /* renamed from: f, reason: collision with root package name */
    public static final C0 f10710f = null;

    /* renamed from: a, reason: collision with root package name */
    public int f10711a;

    /* renamed from: b, reason: collision with root package name */
    public int[] f10712b;

    /* renamed from: c, reason: collision with root package name */
    public Object[] f10713c;

    /* renamed from: d, reason: collision with root package name */
    public int f10714d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f10715e;

    static {
        f10710f = new C0(0, new int[0], new Object[0], false);
    }

    public C0(int r22, int[] r32, Object[] r42, boolean r52) {
        this.f10714d = -1;
        this.f10711a = r22;
        this.f10712b = r32;
        this.f10713c = r42;
        this.f10715e = r52;
    }

    public static C0 c() {
        return new C0(0, new int[8], new Object[8], true);
    }

    public final void a(int r42) {
        int[] r02 = this.f10712b;
        if (r42 <= r02.length) goto L13;
        int r12 = this.f10711a;
        int r22 = (r12 / 2) + r12;
        if (r22 < r42) goto L9;
        r42 = r22;
    L9:
        if (r42 >= 8) goto L11;
        r42 = 8;
    L11:
        this.f10712b = Arrays.copyOf(r02, r42);
        this.f10713c = Arrays.copyOf(this.f10713c, r42);
        return;
    }

    public final int b() {
        int r02 = this.f10714d;
        if (r02 == (-1)) goto L5;
        return r02;
    L5:
        int r03 = 0;
        int r12 = 0;
    L7:
        if (r03 >= this.f10711a) goto L27;
        int r22 = this.f10712b[r03];
        int r32 = r22 >>> 3;
        int r23 = r22 & 7;
        if (r23 != 0) goto L11;
        int r24 = r.s0(r32, ((Long) this.f10713c[r03]).longValue());
    L19:
        r12 = r24 + r12;
    L26:
        r03 = r03 + 1;
        goto L7
    L11:
        if (r23 != 1) goto L13;
        ((Long) this.f10713c[r03]).getClass();
        r24 = r.d0(r32);
        goto L19
    L13:
        if (r23 != 2) goto L15;
        r24 = r.Y(r32, (AbstractC0911k) this.f10713c[r03]);
        goto L19
    L15:
        if (r23 != 3) goto L17;
        r12 = (((C0) this.f10713c[r03]).b() + (r.p0(r32) * 2)) + r12;
        goto L26
    L17:
        if (r23 != 5) goto L21;
        ((Integer) this.f10713c[r03]).getClass();
        r24 = r.c0(r32);
        goto L19
    L21:
        throw new IllegalStateException(M.d());
    L27:
        this.f10714d = r12;
        return r12;
    }

    public final void d(int r32, Object r42) {
        if (this.f10715e == false) goto L7;
        a(this.f10711a + 1);
        int[] r02 = this.f10712b;
        int r12 = this.f10711a;
        r02[r12] = r32;
        this.f10713c[r12] = r42;
        this.f10711a = r12 + 1;
        return;
    L7:
        throw new UnsupportedOperationException();
    }

    public final void e(X r6) {
        if (this.f10711a != 0) goto L5;
        return;
    L5:
        r6.getClass();
        int r02 = 0;
    L7:
        if (r02 >= this.f10711a) goto L26;
        int r12 = this.f10712b[r02];
        Object r22 = this.f10713c[r02];
        int r32 = r12 >>> 3;
        int r13 = r12 & 7;
        if (r13 != 0) goto L11;
        r6.k(r32, ((Long) r22).longValue());
    L25:
        r02 = r02 + 1;
        goto L7
    L11:
        if (r13 != 1) goto L13;
        r6.g(r32, ((Long) r22).longValue());
        goto L25
    L13:
        if (r13 != 2) goto L15;
        r6.c(r32, (AbstractC0911k) r22);
        goto L25
    L15:
        if (r13 != 3) goto L17;
        r r14 = (r) r6.f10781a;
        r14.K0(r32, 3);
        ((C0) r22).e(r6);
        r14.K0(r32, 4);
        goto L25
    L17:
        if (r13 != 5) goto L20;
        r6.f(r32, ((Integer) r22).intValue());
        goto L25
    L20:
        throw new RuntimeException(M.d());
    }

    public final boolean equals(Object r9) {
        if (this != r9) goto L6;
        return true;
    L6:
        if (r9 != null) goto L9;
        return false;
    L9:
        if ((r9 instanceof C0) == true) goto L11;
        return false;
    L11:
        C0 r92 = (C0) r9;
        int r22 = this.f10711a;
        if (r22 != r92.f10711a) goto L26;
        int[] r32 = this.f10712b;
        int[] r42 = r92.f10712b;
        int r52 = 0;
    L14:
        if (r52 >= r22) goto L19;
        if (r32[r52] != r42[r52]) goto L26;
        r52 = r52 + 1;
        goto L14
    L19:
        Object[] r23 = this.f10713c;
        Object[] r93 = r92.f10713c;
        int r33 = this.f10711a;
        int r43 = 0;
    L20:
        if (r43 >= r33) goto L25;
        if (r23[r43].equals(r93[r43]) == false) goto L26;
        r43 = r43 + 1;
        goto L20
    L25:
        return true;
    L26:
        return false;
    }

    public final int hashCode() {
        int r02 = this.f10711a;
        int r12 = (527 + r02) * 31;
        int[] r22 = this.f10712b;
        int r32 = 0;
        int r42 = 17;
        int r52 = 0;
        int r6 = 17;
    L3:
        if (r52 >= r02) goto L5;
        r6 = (r6 * 31) + r22[r52];
        r52 = r52 + 1;
        goto L3
    L5:
        int r13 = (r12 + r6) * 31;
        Object[] r03 = this.f10713c;
        int r23 = this.f10711a;
    L6:
        if (r32 >= r23) goto L9;
        r42 = (r42 * 31) + r03[r32].hashCode();
        r32 = r32 + 1;
        goto L6
    L9:
        return r13 + r42;
    }
}
