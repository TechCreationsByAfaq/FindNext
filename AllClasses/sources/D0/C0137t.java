package D0;

import B0.C0062l;

/* renamed from: D0.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0137t extends S {
    @Override // B0.E
    public final int R(int r42) {
        I.v r02 = this.f1177q.f1242q.r();
        B0.F r12 = r02.L();
        F r03 = (F) r02.f2902b;
        return r12.e((d0) r03.f1052B.f1203d, r03.l(), r42);
    }

    @Override // B0.E
    public final int T(int r42) {
        I.v r02 = this.f1177q.f1242q.r();
        B0.F r12 = r02.L();
        F r03 = (F) r02.f2902b;
        return r12.c((d0) r03.f1052B.f1203d, r03.l(), r42);
    }

    @Override // B0.E
    public final int U(int r42) {
        I.v r02 = this.f1177q.f1242q.r();
        B0.F r12 = r02.L();
        F r03 = (F) r02.f2902b;
        return r12.d((d0) r03.f1052B.f1203d, r03.l(), r42);
    }

    @Override // B0.E
    public final B0.O a(long r7) {
        d0(r7);
        d0 r02 = this.f1177q;
        U.d r12 = r02.f1242q.w();
        int r22 = r12.f6956c;
        if (r22 <= 0) goto L7;
        Object[] r13 = r12.f6954a;
        int r32 = 0;
    L5:
        K r42 = ((F) r13[r32]).f1053C.f1162s;
        kotlin.jvm.internal.l.d(r42);
        r42.f1103n = 3;
        r32 = r32 + 1;
        if (r32 < r22) goto L5;
    L7:
        F r03 = r02.f1242q;
        S.r0(this, r03.f1077u.i(this, r03.l(), r7));
        return this;
    }

    @Override // B0.E
    public final int c(int r42) {
        I.v r02 = this.f1177q.f1242q.r();
        B0.F r12 = r02.L();
        F r03 = (F) r02.f2902b;
        return r12.j((d0) r03.f1052B.f1203d, r03.l(), r42);
    }

    @Override // D0.Q
    public final int e0(C0062l r7) {
        K r02 = this.f1177q.f1242q.f1053C.f1162s;
        kotlin.jvm.internal.l.d(r02);
        boolean r12 = r02.f1104o;
        G r32 = r02.f1111v;
        if (r12 == true) goto L10;
        N r13 = r02.f1099C;
        if (r13.f1148c != 2) goto L9;
        r32.f1088f = true;
        if (r32.f1084b == false) goto L10;
        r13.f1152h = true;
        r13.f1153i = true;
        goto L10
    L9:
        r32.g = true;
    L10:
        C0137t r14 = r02.l().f1319P;
        if (r14 == null) goto L14;
        r14.f1173m = true;
    L14:
        r02.v();
        C0137t r03 = r02.l().f1319P;
        if (r03 == null) goto L18;
        r03.f1173m = false;
    L18:
        Integer r04 = (Integer) r32.f1090i.get(r7);
        if (r04 == null) goto L21;
        int r05 = r04.intValue();
    L22:
        Integer r15 = Integer.valueOf(r05);
        this.f1182v.put(r7, r15);
        return r05;
    L21:
        r05 = Integer.MIN_VALUE;
        goto L22
    }

    @Override // D0.S
    public final void s0() {
        K r02 = this.f1177q.f1242q.f1053C.f1162s;
        kotlin.jvm.internal.l.d(r02);
        r02.k0();
    }
}
