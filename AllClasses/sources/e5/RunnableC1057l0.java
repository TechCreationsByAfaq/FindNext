package e5;

import c5.EnumC0823k;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: e5.l0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC1057l0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11727a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c5.j0 f11728b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1077s0 f11729c;

    public /* synthetic */ RunnableC1057l0(C1077s0 r12, c5.j0 r22, int r32) {
        this.f11727a = r32;
        this.f11729c = r12;
        this.f11728b = r22;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch(this.f11727a) {
            case 0: goto L9;
            default: goto L4;
        };
    L4:
        Iterator r02 = new ArrayList(this.f11729c.f11805s).iterator();
    L6:
        if (r02.hasNext() == false) goto L8;
        ((Z0) r02.next()).a(this.f11728b);
        goto L6
    L8:
        return;
    L9:
        EnumC0823k r03 = this.f11729c.f11809w.f10006a;
        EnumC0823k r12 = EnumC0823k.f10002e;
        if (r03 == r12) goto L28;
        C1077s0 r04 = this.f11729c;
        r04.f11810x = this.f11728b;
        C1066o0 r05 = r04.f11808v;
        C1077s0 r22 = this.f11729c;
        C1066o0 r32 = r22.f11807u;
        r22.f11808v = null;
        C1077s0 r23 = this.f11729c;
        r23.f11807u = null;
        C1077s0.g(r23, r12);
        this.f11729c.f11798l.d();
        if (this.f11729c.f11805s.isEmpty() == false) goto L15;
        C1077s0 r13 = this.f11729c;
        r13.getClass();
        RunnableC1054k0 r24 = new RunnableC1054k0(r13, 2);
        r13.f11797k.execute(r24);
    L15:
        C1077s0 r14 = this.f11729c;
        r14.f11797k.d();
        c5.p0 r25 = r14.f11802p;
        if (r25 == null) goto L18;
        r25.c();
        r14.f11802p = null;
        r14.f11800n = null;
    L18:
        c5.p0 r15 = this.f11729c.f11803q;
        if (r15 == null) goto L21;
        r15.c();
        this.f11729c.f11804r.f(this.f11728b);
        C1077s0 r16 = this.f11729c;
        r16.f11803q = null;
        r16.f11804r = null;
    L21:
        if (r05 == null) goto L23;
        r05.f(this.f11728b);
    L23:
        if (r32 == null) goto L27;
        r32.f(this.f11728b);
        return;
    L27:
        return;
    }
}
