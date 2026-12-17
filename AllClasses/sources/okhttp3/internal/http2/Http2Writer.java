package okhttp3.internal.http2;

import Y5.g;
import Y5.s;
import com.google.android.gms.common.api.f;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.jvm.internal.l;
import okhttp3.internal.Util;
import okhttp3.internal.http2.Hpack;
import p5.AbstractC1544j;

/* loaded from: classes.dex */
public final class Http2Writer implements Closeable {

    /* renamed from: f, reason: collision with root package name */
    public static final Logger f14695f = null;

    /* renamed from: a, reason: collision with root package name */
    public final s f14696a;

    /* renamed from: b, reason: collision with root package name */
    public final g f14697b;

    /* renamed from: c, reason: collision with root package name */
    public int f14698c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f14699d;

    /* renamed from: e, reason: collision with root package name */
    public final Hpack.Writer f14700e;

    public static final class Companion {
        public /* synthetic */ Companion(int r12) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
        f14695f = Logger.getLogger(Http2.class.getName());
    }

    public Http2Writer(s r22) {
        l.g(r22, "sink");
        this.f14696a = r22;
        g r23 = new g();
        this.f14697b = r23;
        this.f14698c = 16384;
        this.f14700e = new Hpack.Writer(r23);
    }

    public final synchronized void b(Settings r6) {
        monitor-enter(this);
        l.g(r6, "peerSettings");     // Catch: Throwable -> L27
        if (this.f14699d == true) goto L33;
        int r02 = this.f14698c;     // Catch: Throwable -> L27
        int r12 = r6.f14710a;     // Catch: Throwable -> L27
        if ((r12 & 32) == 0) goto L8;
        r02 = r6.f14711b[5];     // Catch: Throwable -> L27
    L8:
        this.f14698c = r02;     // Catch: Throwable -> L27
        int r22 = -1;
        if ((r12 & 2) == 0) goto L11;
        int r03 = r6.f14711b[1];     // Catch: Throwable -> L27
    L13:
        if (r03 == (-1)) goto L29;
        Hpack.Writer r04 = this.f14700e;     // Catch: Throwable -> L27
        if ((r12 & 2) == 0) goto L17;
        r22 = r6.f14711b[1];     // Catch: Throwable -> L27
    L17:
        r04.getClass();     // Catch: Throwable -> L27
        int r62 = Math.min(r22, 16384);     // Catch: Throwable -> L27
        int r13 = r04.f14582d;     // Catch: Throwable -> L27
        if (r13 == r62) goto L29;
        if (r62 >= r13) goto L22;
        r04.f14580b = Math.min(r04.f14580b, r62);     // Catch: Throwable -> L27
    L22:
        r04.f14581c = true;     // Catch: Throwable -> L27
        r04.f14582d = r62;     // Catch: Throwable -> L27
        int r14 = r04.f14585h;     // Catch: Throwable -> L27
        if (r62 >= r14) goto L29;
        if (r62 != 0) goto L26;
        Header[] r63 = r04.f14583e;     // Catch: Throwable -> L27
        AbstractC1544j.c0(r63, 0, r63.length);     // Catch: Throwable -> L27
        r04.f14584f = r04.f14583e.length - 1;     // Catch: Throwable -> L27
        r04.g = 0;     // Catch: Throwable -> L27
        r04.f14585h = 0;     // Catch: Throwable -> L27
        goto L29
    L26:
        r04.a(r14 - r62);     // Catch: Throwable -> L27
    L29:
        d(0, 0, 4, 1);     // Catch: Throwable -> L27
        this.f14696a.flush();     // Catch: Throwable -> L27
        monitor-exit(this);
        return;
    L11:
        r03 = -1;
        goto L13
    L33:
        throw new IOException("closed");     // Catch: Throwable -> L27
    L27:
        th = move-exception;
        throw th;
    }

    public final synchronized void c(boolean r22, int r32, g r42, int r52) {
        monitor-enter(this);
    L12:
        th = move-exception;
        throw th;
    L4:
        if (this.f14699d == true) goto L11;
        d(r32, r52, 0, r22 ? 1 : 0);     // Catch: Throwable -> L12
        if (r52 <= 0) goto L8;
        l.d(r42);     // Catch: Throwable -> L12
        this.f14696a.i(r52, r42);     // Catch: Throwable -> L12
    L8:
        monitor-exit(this);
        return;
    L11:
        throw new IOException("closed");     // Catch: Throwable -> L12
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        monitor-enter(this);
        this.f14699d = true;     // Catch: Throwable -> L7
        this.f14696a.close();     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final void d(int r32, int r42, int r52, int r6) {
        Level r02 = Level.FINE;
        Logger r12 = f14695f;
        if (r12.isLoggable(r02) == false) goto L6;
        Http2.f14586a.getClass();
        r12.fine(Http2.a(false, r32, r42, r52, r6));
    L6:
        if (r42 > this.f14698c) goto L14;
        if ((Integer.MIN_VALUE & r32) != 0) goto L12;
        byte[] r03 = Util.f14379a;
        s r04 = this.f14696a;
        l.g(r04, "<this>");
        r04.e((r42 >>> 16) & 255);
        r04.e((r42 >>> 8) & 255);
        r04.e(r42 & 255);
        r04.e(r52 & 255);
        r04.e(r6 & 255);
        r04.f(r32 & f.API_PRIORITY_OTHER);
        return;
    L12:
        throw new IllegalArgumentException(l.k(Integer.valueOf(r32), "reserved bit set: ").toString());
    L14:
        throw new IllegalArgumentException(("FRAME_SIZE_ERROR length > " + this.f14698c + ": " + r42).toString());
    }

    public final synchronized void e(int r42, ErrorCode r52, byte[] r6) {
        monitor-enter(this);
    L14:
        th = move-exception;
        throw th;
    L4:
        if (this.f14699d == true) goto L19;
        if (r52.f14561a == (-1)) goto L17;
        d(0, r6.length + 8, 7, 0);     // Catch: Throwable -> L14
        this.f14696a.f(r42);     // Catch: Throwable -> L14
        this.f14696a.f(r52.f14561a);     // Catch: Throwable -> L14
        if (r6.length == 0) goto L11;
        this.f14696a.d(r6);     // Catch: Throwable -> L14
    L11:
        this.f14696a.flush();     // Catch: Throwable -> L14
        monitor-exit(this);
        return;
    L17:
        throw new IllegalArgumentException("errorCode.httpCode == -1");     // Catch: Throwable -> L14
    L19:
        throw new IOException("closed");     // Catch: Throwable -> L14
    }

    public final synchronized void f(boolean r9, int r10, ArrayList r11) {
        monitor-enter(this);
    L24:
        th = move-exception;
        throw th;
    L4:
        if (this.f14699d == true) goto L27;
        this.f14700e.d(r11);     // Catch: Throwable -> L24
        long r02 = this.f14697b.f7555b;     // Catch: Throwable -> L24
        long r22 = Math.min(this.f14698c, r02);     // Catch: Throwable -> L24
        if (r02 != r22) goto L8;
        int r6 = 4;
    L9:
        if (r9 == false) goto L11;
        r6 = r6 | 1;     // Catch: Throwable -> L24
    L11:
        d(r10, (int) r22, 1, r6);     // Catch: Throwable -> L24
        this.f14696a.i(r22, this.f14697b);     // Catch: Throwable -> L24
        if (r02 <= r22) goto L22;
        long r03 = r02 - r22;     // Catch: Throwable -> L24
    L15:
        if (r03 <= 0) goto L22;
        long r62 = Math.min(this.f14698c, r03);     // Catch: Throwable -> L24
        r03 = r03 - r62;     // Catch: Throwable -> L24
        int r92 = (int) r62;     // Catch: Throwable -> L24
        if (r03 != 0) goto L19;
        int r112 = 4;
    L20:
        d(r10, r92, 9, r112);     // Catch: Throwable -> L24
        this.f14696a.i(r62, this.f14697b);     // Catch: Throwable -> L24
        goto L15
    L19:
        r112 = 0;
    L22:
        monitor-exit(this);
        return;
    L8:
        r6 = 0;
        goto L9
    L27:
        throw new IOException("closed");     // Catch: Throwable -> L24
    }

    public final synchronized void flush() {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (this.f14699d == true) goto L11;
        this.f14696a.flush();     // Catch: Throwable -> L8
        monitor-exit(this);
        return;
    L11:
        throw new IOException("closed");     // Catch: Throwable -> L8
    }

    public final synchronized void h(int r42, int r52, boolean r6) {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (this.f14699d == true) goto L11;
        d(0, 8, 6, r6 ? 1 : 0);     // Catch: Throwable -> L8
        this.f14696a.f(r42);     // Catch: Throwable -> L8
        this.f14696a.f(r52);     // Catch: Throwable -> L8
        this.f14696a.flush();     // Catch: Throwable -> L8
        monitor-exit(this);
        return;
    L11:
        throw new IOException("closed");     // Catch: Throwable -> L8
    }

    public final synchronized void k(int r42, ErrorCode r52) {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (this.f14699d == true) goto L15;
        if (r52.f14561a == (-1)) goto L13;
        d(r42, 4, 3, 0);     // Catch: Throwable -> L10
        this.f14696a.f(r52.f14561a);     // Catch: Throwable -> L10
        this.f14696a.flush();     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L13:
        throw new IllegalArgumentException("Failed requirement.");     // Catch: Throwable -> L10
    L15:
        throw new IOException("closed");     // Catch: Throwable -> L10
    }

    public final synchronized void m(Settings r8) {
        monitor-enter(this);
        l.g(r8, "settings");     // Catch: Throwable -> L22
        if (this.f14699d == true) goto L28;
        d(0, Integer.bitCount(r8.f14710a) * 6, 4, 0);     // Catch: Throwable -> L22
        int r02 = 0;
    L7:
        if (r02 >= 10) goto L24;
        int r32 = r02 + 1;     // Catch: Throwable -> L22
        boolean r42 = true;
        if (((1 << r02) & r8.f14710a) != 0) goto L12;
        r42 = false;
    L12:
        if (r42 == false) goto L21;
        if (r02 != 4) goto L16;
        int r43 = 3;
    L20:
        this.f14696a.h(r43);     // Catch: Throwable -> L22
        this.f14696a.f(r8.f14711b[r02]);     // Catch: Throwable -> L22
        goto L21
    L16:
        if (r02 == 7) goto L18;
        r43 = r02;
        goto L20
    L18:
        r43 = 4;
    L21:
        r02 = r32;
        goto L7
    L24:
        this.f14696a.flush();     // Catch: Throwable -> L22
        monitor-exit(this);
        return;
    L28:
        throw new IOException("closed");     // Catch: Throwable -> L22
    L22:
        th = move-exception;
        throw th;
    }

    public final synchronized void n(int r42, long r52) {
        monitor-enter(this);
    L12:
        th = move-exception;
        throw th;
    L4:
        if (this.f14699d == true) goto L17;
        if (r52 == 0) goto L15;
        if (r52 > 2147483647L) goto L15;
        d(r42, 4, 8, 0);     // Catch: Throwable -> L12
        this.f14696a.f((int) r52);     // Catch: Throwable -> L12
        this.f14696a.flush();     // Catch: Throwable -> L12
        monitor-exit(this);
        return;
    L15:
        throw new IllegalArgumentException(l.k(Long.valueOf(r52), "windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: ").toString());     // Catch: Throwable -> L12
    L17:
        throw new IOException("closed");     // Catch: Throwable -> L12
    }
}
