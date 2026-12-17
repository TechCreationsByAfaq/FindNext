package c0;

import A.C0016j;
import B.C0045n;
import B.O;
import B3.C0091p;
import S.C0464d;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import p5.AbstractC1545k;

/* loaded from: classes.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    public final kotlin.jvm.internal.m f9721a;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicReference f9722b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f9723c;

    /* renamed from: d, reason: collision with root package name */
    public final C0016j f9724d;

    /* renamed from: e, reason: collision with root package name */
    public final C0045n f9725e;

    /* renamed from: f, reason: collision with root package name */
    public final U.d f9726f;
    public C0091p g;

    /* renamed from: h, reason: collision with root package name */
    public u f9727h;

    /* renamed from: i, reason: collision with root package name */
    public long f9728i;

    /* JADX WARN: Multi-variable type inference failed */
    public v(B5.c r32) {
        this.f9721a = (kotlin.jvm.internal.m) r32;
        this.f9722b = new AtomicReference(null);
        this.f9724d = new C0016j(this, 14);
        this.f9725e = new C0045n(this, 29);
        this.f9726f = new U.d(new u[16]);
        this.f9728i = -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean a(v r10) {
        U.d r02 = r10.f9726f;
        monitor-enter(r02);
        boolean r12 = r10.f9723c;     // Catch: Throwable -> L56
        monitor-exit(r02);
        if (r12 == true) goto L73;
        boolean r13 = false;
    L10:
        AtomicReference r22 = r10.f9722b;
        Object r32 = r22.get();
        Set r42 = null;
        List r43 = null;
        r43 = null;
        if (r32 == null) goto L28;
        if ((r32 instanceof Set) == false) goto L18;
        Set r7 = (Set) r32;
    L16:
        List r6 = r43;
    L26:
        if (r22.compareAndSet(r32, r6) == true) goto L27;
        if (r22.get() == r32) goto L26;
    L27:
        r42 = r7;
        goto L28
    L18:
        if ((r32 instanceof List) == false) goto L54;
        List r62 = (List) r32;
        r7 = (Set) r62.get(0);
        if (r62.size() != 2) goto L23;
        r43 = r62.get(1);
        goto L16
    L23:
        if (r62.size() <= 2) goto L16;
        r43 = r62.subList(1, r62.size());
        goto L16
    L54:
        C0464d.y("Unexpected notification");
        throw null;
    L28:
        if (r42 == null) goto L30;
        U.d r23 = r10.f9726f;
        monitor-enter(r23);
        U.d r33 = r10.f9726f;     // Catch: Throwable -> L45
        int r63 = r33.f6956c;     // Catch: Throwable -> L45
        if (r63 <= 0) goto L47;
        Object[] r34 = r33.f6954a;     // Catch: Throwable -> L45
        int r72 = 0;
    L37:
        if (((u) r34[r72]).b(r42) == true) goto L41;
        if (r13 == true) goto L41;
        r13 = false;
    L42:
        r72 = r72 + 1;
        if (r72 < r63) goto L37;
    L41:
        r13 = true;
    L47:
        monitor-exit(r23);
    L45:
        th = move-exception;
        throw th;
    L30:
        return r13;
    L73:
        return false;
    L56:
        th = move-exception;
        throw th;
    }

    public final void b() {
        U.d r02 = this.f9726f;
        monitor-enter(r02);
        U.d r12 = this.f9726f;     // Catch: Throwable -> L11
        int r22 = r12.f6956c;     // Catch: Throwable -> L11
        if (r22 <= 0) goto L13;
        Object[] r13 = r12.f6954a;     // Catch: Throwable -> L11
        int r32 = 0;
    L7:
        u r42 = (u) r13[r32];     // Catch: Throwable -> L11
        ((r.z) r42.f9715e.f877b).a();     // Catch: Throwable -> L11
        r42.f9716f.a();     // Catch: Throwable -> L11
        ((r.z) r42.f9719k.f877b).a();     // Catch: Throwable -> L11
        r42.f9720l.clear();     // Catch: Throwable -> L11
        r32 = r32 + 1;
        if (r32 < r22) goto L7;
    L13:
        monitor-exit(r02);
        return;
    L11:
        th = move-exception;
        throw th;
    }

    public final void c(Object r9, B5.c r10, B5.a r11) {
        U.d r02 = this.f9726f;
        monitor-enter(r02);
        U.d r12 = this.f9726f;     // Catch: Throwable -> L30
        int r22 = r12.f6956c;     // Catch: Throwable -> L30
        if (r22 <= 0) goto L12;
        Object[] r42 = r12.f6954a;     // Catch: Throwable -> L30
        int r52 = 0;
    L7:
        Object r6 = r42[r52];     // Catch: Throwable -> L30
        if (((u) r6).f9711a == r10) goto L13;
        r52 = r52 + 1;     // Catch: Throwable -> L30
        if (r52 < r22) goto L7;
    L13:
        u r62 = (u) r6;     // Catch: Throwable -> L30
        if (r62 != null) goto L16;
        kotlin.jvm.internal.l.e(r10, "null cannot be cast to non-null type kotlin.Function1<kotlin.Any, kotlin.Unit>");     // Catch: Throwable -> L30
        kotlin.jvm.internal.A.d(1, r10);     // Catch: Throwable -> L30
        r62 = new u(r10);     // Catch: Throwable -> L30
        r12.b(r62);     // Catch: Throwable -> L30
    L16:
        monitor-exit(r02);
        u r102 = this.f9727h;
        long r03 = this.f9728i;
        if (r03 != (-1)) goto L20;
    L35:
        this.f9727h = r62;     // Catch: Throwable -> L27
        this.f9728i = C0464d.B();     // Catch: Throwable -> L27
        r62.a(r9, this.f9725e, r11);     // Catch: Throwable -> L27
        this.f9727h = r102;
        this.f9728i = r03;
        return;
    L27:
        th = move-exception;
        this.f9727h = r102;
        this.f9728i = r03;
        throw th;
    L20:
        if (r03 == C0464d.B()) goto L35;
        C0464d.U("Detected multithreaded access to SnapshotStateObserver: previousThreadId=" + r03 + "), currentThread={id=" + C0464d.B() + ", name=" + Thread.currentThread().getName() + "}. Note that observation on multiple threads in layout/draw is not supported. Make sure your measure/layout/draw for each Owner (AndroidComposeView) is executed on the same thread.");
        throw null;
    L12:
        r6 = null;
    L30:
        th = move-exception;
        throw th;
    }

    public final void d() {
        C0016j r02 = this.f9724d;
        O r12 = m.f9688a;
        m.f(l.f9686c);
        Object r13 = m.f9689b;
        monitor-enter(r13);
        m.g = AbstractC1545k.D0((List) m.g, r02);     // Catch: Throwable -> L8
        monitor-exit(r13);
        this.g = new C0091p(r02);
        return;
    L8:
        th = move-exception;
        throw th;
    }
}
