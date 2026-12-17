package D0;

import B0.C0062l;
import e0.AbstractC1005p;
import l0.C1292u;
import o0.C1485b;

/* renamed from: D0.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0138u extends d0 {

    /* renamed from: Q, reason: collision with root package name */
    public static final O5.K f1317Q = null;

    /* renamed from: O, reason: collision with root package name */
    public final r0 f1318O;

    /* renamed from: P, reason: collision with root package name */
    public C0137t f1319P;

    static {
        O5.K r02 = l0.M.g();
        r02.h(C1292u.f13068d);
        r02.n(1.0f);
        r02.o(1);
        f1317Q = r02;
    }

    public C0138u(F r32) {
        super(r32);
        r0 r02 = new r0();
        r02.f11171d = 0;
        this.f1318O = r02;
        r02.f11175m = this;
        if (r32.f1064c == null) goto L5;
        C0137t r33 = new C0137t(this);
    L6:
        this.f1319P = r33;
        return;
    L5:
        r33 = null;
        goto L6
    }

    @Override // D0.d0
    public final S B0() {
        return this.f1319P;
    }

    @Override // D0.d0
    public final AbstractC1005p D0() {
        return this.f1318O;
    }

    @Override // D0.d0
    public final void I0(C0122d r20, long r21, C0136s r23, boolean r24, boolean r25) {
        C0136s r7 = r23;
        boolean r22 = false;
        int r6 = 1;
        F r32 = this.f1242q;
        switch(r20.f1230a) {
            case 1: goto L11;
            default: goto L4;
        };
    L4:
        K0.j r42 = r32.o();
        if (r42 != null) goto L7;
    L9:
        boolean r43 = false;
    L10:
        boolean r44 = !r43;
    L12:
        if (r44 == true) goto L14;
    L31:
        boolean r17 = r25;
    L32:
        if (r22 == false) goto L59;
        int r52 = r7.f1310c;
        U.d r26 = r32.v();
        int r33 = r26.f6956c;
        if (r33 <= 0) goto L54;
        Object[] r45 = r26.f6954a;
        int r18 = r33 - 1;
    L36:
        F r27 = (F) r45[r18];
        if (r27.F() == true) goto L39;
        Object[] r10 = r45;
        int r11 = r52;
        int r12 = r6;
        C0136s r13 = r7;
    L50:
        r18 = r18 - 1;
        if (r18 < 0) goto L55;
        r45 = r10;
        r52 = r11;
        r6 = r12;
        r7 = r13;
    L55:
        r13.f1310c = r11;
        return;
    L39:
        switch(r20.f1230a) {
            case 1: goto L41;
            default: goto L40;
        };
    L40:
        Y r28 = r27.f1052B;
        ((d0) r28.f1203d).H0(d0.N, ((d0) r28.f1203d).A0(r21), r23, true, r17);
        r10 = r45;
        r11 = r52;
        r12 = r6;
        r13 = r7;
    L42:
        long r29 = r23.c();
        if (Float.intBitsToFloat((int) (r29 >> 32)) >= 0.0f) goto L50;
        if (((int) (r29 & 4294967295L)) == 0) goto L50;
        if (r13.f1312e == false) goto L55;
        r13.f1310c = r13.f1311d - r12;
        goto L50
    L41:
        r10 = r45;
        r11 = r52;
        r12 = r6;
        r13 = r7;
        r27.x(r21, r23, r24, r17);
        goto L42
    L54:
        r11 = r52;
        r13 = r7;
        goto L55
    L59:
        return;
    L14:
        if (I2.b.G(r21) == false) goto L23;
        i0 r46 = this.f1241I;
        if (r46 != null) goto L19;
    L30:
        r17 = r25;
    L29:
        r22 = true;
        goto L32
    L19:
        if (this.f1246u == false) goto L30;
        if (r46.l(r21) == true) goto L30;
    L23:
        if (r24 == false) goto L31;
        float r47 = u0(r21, C0());
        if (Float.isInfinite(r47) == true) goto L31;
        if (Float.isNaN(r47) == true) goto L31;
        r17 = false;
        goto L29
    L7:
        if (r42.f3368c != true) goto L9;
        r43 = true;
        goto L10
    L11:
        r44 = true;
        goto L12
    }

    @Override // D0.d0
    public final void P0(l0.r r7, C1485b r8) {
        F r02 = this.f1242q;
        j0 r12 = I.a(r02);
        U.d r03 = r02.v();
        int r22 = r03.f6956c;
        if (r22 <= 0) goto L11;
        Object[] r04 = r03.f6954a;
        int r32 = 0;
    L5:
        F r42 = (F) r04[r32];
        if (r42.F() == false) goto L8;
        r42.j(r7, r8);
    L8:
        r32 = r32 + 1;
        if (r32 < r22) goto L5;
    L11:
        if (((E0.B) r12).getShowLayoutBounds() == false) goto L16;
        w0(r7, f1317Q);
        return;
    }

    @Override // B0.E
    public final int R(int r42) {
        I.v r02 = this.f1242q.r();
        B0.F r12 = r02.L();
        F r03 = (F) r02.f2902b;
        return r12.e((d0) r03.f1052B.f1203d, r03.m(), r42);
    }

    @Override // B0.E
    public final int T(int r42) {
        I.v r02 = this.f1242q.r();
        B0.F r12 = r02.L();
        F r03 = (F) r02.f2902b;
        return r12.c((d0) r03.f1052B.f1203d, r03.m(), r42);
    }

    @Override // B0.E
    public final int U(int r42) {
        I.v r02 = this.f1242q.r();
        B0.F r12 = r02.L();
        F r03 = (F) r02.f2902b;
        return r12.d((d0) r03.f1052B.f1203d, r03.m(), r42);
    }

    @Override // B0.E
    public final B0.O a(long r7) {
        d0(r7);
        F r02 = this.f1242q;
        U.d r12 = r02.w();
        int r22 = r12.f6956c;
        if (r22 <= 0) goto L7;
        Object[] r13 = r12.f6954a;
        int r32 = 0;
    L5:
        ((F) r13[r32]).f1053C.f1161r.f1132p = 3;
        r32 = r32 + 1;
        if (r32 < r22) goto L5;
    L7:
        S0(r02.f1077u.i(this, r02.m(), r7));
        N0();
        return this;
    }

    @Override // B0.O
    public final void a0(long r12, float r32, B5.c r42) {
        Q0(r12, r32, r42);
        if (this.f1172l == true) goto L7;
        O0();
        this.f1242q.f1053C.f1161r.l0();
        return;
    }

    @Override // B0.E
    public final int c(int r42) {
        I.v r02 = this.f1242q.r();
        B0.F r12 = r02.L();
        F r03 = (F) r02.f2902b;
        return r12.j((d0) r03.f1052B.f1203d, r03.m(), r42);
    }

    @Override // D0.Q
    public final int e0(C0062l r6) {
        C0137t r02 = this.f1319P;
        if (r02 != null) goto L18;
        L r03 = this.f1242q.f1053C.f1161r;
        boolean r12 = r03.f1133q;
        G r32 = r03.f1141y;
        if (r12 == true) goto L13;
        N r13 = r03.f1126K;
        if (r13.f1148c != 1) goto L12;
        r32.f1088f = true;
        if (r32.f1084b == false) goto L13;
        r13.f1150e = true;
        r13.f1151f = true;
        goto L13
    L12:
        r32.g = true;
    L13:
        r03.l().f1173m = true;
        r03.v();
        r03.l().f1173m = false;
        Integer r62 = (Integer) r32.f1090i.get(r6);
        if (r62 != null) goto L19;
        return Integer.MIN_VALUE;
    L19:
        return r62.intValue();
    L18:
        return r02.e0(r6);
    }

    @Override // D0.d0
    public final void y0() {
        if (this.f1319P != null) goto L6;
        this.f1319P = new C0137t(this);
        return;
    }
}
