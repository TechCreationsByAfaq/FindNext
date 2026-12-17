package e5;

import c5.EnumC0823k;
import c5.InterfaceC0809C;

/* renamed from: e5.k0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC1054k0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11715a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1077s0 f11716b;

    public /* synthetic */ RunnableC1054k0(C1077s0 r12, int r22) {
        this.f11715a = r22;
        this.f11716b = r12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch(this.f11715a) {
            case 0: goto L10;
            case 1: goto L7;
            default: goto L4;
        };
    L4:
        C1077s0 r02 = this.f11716b;
        r02.f11796i.m(2, "Terminated");
        Q0 r12 = (Q0) r02.f11792d.f11681c;
        r12.j.f11409D.remove(r02);
        R0 r13 = r12.j;
        InterfaceC0809C r03 = (InterfaceC0809C) r13.f11421S.f9873b.remove(Long.valueOf(r02.b().f9879c));
        R0.A(r13);
        return;
    L10:
        C1077s0 r14 = this.f11716b;
        r14.f11802p = null;
        r14.f11796i.m(2, "CONNECTING after backoff");
        C1077s0.g(r14, EnumC0823k.f9998a);
        C1077s0.h(r14);
        return;
    L7:
        if (this.f11716b.f11809w.f10006a != EnumC0823k.f10001d) goto L12;
        this.f11716b.f11796i.m(2, "CONNECTING as requested");
        C1077s0.g(this.f11716b, EnumC0823k.f9998a);
        C1077s0.h(this.f11716b);
        return;
    }
}
