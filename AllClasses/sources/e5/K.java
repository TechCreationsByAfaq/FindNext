package e5;

import c5.AbstractC0819g;
import c5.C0810D;
import c5.C0815c;
import c5.C0827o;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class K implements Z0 {

    /* renamed from: a, reason: collision with root package name */
    public final C0810D f11315a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f11316b;

    /* renamed from: c, reason: collision with root package name */
    public final Executor f11317c;

    /* renamed from: d, reason: collision with root package name */
    public final c5.q0 f11318d;

    /* renamed from: e, reason: collision with root package name */
    public I f11319e;

    /* renamed from: f, reason: collision with root package name */
    public I f11320f;
    public I g;

    /* renamed from: h, reason: collision with root package name */
    public x2.i f11321h;

    /* renamed from: i, reason: collision with root package name */
    public Collection f11322i;
    public c5.j0 j;

    /* renamed from: k, reason: collision with root package name */
    public c5.K f11323k;

    /* renamed from: l, reason: collision with root package name */
    public long f11324l;

    public K(Executor r32, c5.q0 r42) {
        this.f11315a = C0810D.a(K.class, null);
        this.f11316b = new Object();
        this.f11322i = new LinkedHashSet();
        this.f11317c = r32;
        this.f11318d = r42;
    }

    @Override // e5.Z0
    public final void a(c5.j0 r7) {
        f(r7);
        Object r02 = this.f11316b;
        monitor-enter(r02);
        Collection r12 = this.f11322i;     // Catch: Throwable -> L7
        I r22 = this.g;     // Catch: Throwable -> L7
        this.g = null;     // Catch: Throwable -> L7
        if (r12.isEmpty() == true) goto L9;
        this.f11322i = Collections.emptyList();     // Catch: Throwable -> L7
    L9:
        monitor-exit(r02);     // Catch: Throwable -> L7
        if (r22 == null) goto L28;
        Iterator r03 = r12.iterator();
    L13:
        if (r03.hasNext() == false) goto L17;
        J r13 = (J) r03.next();
        M r14 = r13.r(new W(r7, EnumC1082u.f11817b, r13.f11308l));
        if (r14 == null) goto L13;
        r14.run();
        goto L13
    L17:
        this.f11318d.execute(r22);
        return;
    L28:
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // c5.InterfaceC0809C
    public final C0810D b() {
        return this.f11315a;
    }

    @Override // e5.InterfaceC1088w
    public final InterfaceC1079t c(C.G r7, c5.Z r8, C0815c r9, AbstractC0819g[] r10) {
        C1073q1 r02 = new C1073q1(r7, r8, r9);     // Catch: Throwable -> L30
        c5.K r72 = null;
        long r12 = -1;
    L3:
        Object r82 = this.f11316b;     // Catch: Throwable -> L30
        monitor-enter(r82);     // Catch: Throwable -> L30
        c5.j0 r32 = this.j;     // Catch: Throwable -> L11
        if (r32 != null) goto L7;
        c5.K r33 = this.f11323k;     // Catch: Throwable -> L11
        if (r33 == null) goto L15;
        if (r72 != null) goto L20;
    L24:
        r12 = this.f11324l;     // Catch: Throwable -> L11
        monitor-exit(r82);     // Catch: Throwable -> L11
        InterfaceC1088w r73 = AbstractC1033d0.f(r33.a(r02), Boolean.TRUE.equals(r9.f9940f));     // Catch: Throwable -> L30
        if (r73 != null) goto L28;
        r72 = r33;
        goto L3
    L28:
        InterfaceC1079t r74 = r73.c(r02.f11763c, r02.f11762b, r02.f11761a, r10);     // Catch: Throwable -> L30
    L9:
        this.f11318d.a();
        return r74;
    L20:
        if (r12 != this.f11324l) goto L24;
        r74 = g(r02, r10);     // Catch: Throwable -> L11
        monitor-exit(r82);     // Catch: Throwable -> L11
        goto L9
    L15:
        r74 = g(r02, r10);     // Catch: Throwable -> L11
        monitor-exit(r82);     // Catch: Throwable -> L11
        goto L9
    L7:
        r74 = new W(r32, EnumC1082u.f11816a, r10);     // Catch: Throwable -> L11
        monitor-exit(r82);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;     // Catch: Throwable -> L30
    L30:
        th = move-exception;
        this.f11318d.a();
        throw th;
    }

    @Override // e5.Z0
    public final Runnable d(Y0 r32) {
        x2.i r33 = (x2.i) r32;
        this.f11321h = r33;
        this.f11319e = new I(r33, 0);
        this.f11320f = new I(r33, 1);
        this.g = new I(r33, 2);
        return null;
    }

    @Override // e5.Z0
    public final void f(c5.j0 r52) {
        Object r02 = this.f11316b;
        monitor-enter(r02);
    L8:
        th = move-exception;
        throw th;
    L5:
        if (this.j == null) goto L10;
        monitor-exit(r02);     // Catch: Throwable -> L8
        return;
    L10:
        this.j = r52;     // Catch: Throwable -> L8
        this.f11318d.b(new D(5, this, r52));     // Catch: Throwable -> L8
        if (h() == true) goto L15;
        I r53 = this.g;     // Catch: Throwable -> L8
        if (r53 == null) goto L15;
        this.f11318d.b(r53);     // Catch: Throwable -> L8
        this.g = null;     // Catch: Throwable -> L8
    L15:
        monitor-exit(r02);     // Catch: Throwable -> L8
        this.f11318d.a();
    }

    public final J g(C1073q1 r42, AbstractC0819g[] r52) {
        J r02 = new J(this, r42, r52);
        this.f11322i.add(r02);
        Object r43 = this.f11316b;
        monitor-enter(r43);
        int r12 = this.f11322i.size();     // Catch: Throwable -> L13
        monitor-exit(r43);     // Catch: Throwable -> L13
        if (r12 != 1) goto L9;
        this.f11318d.b(this.f11319e);
    L9:
        int r44 = r52.length;
        int r13 = 0;
    L10:
        if (r13 >= r44) goto L12;
        r52[r13].a();
        r13 = r13 + 1;
        goto L10
    L12:
        return r02;
    L13:
        th = move-exception;
        throw th;
    }

    public final boolean h() {
        Object r02 = this.f11316b;
        monitor-enter(r02);
        boolean r12 = !this.f11322i.isEmpty();
        monitor-exit(r02);     // Catch: Throwable -> L7
        return r12;
    L7:
        th = move-exception;
        throw th;
    }

    public final void i(c5.K r12) {
        Object r02 = this.f11316b;
        monitor-enter(r02);
        this.f11323k = r12;     // Catch: Throwable -> L51
        this.f11324l++;
        if (r12 != null) goto L7;
    L53:
        monitor-exit(r02);     // Catch: Throwable -> L51
        return;
    L7:
        if (h() == false) goto L53;
        ArrayList r13 = new ArrayList(this.f11322i);     // Catch: Throwable -> L51
        monitor-exit(r02);     // Catch: Throwable -> L51
        ArrayList r03 = new ArrayList();
        Iterator r14 = r13.iterator();
    L13:
        if (r14.hasNext() == false) goto L28;
        J r22 = (J) r14.next();
        c5.I r32 = r12.a(r22.j);
        C0815c r42 = r22.j.f11761a;
        InterfaceC1088w r33 = AbstractC1033d0.f(r32, Boolean.TRUE.equals(r42.f9940f));
        if (r33 == null) goto L13;
        Executor r52 = this.f11317c;
        Executor r43 = r42.f9936b;
        if (r43 == null) goto L19;
        r52 = r43;
    L19:
        C0827o r44 = r22.f11307k;
        C0827o r6 = r44.a();
        C1073q1 r7 = r22.j;     // Catch: Throwable -> L25
        InterfaceC1079t r34 = r33.c(r7.f11763c, r7.f11762b, r7.f11761a, r22.f11308l);     // Catch: Throwable -> L25
        r44.c(r6);
        M r35 = r22.r(r34);
        if (r35 == null) goto L24;
        r52.execute(r35);
    L24:
        r03.add(r22);
    L25:
        th = move-exception;
        r44.c(r6);
        throw th;
    L28:
        Object r122 = this.f11316b;
        monitor-enter(r122);
    L34:
        th = move-exception;
        throw th;
    L31:
        if (h() == true) goto L36;
        monitor-exit(r122);     // Catch: Throwable -> L34
        return;
    L36:
        this.f11322i.removeAll(r03);     // Catch: Throwable -> L34
        if (this.f11322i.isEmpty() == false) goto L40;
        this.f11322i = new LinkedHashSet();     // Catch: Throwable -> L34
    L40:
        if (h() == true) goto L46;
        this.f11318d.b(this.f11320f);     // Catch: Throwable -> L34
        if (this.j == null) goto L46;
        I r04 = this.g;     // Catch: Throwable -> L34
        if (r04 == null) goto L46;
        this.f11318d.b(r04);     // Catch: Throwable -> L34
        this.g = null;     // Catch: Throwable -> L34
    L46:
        monitor-exit(r122);     // Catch: Throwable -> L34
        this.f11318d.a();
        return;
    L51:
        th = move-exception;
        throw th;
    }
}
