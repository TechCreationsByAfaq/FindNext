package e5;

import B3.C0095u;
import B3.C0096v;
import c5.AbstractC0819g;
import c5.C0815c;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: e5.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1050j extends Y {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC1020A f11701a;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicInteger f11702b;

    /* renamed from: c, reason: collision with root package name */
    public volatile c5.j0 f11703c;

    /* renamed from: d, reason: collision with root package name */
    public c5.j0 f11704d;

    /* renamed from: e, reason: collision with root package name */
    public c5.j0 f11705e;

    /* renamed from: f, reason: collision with root package name */
    public final L3.c f11706f;
    public final /* synthetic */ C1053k g;

    public C1050j(C1053k r12, InterfaceC1020A r22, String r32) {
        this.g = r12;
        this.f11702b = new AtomicInteger(-2147483647);
        this.f11706f = new L3.c(this, 15);
        v0.c.t(r22, "delegate");
        this.f11701a = r22;
    }

    public static void h(C1050j r32) {
        monitor-enter(r32);
    L7:
        th = move-exception;
        throw th;
    L4:
        if (r32.f11702b.get() == 0) goto L9;
        monitor-exit(r32);     // Catch: Throwable -> L7
        return;
    L9:
        c5.j0 r02 = r32.f11704d;     // Catch: Throwable -> L7
        c5.j0 r12 = r32.f11705e;     // Catch: Throwable -> L7
        r32.f11704d = null;     // Catch: Throwable -> L7
        r32.f11705e = null;     // Catch: Throwable -> L7
        monitor-exit(r32);     // Catch: Throwable -> L7
        if (r02 == null) goto L13;
        super.f(r02);
    L13:
        if (r12 == null) goto L20;
        super.a(r12);
        return;
    }

    @Override // e5.Y, e5.Z0
    public final void a(c5.j0 r32) {
        v0.c.t(r32, "status");
        monitor-enter(this);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (this.f11702b.get() >= 0) goto L10;
        this.f11703c = r32;     // Catch: Throwable -> L7
        this.f11702b.addAndGet(com.google.android.gms.common.api.f.API_PRIORITY_OTHER);     // Catch: Throwable -> L7
    L14:
        if (this.f11702b.get() == 0) goto L18;
        this.f11705e = r32;     // Catch: Throwable -> L7
        monitor-exit(this);     // Catch: Throwable -> L7
        return;
    L18:
        monitor-exit(this);     // Catch: Throwable -> L7
        super.a(r32);
        return;
    L10:
        if (this.f11705e == null) goto L14;
        monitor-exit(this);     // Catch: Throwable -> L7
    }

    @Override // e5.InterfaceC1088w
    public final InterfaceC1079t c(C.G r10, c5.Z r11, C0815c r12, AbstractC0819g[] r13) {
        C0096v r02 = r12.f9937c;
        if (r02 != null) goto L5;
        this.g.getClass();
        r02 = null;
    L6:
        if (r02 == null) goto L32;
        B3.L r8 = new B3.L(this.f11701a, r10, r11, r12, this.f11706f, r13);
        if (this.f11702b.incrementAndGet() <= 0) goto L37;
        C1050j r102 = (C1050j) this.f11706f.f3528b;
        if (r102.f11702b.decrementAndGet() != 0) goto L13;
        h(r102);
    L13:
        return new W(this.f11703c, r13);
    L37:
        I0 r103 = this.g.f11714b;     // Catch: Throwable -> L16
        Task r104 = r02.f671a.b0();     // Catch: Throwable -> L16
        Task r112 = r02.f672b.b0();     // Catch: Throwable -> L16
        Tasks.whenAll(new Task[]{r104, r112}).addOnCompleteListener(C3.p.f946b, new C0095u(r104, r8, r112));     // Catch: Throwable -> L16
    L18:
        Object r03 = r8.f557i;
        monitor-enter(r03);
        InterfaceC1079t r105 = (InterfaceC1079t) r8.j;     // Catch: Throwable -> L25
        if (r105 != null) goto L27;
        r105 = new O();     // Catch: Throwable -> L25
        r8.f558k = r105;     // Catch: Throwable -> L25
        r8.j = r105;     // Catch: Throwable -> L25
        monitor-exit(r03);     // Catch: Throwable -> L25
    L28:
        return r105;
    L27:
        monitor-exit(r03);     // Catch: Throwable -> L25
    L25:
        th = move-exception;
        throw th;
    L16:
        th = move-exception;
        r8.b(c5.j0.j.g("Credentials should use fail() instead of throwing exceptions").f(th));
        goto L18
    L32:
        if (this.f11702b.get() < 0) goto L36;
        return new W(this.f11703c, r13);
    L36:
        return this.f11701a.c(r10, r11, r12, r13);
    L5:
        this.g.getClass();
        goto L6
    }

    @Override // e5.Y, e5.Z0
    public final void f(c5.j0 r32) {
        v0.c.t(r32, "status");
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (this.f11702b.get() >= 0) goto L16;
        this.f11703c = r32;     // Catch: Throwable -> L11
        this.f11702b.addAndGet(com.google.android.gms.common.api.f.API_PRIORITY_OTHER);     // Catch: Throwable -> L11
        if (this.f11702b.get() == 0) goto L13;
        this.f11704d = r32;     // Catch: Throwable -> L11
        monitor-exit(this);     // Catch: Throwable -> L11
        return;
    L13:
        monitor-exit(this);     // Catch: Throwable -> L11
        super.f(r32);
        return;
    L16:
        monitor-exit(this);     // Catch: Throwable -> L11
    }

    @Override // e5.Y
    public final InterfaceC1020A g() {
        return this.f11701a;
    }
}
