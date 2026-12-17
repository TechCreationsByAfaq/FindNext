package okhttp3.internal.http2;

import Y5.B;
import Y5.e;
import Y5.g;
import Y5.x;
import Y5.z;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import kotlin.jvm.internal.l;
import okhttp3.Headers;
import okhttp3.internal.Util;
import okhttp3.internal.concurrent.TaskQueue;

/* loaded from: classes.dex */
public final class Http2Stream {

    /* renamed from: a, reason: collision with root package name */
    public final int f14672a;

    /* renamed from: b, reason: collision with root package name */
    public final Http2Connection f14673b;

    /* renamed from: c, reason: collision with root package name */
    public long f14674c;

    /* renamed from: d, reason: collision with root package name */
    public long f14675d;

    /* renamed from: e, reason: collision with root package name */
    public long f14676e;

    /* renamed from: f, reason: collision with root package name */
    public long f14677f;
    public final ArrayDeque g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f14678h;

    /* renamed from: i, reason: collision with root package name */
    public final FramingSource f14679i;
    public final FramingSink j;

    /* renamed from: k, reason: collision with root package name */
    public final StreamTimeout f14680k;

    /* renamed from: l, reason: collision with root package name */
    public final StreamTimeout f14681l;

    /* renamed from: m, reason: collision with root package name */
    public ErrorCode f14682m;

    /* renamed from: n, reason: collision with root package name */
    public IOException f14683n;

    public static final class Companion {
        public /* synthetic */ Companion(int r12) {
            this();
        }

        private Companion() {
        }
    }

    public final class FramingSink implements x {

        /* renamed from: a, reason: collision with root package name */
        public final boolean f14684a;

        /* renamed from: b, reason: collision with root package name */
        public final g f14685b;

        /* renamed from: c, reason: collision with root package name */
        public boolean f14686c;

        /* renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Http2Stream f14687d;

        public FramingSink(Http2Stream r22, boolean r32) {
            l.g(r22, "this$0");
            this.f14687d = r22;
            this.f14684a = r32;
            this.f14685b = new g();
        }

        @Override // Y5.x
        public final B a() {
            return this.f14687d.f14681l;
        }

        public final void b(boolean r12) {
            Http2Stream r02 = this.f14687d;
            monitor-enter(r02);
            r02.f14681l.i();     // Catch: Throwable -> L24
        L39:
            if (r02.f14676e < r02.f14677f) goto L17;
            if (this.f14684a == true) goto L17;
            if (this.f14686c == true) goto L17;
            if (r02.f() != null) goto L17;
            r02.l();     // Catch: Throwable -> L15
        L17:
            r02.f14681l.l();     // Catch: Throwable -> L24
            r02.b();     // Catch: Throwable -> L24
            long r9 = Math.min(r02.f14677f - r02.f14676e, this.f14685b.f7555b);     // Catch: Throwable -> L24
            r02.f14676e += r9;
            if (r12 == true) goto L21;
        L26:
            boolean r122 = false;
        L23:
            boolean r7 = r122;
            monitor-exit(r02);
            this.f14687d.f14681l.i();
            Http2Stream r123 = this.f14687d;     // Catch: Throwable -> L32
            r123.f14673b.m(r123.f14672a, r7, this.f14685b, r9);     // Catch: Throwable -> L32
            this.f14687d.f14681l.l();
            return;
        L32:
            th = move-exception;
            this.f14687d.f14681l.l();
            throw th;
        L21:
            if (r9 != this.f14685b.f7555b) goto L26;
            r122 = true;
            goto L23
        L15:
            th = move-exception;
            r02.f14681l.l();     // Catch: Throwable -> L24
            throw th;     // Catch: Throwable -> L24
        L24:
            th = move-exception;
            throw th;
        }

        @Override // Y5.x, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            Http2Stream r02 = this.f14687d;
            byte[] r12 = Util.f14379a;
            monitor-enter(r02);
        L32:
            th = move-exception;
            throw th;
        L5:
            if (this.f14686c == false) goto L8;
            monitor-exit(r02);
            return;
        L8:
            if (r02.f() != null) goto L12;
            boolean r13 = true;
        L13:
            monitor-exit(r02);
            Http2Stream r03 = this.f14687d;
            if (r03.j.f14684a == false) goto L17;
        L23:
            Http2Stream r04 = this.f14687d;
            monitor-enter(r04);
            this.f14686c = true;     // Catch: Throwable -> L29
            monitor-exit(r04);
            this.f14687d.f14673b.flush();
            this.f14687d.a();
            return;
        L29:
            th = move-exception;
            throw th;
        L17:
            if (this.f14685b.f7555b > 0) goto L19;
            if (r13 == false) goto L23;
            r03.f14673b.m(r03.f14672a, true, null, 0);
        L19:
            if (this.f14685b.f7555b <= 0) goto L23;
            b(true);
            goto L19
        L12:
            r13 = false;
            goto L13
        }

        @Override // Y5.x, java.io.Flushable
        public final void flush() {
            Http2Stream r02 = this.f14687d;
            byte[] r12 = Util.f14379a;
            monitor-enter(r02);
            r02.b();     // Catch: Throwable -> L10
            monitor-exit(r02);
        L7:
            if (this.f14685b.f7555b <= 0) goto L9;
            b(false);
            this.f14687d.f14673b.flush();
            goto L7
        L9:
            return;
        L10:
            th = move-exception;
            throw th;
        }

        @Override // Y5.x
        public final void i(long r42, g r6) {
            byte[] r02 = Util.f14379a;
            g r03 = this.f14685b;
            r03.i(r42, r6);
        L4:
            if (r03.f7555b < 16384) goto L6;
            b(false);
            goto L4
        }
    }

    public final class FramingSource implements z {

        /* renamed from: a, reason: collision with root package name */
        public final long f14688a;

        /* renamed from: b, reason: collision with root package name */
        public boolean f14689b;

        /* renamed from: c, reason: collision with root package name */
        public final g f14690c;

        /* renamed from: d, reason: collision with root package name */
        public final g f14691d;

        /* renamed from: e, reason: collision with root package name */
        public boolean f14692e;

        /* renamed from: f, reason: collision with root package name */
        public final /* synthetic */ Http2Stream f14693f;

        public FramingSource(Http2Stream r22, long r32, boolean r52) {
            l.g(r22, "this$0");
            this.f14693f = r22;
            this.f14688a = r32;
            this.f14689b = r52;
            this.f14690c = new g();
            this.f14691d = new g();
        }

        @Override // Y5.z
        public final B a() {
            return this.f14693f.f14680k;
        }

        public final void b(long r22) {
            byte[] r02 = Util.f14379a;
            this.f14693f.f14673b.k(r22);
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            Http2Stream r02 = this.f14693f;
            monitor-enter(r02);
            this.f14692e = true;     // Catch: Throwable -> L12
            g r12 = this.f14691d;     // Catch: Throwable -> L12
            long r22 = r12.f7555b;     // Catch: Throwable -> L12
            r12.b();     // Catch: Throwable -> L12
            r02.notifyAll();     // Catch: Throwable -> L12
            monitor-exit(r02);
            if (r22 <= 0) goto L10;
            b(r22);
        L10:
            this.f14693f.a();
            return;
        L12:
            th = move-exception;
            throw th;
        }

        @Override // Y5.z
        public final long g(long r16, g r18) {
            l.g(r18, "sink");
            long r42 = 0;
            if (r16 < 0) goto L50;
        L4:
            Http2Stream r6 = this.f14693f;
            monitor-enter(r6);
            r6.f14680k.i();     // Catch: Throwable -> L41
        L12:
            th = move-exception;
            r6.f14680k.l();     // Catch: Throwable -> L41
            throw th;     // Catch: Throwable -> L41
        L8:
            if (r6.f() == null) goto L14;
            Throwable r7 = r6.f14683n;     // Catch: Throwable -> L12
            if (r7 != null) goto L16;
            ErrorCode r8 = r6.f();     // Catch: Throwable -> L12
            l.d(r8);     // Catch: Throwable -> L12
            r7 = new StreamResetException(r8);     // Catch: Throwable -> L12
        L16:
            if (this.f14692e == true) goto L44;
            g r82 = this.f14691d;     // Catch: Throwable -> L12
            long r9 = r82.f7555b;     // Catch: Throwable -> L12
            boolean r14 = false;
            if (r9 <= r42) goto L25;
            long r83 = r82.g(Math.min(r16, r9), r18);     // Catch: Throwable -> L12
            long r10 = r6.f14674c + r83;     // Catch: Throwable -> L12
            r6.f14674c = r10;     // Catch: Throwable -> L12
            long r102 = r10 - r6.f14675d;     // Catch: Throwable -> L12
            if (r7 == null) goto L22;
        L30:
            r6.f14680k.l();     // Catch: Throwable -> L41
            monitor-exit(r6);
            if (r14 == false) goto L35;
            r42 = 0;
            goto L4
        L35:
            if (r83 == (-1)) goto L38;
            b(r83);
            return r83;
        L38:
            if (r7 != null) goto L40;
            return -1;
        L40:
            throw r7;
        L22:
            if (r102 < (r6.f14673b.f14614v.a() / 2)) goto L30;
            r6.f14673b.o(r6.f14672a, r102);     // Catch: Throwable -> L12
            r6.f14675d = r6.f14674c;     // Catch: Throwable -> L12
            goto L30
        L25:
            if (this.f14689b == true) goto L29;
            if (r7 != null) goto L29;
            r6.l();     // Catch: Throwable -> L12
            r14 = true;
        L29:
            r83 = -1;
            goto L30
        L44:
            throw new IOException("stream closed");     // Catch: Throwable -> L12
        L14:
            r7 = null;
        L41:
            th = move-exception;
            throw th;
        L50:
            throw new IllegalArgumentException(l.k(Long.valueOf(r16), "byteCount < 0: ").toString());
        }
    }

    public final class StreamTimeout extends e {

        /* renamed from: m, reason: collision with root package name */
        public final /* synthetic */ Http2Stream f14694m;

        public StreamTimeout(Http2Stream r22) {
            l.g(r22, "this$0");
            this.f14694m = r22;
        }

        @Override // Y5.e
        public final void k() {
            this.f14694m.e(ErrorCode.f14559m);
            final Http2Connection r02 = this.f14694m.f14673b;
            monitor-enter(r02);
            long r12 = r02.f14612t;     // Catch: Throwable -> L14
            long r32 = r02.f14611s;     // Catch: Throwable -> L14
            if (r12 >= r32) goto L10;
            monitor-exit(r02);
            return;
        L10:
            r02.f14611s = r32 + 1;     // Catch: Throwable -> L14
            r02.f14613u = System.nanoTime() + 1000000000;     // Catch: Throwable -> L14
            monitor-exit(r02);
            TaskQueue r13 = r02.f14605m;
            final String r22 = l.k(" ping", r02.f14600c);
            r13.c(new Http2Connection$sendDegradedPingLater$$inlined$execute$default$1(r22, r02), 0);
            return;
        L14:
            th = move-exception;
            throw th;
        }

        public final void l() {
            if (j() == true) goto L6;
            return;
        L6:
            throw new SocketTimeoutException("timeout");
        }
    }

    static {
        new Companion(0);
    }

    public Http2Stream(int r42, Http2Connection r52, boolean r6, boolean r7, Headers r8) {
        l.g(r52, "connection");
        this.f14672a = r42;
        this.f14673b = r52;
        this.f14677f = r52.f14615w.a();
        ArrayDeque r43 = new ArrayDeque();
        this.g = r43;
        this.f14679i = new FramingSource(this, r52.f14614v.a(), r7);
        this.j = new FramingSink(this, r6);
        this.f14680k = new StreamTimeout(this);
        this.f14681l = new StreamTimeout(this);
        if (r8 == null) goto L10;
        if (h() == true) goto L8;
        r43.add(r8);
        return;
    L8:
        throw new IllegalStateException("locally-initiated streams shouldn't have headers yet");
    L10:
        if (h() == false) goto L13;
        return;
    L13:
        throw new IllegalStateException("remotely-initiated streams should have headers");
    }

    public final void a() {
        byte[] r02 = Util.f14379a;
        monitor-enter(this);
        FramingSource r03 = this.f14679i;     // Catch: Throwable -> L21
        if (r03.f14689b == false) goto L7;
    L13:
        boolean r04 = false;
    L14:
        boolean r12 = i();     // Catch: Throwable -> L21
        monitor-exit(this);
        if (r04 == false) goto L18;
        c(ErrorCode.f14559m, null);
        return;
    L18:
        if (r12 == true) goto L27;
        this.f14673b.f(this.f14672a);
        return;
    L27:
        return;
    L7:
        if (r03.f14692e == false) goto L13;
        FramingSink r05 = this.j;     // Catch: Throwable -> L21
        if (r05.f14684a == false) goto L11;
    L12:
        r04 = true;
        goto L14
    L11:
        if (r05.f14686c == false) goto L13;
    L21:
        th = move-exception;
        throw th;
    }

    public final void b() {
        FramingSink r02 = this.j;
        if (r02.f14686c == true) goto L16;
        if (r02.f14684a == true) goto L14;
        if (this.f14682m == null) goto L12;
        IOException r03 = this.f14683n;
        if (r03 != null) goto L17;
        ErrorCode r12 = this.f14682m;
        l.d(r12);
        throw new StreamResetException(r12);
    L17:
        throw r03;
    L12:
        return;
    L14:
        throw new IOException("stream finished");
    L16:
        throw new IOException("stream closed");
    }

    public final void c(ErrorCode r22, IOException r32) {
        if (d(r22, r32) == true) goto L5;
        return;
    L5:
        this.f14673b.f14595C.k(this.f14672a, r22);
    }

    public final boolean d(ErrorCode r32, IOException r42) {
        byte[] r02 = Util.f14379a;
        monitor-enter(this);
    L19:
        th = move-exception;
        throw th;
    L6:
        if (f() == null) goto L10;
        monitor-exit(this);
        return false;
    L10:
        if (this.f14679i.f14689b == true) goto L12;
    L15:
        this.f14682m = r32;     // Catch: Throwable -> L19
        this.f14683n = r42;     // Catch: Throwable -> L19
        notifyAll();     // Catch: Throwable -> L19
        monitor-exit(this);
        this.f14673b.f(this.f14672a);
        return true;
    L12:
        if (this.j.f14684a == false) goto L15;
        monitor-exit(this);
        return false;
    }

    public final void e(ErrorCode r32) {
        if (d(r32, null) == true) goto L5;
        return;
    L5:
        this.f14673b.n(this.f14672a, r32);
    }

    public final synchronized ErrorCode f() {
        monitor-enter(this);
        ErrorCode r02 = this.f14682m;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r02;
    L6:
        th = move-exception;
        throw th;
    }

    public final FramingSink g() {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (this.f14678h == false) goto L6;
    L12:
        monitor-exit(this);
        return this.j;
    L6:
        if (h() == true) goto L12;
        throw new IllegalStateException("reply before requesting the sink");     // Catch: Throwable -> L10
    }

    public final boolean h() {
        if ((this.f14672a & 1) != 1) goto L5;
        boolean r02 = true;
    L6:
        this.f14673b.getClass();
        if (true != r02) goto L10;
        return true;
    L10:
        return false;
    L5:
        r02 = false;
        goto L6
    }

    public final synchronized boolean i() {
        monitor-enter(this);
    L23:
        th = move-exception;
        throw th;
    L5:
        if (this.f14682m == null) goto L8;
        monitor-exit(this);
        return false;
    L8:
        FramingSource r02 = this.f14679i;     // Catch: Throwable -> L23
        if (r02.f14689b == false) goto L11;
    L12:
        FramingSink r03 = this.j;     // Catch: Throwable -> L23
        if (r03.f14684a == false) goto L15;
    L16:
        if (this.f14678h == false) goto L20;
        monitor-exit(this);
        return false;
    L20:
        monitor-exit(this);
        return true;
    L15:
        if (r03.f14686c == false) goto L20;
    L11:
        if (r02.f14692e == false) goto L20;
        goto L12
    }

    public final void j(Headers r32, boolean r42) {
        l.g(r32, "headers");
        byte[] r02 = Util.f14379a;
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (this.f14678h == false) goto L11;
        if (r42 == false) goto L11;
        this.f14679i.getClass();     // Catch: Throwable -> L9
    L12:
        if (r42 == false) goto L14;
        this.f14679i.f14689b = true;     // Catch: Throwable -> L9
    L14:
        boolean r33 = i();     // Catch: Throwable -> L9
        notifyAll();     // Catch: Throwable -> L9
        monitor-exit(this);
        if (r33 == true) goto L23;
        this.f14673b.f(this.f14672a);
        return;
    L23:
        return;
    L11:
        this.f14678h = true;     // Catch: Throwable -> L9
        this.g.add(r32);     // Catch: Throwable -> L9
        goto L12
    }

    public final synchronized void k(ErrorCode r22) {
        monitor-enter(this);
    L7:
        th = move-exception;
        throw th;
    L4:
        if (this.f14682m != null) goto L9;
        this.f14682m = r22;     // Catch: Throwable -> L7
        notifyAll();     // Catch: Throwable -> L7
    L9:
        monitor-exit(this);
    }

    public final void l() {
        wait();     // Catch: InterruptedException -> L4
        return;
    L4:
        Thread.currentThread().interrupt();
        throw new InterruptedIOException();
    }
}
