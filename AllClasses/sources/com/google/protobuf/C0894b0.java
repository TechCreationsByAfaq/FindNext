package com.google.protobuf;

import java.util.Iterator;
import java.util.Map;

/* renamed from: com.google.protobuf.b0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0894b0 {
    public static Y a(Object r02) {
        return ((Z) r02).f10785a;
    }

    public static C0892a0 b(Object r02) {
        return (C0892a0) r02;
    }

    public static int c(int r52, Object r6, Object r7) {
        C0892a0 r62 = (C0892a0) r6;
        Z r72 = (Z) r7;
        int r12 = 0;
        if (r62.isEmpty() == true) goto L9;
        Iterator r63 = r62.entrySet().iterator();
    L7:
        if (r63.hasNext() == false) goto L9;
        Map.Entry r02 = (Map.Entry) r63.next();
        Object r22 = r02.getKey();
        Object r03 = r02.getValue();
        r72.getClass();
        int r32 = r.p0(r52);
        int r04 = Z.a(r72.f10785a, r22, r03);
        r12 = r12 + ((r.r0(r04) + r04) + r32);
    L9:
        return r12;
    }

    public static boolean d(Object r02) {
        return !((C0892a0) r02).f10788a;
    }

    public static C0892a0 e(Object r12, Object r22) {
        C0892a0 r13 = (C0892a0) r12;
        C0892a0 r23 = (C0892a0) r22;
        if (r23.isEmpty() == false) goto L5;
    L10:
        return r13;
    L5:
        if (r13.f10788a == true) goto L7;
        r13 = r13.g();
    L7:
        r13.f();
        if (r23.isEmpty() == true) goto L10;
        r13.putAll(r23);
        goto L10
    }

    public static C0892a0 f() {
        return C0892a0.f10787b.g();
    }

    public static void g(Object r12) {
        ((C0892a0) r12).f10788a = false;
    }
}
