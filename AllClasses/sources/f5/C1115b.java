package f5;

import D0.C0139v;
import h5.EnumC1144a;
import java.io.Closeable;
import java.io.IOException;
import java.util.Locale;
import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: f5.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1115b implements Closeable {

    /* renamed from: a, reason: collision with root package name */
    public final h5.i f11964a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1116c f11965b;

    public C1115b(C1116c r12, h5.i r22) {
        this.f11965b = r12;
        this.f11964a = r22;
    }

    public final void b(C0139v r42) {
        this.f11965b.f11977q++;
        h5.i r02 = this.f11964a;
        monitor-enter(r02);
    L12:
        th = move-exception;
        throw th;
    L5:
        if (r02.f12293e == true) goto L15;
        int r12 = r02.f12292d;     // Catch: Throwable -> L12
        if ((r42.f1321b & 32) == 0) goto L9;
        r12 = r42.f1320a[5];     // Catch: Throwable -> L12
    L9:
        r02.f12292d = r12;     // Catch: Throwable -> L12
        r02.b(0, 0, (byte) 4, (byte) 1);     // Catch: Throwable -> L12
        r02.f12289a.flush();     // Catch: Throwable -> L12
        monitor-exit(r02);
        return;
    L15:
        throw new IOException("closed");     // Catch: Throwable -> L12
    }

    public final void c() {
        h5.i r02 = this.f11964a;
        monitor-enter(r02);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (r02.f12293e == true) goto L15;
        Logger r22 = h5.j.f12294a;     // Catch: Throwable -> L9
        if (r22.isLoggable(Level.FINE) == false) goto L11;
        r22.fine(">> CONNECTION " + h5.j.f12295b.d());     // Catch: Throwable -> L9
    L11:
        r02.f12289a.d(h5.j.f12295b.k());     // Catch: Throwable -> L9
        r02.f12289a.flush();     // Catch: Throwable -> L9
        monitor-exit(r02);
        return;
    L15:
        throw new IOException("closed");     // Catch: Throwable -> L9
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f11964a.close();
    }

    public final void d(EnumC1144a r52, byte[] r6) {
        h5.i r02 = this.f11964a;
        monitor-enter(r02);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (r02.f12293e == true) goto L19;
        if (r52.f12254a == (-1)) goto L16;
        r02.b(0, r6.length + 8, (byte) 7, (byte) 0);     // Catch: Throwable -> L11
        r02.f12289a.f(0);     // Catch: Throwable -> L11
        r02.f12289a.f(r52.f12254a);     // Catch: Throwable -> L11
        if (r6.length <= 0) goto L13;
        r02.f12289a.d(r6);     // Catch: Throwable -> L11
    L13:
        r02.f12289a.flush();     // Catch: Throwable -> L11
        monitor-exit(r02);
        return;
    L16:
        Locale r62 = Locale.US;     // Catch: Throwable -> L11
        throw new IllegalArgumentException("errorCode.httpCode == -1");     // Catch: Throwable -> L11
    L19:
        throw new IOException("closed");     // Catch: Throwable -> L11
    }

    public final void e(int r52, int r6, boolean r7) {
        if (r7 == false) goto L4;
        this.f11965b.f11977q++;
    L4:
        h5.i r02 = this.f11964a;
        monitor-enter(r02);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (r02.f12293e == true) goto L14;
        r02.b(0, 8, (byte) 6, r7 ? 1 : 0);     // Catch: Throwable -> L11
        r02.f12289a.f(r52);     // Catch: Throwable -> L11
        r02.f12289a.f(r6);     // Catch: Throwable -> L11
        r02.f12289a.flush();     // Catch: Throwable -> L11
        monitor-exit(r02);
        return;
    L14:
        throw new IOException("closed");     // Catch: Throwable -> L11
    }

    public final void f(int r52, EnumC1144a r6) {
        this.f11965b.f11977q++;
        h5.i r02 = this.f11964a;
        monitor-enter(r02);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (r02.f12293e == true) goto L16;
        if (r6.f12254a == (-1)) goto L14;
        r02.b(r52, 4, (byte) 3, (byte) 0);     // Catch: Throwable -> L11
        r02.f12289a.f(r6.f12254a);     // Catch: Throwable -> L11
        r02.f12289a.flush();     // Catch: Throwable -> L11
        monitor-exit(r02);
        return;
    L14:
        throw new IllegalArgumentException();     // Catch: Throwable -> L11
    L16:
        throw new IOException("closed");     // Catch: Throwable -> L11
    }

    public final void flush() {
        h5.i r02 = this.f11964a;
        monitor-enter(r02);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (r02.f12293e == true) goto L12;
        r02.f12289a.flush();     // Catch: Throwable -> L9
        monitor-exit(r02);
        return;
    L12:
        throw new IOException("closed");     // Catch: Throwable -> L9
    }

    public final void h(C0139v r6) {
        h5.i r02 = this.f11964a;
        monitor-enter(r02);
    L20:
        th = move-exception;
        throw th;
    L5:
        if (r02.f12293e == true) goto L26;
        int r22 = 0;
        r02.b(0, Integer.bitCount(r6.f1321b) * 6, (byte) 4, (byte) 0);     // Catch: Throwable -> L20
    L8:
        if (r22 >= 10) goto L22;
        if (r6.a(r22) == false) goto L19;
        if (r22 != 4) goto L15;
        int r12 = 3;
    L18:
        r02.f12289a.h(r12);     // Catch: Throwable -> L20
        r02.f12289a.f(r6.f1320a[r22]);     // Catch: Throwable -> L20
        goto L19
    L15:
        if (r22 != 7) goto L17;
        r12 = 4;
        goto L18
    L17:
        r12 = r22;
    L19:
        r22 = r22 + 1;     // Catch: Throwable -> L20
        goto L8
    L22:
        r02.f12289a.flush();     // Catch: Throwable -> L20
        monitor-exit(r02);
        return;
    L26:
        throw new IOException("closed");     // Catch: Throwable -> L20
    }

    public final void k(int r52, long r6) {
        h5.i r02 = this.f11964a;
        monitor-enter(r02);
    L13:
        th = move-exception;
        throw th;
    L5:
        if (r02.f12293e == true) goto L18;
        if (r6 != 0) goto L9;
    L15:
        Locale r22 = Locale.US;     // Catch: Throwable -> L13
        throw new IllegalArgumentException("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: " + r6);     // Catch: Throwable -> L13
    L9:
        if (r6 > 2147483647L) goto L15;
        r02.b(r52, 4, (byte) 8, (byte) 0);     // Catch: Throwable -> L13
        r02.f12289a.f((int) r6);     // Catch: Throwable -> L13
        r02.f12289a.flush();     // Catch: Throwable -> L13
        monitor-exit(r02);
        return;
    L18:
        throw new IOException("closed");     // Catch: Throwable -> L13
    }
}
