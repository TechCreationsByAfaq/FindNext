package com.google.protobuf;

import K.C0272m;

/* loaded from: classes.dex */
public final class D0 {
    public static C0 a(Object r22) {
        D r23 = (D) r22;
        C0 r02 = r23.unknownFields;
        if (r02 != C0.f10710f) goto L6;
        C0 r03 = C0.c();
        r23.unknownFields = r03;
        return r03;
    L6:
        return r02;
    }

    public static void b(Object r12) {
        C0 r13 = ((D) r12).unknownFields;
        if (r13.f10715e == false) goto L6;
        r13.f10715e = false;
        return;
    }

    public static boolean c(int r8, C0272m r9, Object r10) {
        int r02 = r9.f3276b;
        int r12 = r02 >>> 3;
        int r03 = r02 & 7;
        AbstractC0919o r52 = (AbstractC0919o) r9.f3279e;
        if (r03 == 0) goto L38;
        if (r03 != 1) goto L6;
        r9.U(1);
        ((C0) r10).d((r12 << 3) | 1, Long.valueOf(r52.n()));
        return true;
    L6:
        if (r03 == 2) goto L34;
        if (r03 != 3) goto L9;
        C0 r04 = C0.c();
        int r13 = r12 << 3;
        int r53 = r13 | 4;
        int r82 = r8 + 1;
        if (r82 >= 100) goto L33;
    L20:
        if (r9.c() == Integer.MAX_VALUE) goto L24;
        if (c(r82, r9, r04) == true) goto L20;
    L24:
        if (r53 != r9.f3276b) goto L31;
        if (r04.f10715e == false) goto L28;
        r04.f10715e = false;
    L28:
        ((C0) r10).d(r13 | 3, r04);
        return true;
    L31:
        throw M.a();
    L33:
        throw new M("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    L9:
        if (r03 != 4) goto L11;
        return false;
    L11:
        if (r03 != 5) goto L15;
        r9.U(5);
        ((C0) r10).d(5 | (r12 << 3), Integer.valueOf(r52.m()));
        return true;
    L15:
        throw M.d();
    L34:
        AbstractC0911k r83 = r9.m();
        ((C0) r10).d((r12 << 3) | 2, r83);
        return true;
    L38:
        r9.U(0);
        ((C0) r10).d(r12 << 3, Long.valueOf(r52.q()));
        return true;
    }
}
