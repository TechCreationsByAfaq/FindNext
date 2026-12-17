package com.google.protobuf;

import java.util.List;

/* loaded from: classes.dex */
public final class T extends U {
    @Override // com.google.protobuf.U
    public final void a(long r22, Object r42) {
        AbstractC0893b r23 = (AbstractC0893b) ((J) L0.f10729c.k(r22, r42));
        if (r23.f10789a == false) goto L6;
        r23.f10789a = false;
        return;
    }

    @Override // com.google.protobuf.U
    public final void b(Object r52, long r6, Object r8) {
        K0 r02 = L0.f10729c;
        J r12 = (J) r02.k(r6, r52);
        J r82 = (J) r02.k(r6, r8);
        int r03 = r12.size();
        int r22 = r82.size();
        if (r03 <= 0) goto L9;
        if (r22 <= 0) goto L9;
        if (((AbstractC0893b) r12).f10789a == true) goto L8;
        r12 = r12.f(r22 + r03);
    L8:
        r12.addAll(r82);
    L9:
        if (r03 <= 0) goto L11;
        r82 = r12;
    L11:
        L0.s(r52, r6, r82);
    }

    @Override // com.google.protobuf.U
    public final List c(long r32, Object r52) {
        J r02 = (J) L0.f10729c.k(r32, r52);
        if (((AbstractC0893b) r02).f10789a == true) goto L10;
        int r12 = r02.size();
        if (r12 != 0) goto L7;
        int r13 = 10;
    L8:
        J r03 = r02.f(r13);
        L0.s(r52, r32, r03);
        return r03;
    L7:
        r13 = r12 * 2;
        goto L8
    L10:
        return r02;
    }
}
