package I1;

import A.AbstractC0028w;
import B3.C0093s;
import B3.G;
import B3.RunnableC0079d;
import T3.A;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import m5.C1380c;
import o1.AbstractC1490b;
import o1.C1494f;

/* loaded from: classes.dex */
public final class r implements i {

    /* renamed from: a, reason: collision with root package name */
    public final Context f2966a;

    /* renamed from: b, reason: collision with root package name */
    public final G f2967b;

    /* renamed from: c, reason: collision with root package name */
    public final C1380c f2968c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f2969d;

    /* renamed from: e, reason: collision with root package name */
    public Handler f2970e;

    /* renamed from: f, reason: collision with root package name */
    public ThreadPoolExecutor f2971f;

    /* renamed from: l, reason: collision with root package name */
    public ThreadPoolExecutor f2972l;

    /* renamed from: m, reason: collision with root package name */
    public A f2973m;

    public r(Context r32, G r42) {
        C1380c r02 = s.f2974d;
        this.f2969d = new Object();
        A.q(r32, "Context cannot be null");
        this.f2966a = r32.getApplicationContext();
        this.f2967b = r42;
        this.f2968c = r02;
    }

    @Override // I1.i
    public final void a(A r22) {
        Object r02 = this.f2969d;
        monitor-enter(r02);
        this.f2973m = r22;     // Catch: Throwable -> L8
        monitor-exit(r02);     // Catch: Throwable -> L8
        c();
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public final void b() {
        Object r02 = this.f2969d;
        monitor-enter(r02);
        this.f2973m = null;     // Catch: Throwable -> L8
        Handler r22 = this.f2970e;     // Catch: Throwable -> L8
        if (r22 == null) goto L10;
        r22.removeCallbacks(null);     // Catch: Throwable -> L8
    L10:
        this.f2970e = null;     // Catch: Throwable -> L8
        ThreadPoolExecutor r23 = this.f2972l;     // Catch: Throwable -> L8
        if (r23 == null) goto L13;
        r23.shutdown();     // Catch: Throwable -> L8
    L13:
        this.f2971f = null;     // Catch: Throwable -> L8
        this.f2972l = null;     // Catch: Throwable -> L8
        monitor-exit(r02);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public final void c() {
        Object r02 = this.f2969d;
        monitor-enter(r02);
    L8:
        th = move-exception;
        throw th;
    L5:
        if (this.f2973m != null) goto L11;
        monitor-exit(r02);     // Catch: Throwable -> L8
        return;
    L11:
        if (this.f2971f != null) goto L13;
        a r9 = new a("emojiCompat");     // Catch: Throwable -> L8
        ThreadPoolExecutor r12 = new ThreadPoolExecutor(0, 1, 15, TimeUnit.SECONDS, new LinkedBlockingDeque(), r9);     // Catch: Throwable -> L8
        r12.allowCoreThreadTimeOut(true);     // Catch: Throwable -> L8
        this.f2972l = r12;     // Catch: Throwable -> L8
        this.f2971f = r12;     // Catch: Throwable -> L8
    L13:
        this.f2971f.execute(new RunnableC0079d(this, 6));     // Catch: Throwable -> L8
        monitor-exit(r02);     // Catch: Throwable -> L8
    }

    public final C1494f d() {
        C1380c r02 = this.f2968c;     // Catch: PackageManager.NameNotFoundException -> L15
        Context r12 = this.f2966a;     // Catch: PackageManager.NameNotFoundException -> L15
        G r22 = this.f2967b;     // Catch: PackageManager.NameNotFoundException -> L15
        r02.getClass();     // Catch: PackageManager.NameNotFoundException -> L15
        C0093s r03 = AbstractC1490b.a(r12, r22);     // Catch: PackageManager.NameNotFoundException -> L15
        int r13 = r03.f657b;
        if (r13 != 0) goto L14;
        C1494f[] r04 = (C1494f[]) r03.f658c;
        if (r04 == null) goto L12;
        if (r04.length == 0) goto L12;
        return r04[0];
    L12:
        throw new RuntimeException("fetchFonts failed (empty result)");
    L14:
        throw new RuntimeException(AbstractC0028w.o("fetchFonts failed (", r13, ")"));
    L15:
        e = move-exception;
        throw new RuntimeException("provider not found", e);
    }
}
