package e5;

import B3.C0092q;
import B3.RunnableC0078c;
import c5.AbstractC0816d;
import c5.AbstractC0834w;
import c5.C0810D;
import c5.C0814b;
import c5.C0837z;
import c5.EnumC0836y;
import c5.InterfaceC0809C;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class Q0 extends AbstractC0834w {

    /* renamed from: a, reason: collision with root package name */
    public final c5.H f11387a;

    /* renamed from: b, reason: collision with root package name */
    public final C0810D f11388b;

    /* renamed from: c, reason: collision with root package name */
    public final C1056l f11389c;

    /* renamed from: d, reason: collision with root package name */
    public final C1062n f11390d;

    /* renamed from: e, reason: collision with root package name */
    public List f11391e;

    /* renamed from: f, reason: collision with root package name */
    public C1077s0 f11392f;
    public boolean g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f11393h;

    /* renamed from: i, reason: collision with root package name */
    public c5.p0 f11394i;
    public final /* synthetic */ R0 j;

    public Q0(R0 r7, c5.H r8) {
        this.j = r7;
        List r02 = r8.f9885b;
        this.f11391e = r02;
        r7.getClass();
        this.f11387a = r8;
        C0810D r12 = new C0810D("Subchannel", r7.f11452w.f11377e, C0810D.f9876d.incrementAndGet());
        this.f11388b = r12;
        e2 r72 = r7.f11444o;
        C1062n r82 = new C1062n(r12, r72.e(), "Subchannel for " + r02);
        this.f11390d = r82;
        this.f11389c = new C1056l(r82, r72);
    }

    @Override // c5.AbstractC0834w
    public final List b() {
        this.j.f11445p.d();
        v0.c.z("not started", this.g);
        return this.f11391e;
    }

    @Override // c5.AbstractC0834w
    public final C0814b c() {
        return this.f11387a.f9886c;
    }

    @Override // c5.AbstractC0834w
    public final AbstractC0816d d() {
        return this.f11389c;
    }

    @Override // c5.AbstractC0834w
    public final Object e() {
        v0.c.z("Subchannel is not started", this.g);
        return this.f11392f;
    }

    @Override // c5.AbstractC0834w
    public final void m() {
        this.j.f11445p.d();
        v0.c.z("not started", this.g);
        C1077s0 r02 = this.f11392f;
        if (r02.f11808v != null) goto L7;
        r02.f11797k.execute(new RunnableC1054k0(r02, 1));
        return;
    }

    @Override // c5.AbstractC0834w
    public final void n() {
        R0 r02 = this.j;
        r02.f11445p.d();
        if (this.f11392f != null) goto L7;
        this.f11393h = true;
        return;
    L7:
        if (this.f11393h == true) goto L9;
        this.f11393h = true;
    L16:
        if (r02.L == true) goto L19;
        A0 r32 = new A0(new RunnableC0078c(this, 14));
        TimeUnit r6 = TimeUnit.SECONDS;
        ScheduledExecutorService r7 = r02.f11439i.f11713a.f11993d;
        this.f11394i = r02.f11445p.c(r32, 5, r6, r7);
        return;
    L19:
        C1077s0 r03 = this.f11392f;
        c5.j0 r12 = R0.f11401j0;
        r03.getClass();
        RunnableC1057l0 r22 = new RunnableC1057l0(r03, r12, 0);
        r03.f11797k.execute(r22);
        return;
    L9:
        if (r02.L == false) goto L13;
        c5.p0 r13 = this.f11394i;
        if (r13 == null) goto L21;
        r13.c();
        this.f11394i = null;
        goto L16
    L21:
        return;
    }

    @Override // c5.AbstractC0834w
    public final void o(c5.L r22) {
        R0 r12 = this.j;
        r12.f11445p.d();
        v0.c.z("already started", !this.g);
        v0.c.z("already shutdown", !this.f11393h);
        v0.c.z("Channel is being terminated", !r12.L);
        this.g = true;
        List r6 = this.f11387a.f9885b;
        String r7 = r12.f11452w.f11377e;
        C1053k r9 = r12.f11439i;
        ScheduledExecutorService r10 = r9.f11713a.f11993d;
        g2 r13 = new g2(3, this, r22);
        r12.f11417O.getClass();
        C0092q r15 = new C0092q();
        ArrayList r32 = r12.f11453x;
        C1077s0 r23 = new C1077s0(r6, r7, r12.f11451v, r9, r10, r12.f11448s, r12.f11445p, r13, r12.f11421S, r15, this.f11390d, this.f11388b, this.f11389c, r32);
        r12.f11419Q.b(new C0837z("Child Subchannel started", EnumC0836y.f10057a, r12.f11444o.e(), r23));
        this.f11392f = r23;
        InterfaceC0809C r33 = (InterfaceC0809C) r12.f11421S.f9873b.put(Long.valueOf(r23.b().f9879c), r23);
        r12.f11409D.add(r23);
    }

    @Override // c5.AbstractC0834w
    public final void p(List r52) {
        this.j.f11445p.d();
        this.f11391e = r52;
        C1077s0 r02 = this.f11392f;
        r02.getClass();
        Iterator r12 = r52.iterator();
    L4:
        if (r12.hasNext() == false) goto L6;
        v0.c.t(r12.next(), "newAddressGroups contains null entry");
        goto L4
    L6:
        v0.c.p("newAddressGroups is empty", !r52.isEmpty());
        r02.f11797k.execute(new D(14, r02, Collections.unmodifiableList(new ArrayList(r52))));
    }

    public final String toString() {
        return this.f11388b.toString();
    }
}
