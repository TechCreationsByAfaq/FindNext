package f5;

import B3.RunnableC0078c;
import Y5.B;
import e5.V1;
import java.io.IOException;
import java.net.Socket;
import m5.AbstractC1379b;

/* renamed from: f5.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1116c implements Y5.x {

    /* renamed from: a, reason: collision with root package name */
    public final Object f11966a;

    /* renamed from: b, reason: collision with root package name */
    public final Y5.g f11967b;

    /* renamed from: c, reason: collision with root package name */
    public final V1 f11968c;

    /* renamed from: d, reason: collision with root package name */
    public final n f11969d;

    /* renamed from: e, reason: collision with root package name */
    public final int f11970e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f11971f;

    /* renamed from: l, reason: collision with root package name */
    public boolean f11972l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f11973m;

    /* renamed from: n, reason: collision with root package name */
    public Y5.c f11974n;

    /* renamed from: o, reason: collision with root package name */
    public Socket f11975o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f11976p;

    /* renamed from: q, reason: collision with root package name */
    public int f11977q;

    /* renamed from: r, reason: collision with root package name */
    public int f11978r;

    public C1116c(V1 r22, n r32) {
        this.f11966a = new Object();
        this.f11967b = new Y5.g();
        this.f11971f = false;
        this.f11972l = false;
        this.f11973m = false;
        v0.c.t(r22, "executor");
        this.f11968c = r22;
        this.f11969d = r32;
        this.f11970e = 10000;
    }

    @Override // Y5.x
    public final B a() {
        return B.f7529d;
    }

    public final void b(Y5.c r32, Socket r42) {
        if (this.f11974n != null) goto L5;
        boolean r02 = true;
    L6:
        v0.c.z("AsyncSink's becomeConnected should only be called once.", r02);
        this.f11974n = r32;
        this.f11975o = r42;
        return;
    L5:
        r02 = false;
        goto L6
    }

    @Override // Y5.x, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f11973m == false) goto L5;
        return;
    L5:
        this.f11973m = true;
        RunnableC0078c r02 = new RunnableC0078c(this, 20);
        this.f11968c.execute(r02);
    }

    @Override // Y5.x, java.io.Flushable
    public final void flush() {
        if (this.f11973m == true) goto L30;
        AbstractC1379b.c();
        Object r02 = this.f11966a;     // Catch: Throwable -> L20
        monitor-enter(r02);     // Catch: Throwable -> L20
    L12:
        th = move-exception;
        throw th;     // Catch: Throwable -> L20
    L8:
        if (this.f11972l == false) goto L15;
        monitor-exit(r02);     // Catch: Throwable -> L12
        AbstractC1379b.f13436a.getClass();
        return;
    L15:
        this.f11972l = true;     // Catch: Throwable -> L12
        monitor-exit(r02);     // Catch: Throwable -> L12
        this.f11968c.execute(new C1114a(this, 1));     // Catch: Throwable -> L20
        AbstractC1379b.f13436a.getClass();
        return;
    L20:
        th = move-exception;
        AbstractC1379b.f13436a.getClass();     // Catch: Throwable -> L26
    L28:
        throw th;
    L26:
        th = move-exception;
        th.addSuppressed(th);
        goto L28
    L30:
        throw new IOException("closed");
    }

    @Override // Y5.x
    public final void i(long r7, Y5.g r9) {
        if (this.f11973m == true) goto L46;
        AbstractC1379b.c();
        Object r02 = this.f11966a;     // Catch: Throwable -> L26
        monitor-enter(r02);     // Catch: Throwable -> L26
        this.f11967b.i(r7, r9);     // Catch: Throwable -> L12
        int r72 = this.f11978r + this.f11977q;     // Catch: Throwable -> L12
        this.f11978r = r72;     // Catch: Throwable -> L12
        boolean r8 = false;
        this.f11977q = 0;     // Catch: Throwable -> L12
        if (this.f11976p == true) goto L15;
        if (r72 <= this.f11970e) goto L15;
        this.f11976p = true;     // Catch: Throwable -> L12
        r8 = true;
    L22:
        monitor-exit(r02);     // Catch: Throwable -> L12
        if (r8 == true) goto L47;
        this.f11968c.execute(new C1114a(this, 0));     // Catch: Throwable -> L26
        AbstractC1379b.f13436a.getClass();
        return;
    L47:
        this.f11975o.close();     // Catch: Throwable -> L26 IOException -> L28
    L30:
        AbstractC1379b.f13436a.getClass();
        return;
    L28:
        e = move-exception;
        this.f11969d.q(e);     // Catch: Throwable -> L26
    L15:
        if (this.f11971f == false) goto L17;
    L35:
        monitor-exit(r02);     // Catch: Throwable -> L12
        AbstractC1379b.f13436a.getClass();
        return;
    L17:
        if (this.f11972l == true) goto L35;
        if (this.f11967b.d() <= 0) goto L35;
        this.f11971f = true;     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;     // Catch: Throwable -> L26
    L26:
        th = move-exception;
        AbstractC1379b.f13436a.getClass();     // Catch: Throwable -> L42
    L44:
        throw th;
    L42:
        th = move-exception;
        th.addSuppressed(th);
        goto L44
    L46:
        throw new IOException("closed");
    }
}
