package f5;

import c5.p0;
import h5.EnumC1144a;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: f5.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1117d implements Closeable {

    /* renamed from: d, reason: collision with root package name */
    public static final Logger f11979d = null;

    /* renamed from: a, reason: collision with root package name */
    public final n f11980a;

    /* renamed from: b, reason: collision with root package name */
    public final C1115b f11981b;

    /* renamed from: c, reason: collision with root package name */
    public final p0 f11982c;

    static {
        f11979d = Logger.getLogger(n.class.getName());
    }

    public C1117d(n r32, C1115b r42) {
        this.f11982c = new p0(Level.FINE);
        this.f11980a = r32;
        this.f11981b = r42;
    }

    public final void b(boolean r7, int r8, Y5.g r9, int r10) {
        r9.getClass();
        this.f11982c.l(2, r8, r9, r10, r7);
        h5.i r02 = this.f11981b.f11964a;     // Catch: IOException -> L21
        monitor-enter(r02);     // Catch: IOException -> L21
    L18:
        th = move-exception;
        throw th;     // Catch: IOException -> L21
    L6:
        if (r02.f12293e == true) goto L17;
        if (r7 == false) goto L10;
        byte r72 = (byte) 1;     // Catch: Throwable -> L18
    L11:
        r02.b(r8, r10, (byte) 0, r72);     // Catch: Throwable -> L18
        if (r10 <= 0) goto L14;
        r02.f12289a.i(r10, r9);     // Catch: Throwable -> L18
    L14:
        monitor-exit(r02);     // Catch: IOException -> L21
        return;
    L10:
        r72 = 0;
        goto L11
    L17:
        throw new IOException("closed");     // Catch: Throwable -> L18
    L21:
        e = move-exception;
        this.f11980a.q(e);
    }

    public final void c(EnumC1144a r6, byte[] r7) {
        C1115b r02 = this.f11981b;
        Y5.j r12 = Y5.j.g(r7);
        this.f11982c.m(2, 0, r6, r12);
        r02.d(r6, r7);     // Catch: IOException -> L5
        r02.flush();     // Catch: IOException -> L5
        return;
    L5:
        e = move-exception;
        this.f11980a.q(e);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f11981b.close();     // Catch: IOException -> L4
        return;
    L4:
        e = move-exception;
        if (e.getClass().equals(IOException.class) == false) goto L8;
        Level r12 = Level.FINE;
    L9:
        f11979d.log(r12, "Failed closing connection", e);
        return;
    L8:
        r12 = Level.INFO;
        goto L9
    }

    public final void d(int r9, int r10, boolean r11) {
        p0 r32 = this.f11982c;
        if (r11 == false) goto L7;
        long r02 = (4294967295L & r10) | (r9 << 32);
        if (r32.k() == false) goto L13;
        ((Logger) r32.f10032b).log((Level) r32.f10033c, "OUTBOUND PING: ack=true bytes=" + r02);
    L13:
        this.f11981b.e(r9, r10, r11);     // Catch: IOException -> L10
        return;
    L10:
        e = move-exception;
        this.f11980a.q(e);
        return;
    L7:
        r32.n(2, (4294967295L & r10) | (r9 << 32));
        goto L13
    }

    public final void e(int r32, EnumC1144a r42) {
        this.f11982c.o(2, r32, r42);
        this.f11981b.f(r32, r42);     // Catch: IOException -> L5
        return;
    L5:
        e = move-exception;
        this.f11980a.q(e);
    }

    public final void f(boolean r32, int r42, ArrayList r52) {
        h5.i r02 = this.f11981b.f11964a;     // Catch: IOException -> L14
        monitor-enter(r02);     // Catch: IOException -> L14
    L11:
        th = move-exception;
        throw th;     // Catch: IOException -> L14
    L5:
        if (r02.f12293e == true) goto L10;
        r02.c(r32, r42, r52);     // Catch: Throwable -> L11
        monitor-exit(r02);     // Catch: IOException -> L14
        return;
    L10:
        throw new IOException("closed");     // Catch: Throwable -> L11
    L14:
        e = move-exception;
        this.f11980a.q(e);
    }

    public final void flush() {
        this.f11981b.flush();     // Catch: IOException -> L4
        return;
    L4:
        e = move-exception;
        this.f11980a.q(e);
    }

    public final void h(int r32, long r42) {
        this.f11982c.q(2, r42, r32);
        this.f11981b.k(r32, r42);     // Catch: IOException -> L5
        return;
    L5:
        e = move-exception;
        this.f11980a.q(e);
    }
}
