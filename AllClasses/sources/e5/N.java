package e5;

import B3.RunnableC0078c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class N implements InterfaceC1085v {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC1085v f11346a;

    /* renamed from: b, reason: collision with root package name */
    public volatile boolean f11347b;

    /* renamed from: c, reason: collision with root package name */
    public List f11348c;

    public N(InterfaceC1085v r22) {
        this.f11348c = new ArrayList();
        this.f11346a = r22;
    }

    @Override // e5.InterfaceC1085v
    public final void a() {
        if (this.f11347b == false) goto L5;
        this.f11346a.a();
        return;
    L5:
        d(new RunnableC0078c(this, 10));
    }

    @Override // e5.InterfaceC1085v
    public final void b(c5.Z r32) {
        d(new D(12, this, r32));
    }

    @Override // e5.InterfaceC1085v
    public final void c(L3.c r32) {
        if (this.f11347b == false) goto L5;
        this.f11346a.c(r32);
        return;
    L5:
        d(new D(11, this, r32));
    }

    public final void d(Runnable r22) {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (this.f11347b == true) goto L10;
        this.f11348c.add(r22);     // Catch: Throwable -> L8
        monitor-exit(this);     // Catch: Throwable -> L8
        return;
    L10:
        monitor-exit(this);     // Catch: Throwable -> L8
        r22.run();
    }

    @Override // e5.InterfaceC1085v
    public final void e(c5.j0 r8, EnumC1082u r9, c5.Z r10) {
        d(new RunnableC1023a(this, r8, r9, r10, 1));
    }

    public final void f() {
        List r02 = new ArrayList();
    L3:
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (this.f11348c.isEmpty() == true) goto L6;
        List r12 = this.f11348c;     // Catch: Throwable -> L9
        this.f11348c = r02;     // Catch: Throwable -> L9
        monitor-exit(this);     // Catch: Throwable -> L9
        Iterator r03 = r12.iterator();
    L15:
        if (r03.hasNext() == false) goto L17;
        ((Runnable) r03.next()).run();
        goto L15
    L17:
        r12.clear();
        r02 = r12;
        goto L3
    L6:
        this.f11348c = null;     // Catch: Throwable -> L9
        this.f11347b = true;     // Catch: Throwable -> L9
        monitor-exit(this);     // Catch: Throwable -> L9
    }
}
