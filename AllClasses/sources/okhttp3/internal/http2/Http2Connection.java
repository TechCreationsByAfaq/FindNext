package okhttp3.internal.http2;

import B5.a;
import Y5.g;
import Y5.j;
import Y5.s;
import Y5.t;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.l;
import o5.C1514n;
import okhttp3.internal.Util;
import okhttp3.internal.concurrent.TaskQueue;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.http2.Http2Reader;
import okhttp3.internal.http2.Http2Stream;

/* loaded from: classes.dex */
public final class Http2Connection implements Closeable {

    /* renamed from: F, reason: collision with root package name */
    public static final Companion f14591F = null;

    /* renamed from: G, reason: collision with root package name */
    public static final Settings f14592G = null;

    /* renamed from: A, reason: collision with root package name */
    public long f14593A;

    /* renamed from: B, reason: collision with root package name */
    public final Socket f14594B;

    /* renamed from: C, reason: collision with root package name */
    public final Http2Writer f14595C;

    /* renamed from: D, reason: collision with root package name */
    public final ReaderRunnable f14596D;

    /* renamed from: E, reason: collision with root package name */
    public final LinkedHashSet f14597E;

    /* renamed from: a, reason: collision with root package name */
    public final Listener f14598a;

    /* renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f14599b;

    /* renamed from: c, reason: collision with root package name */
    public final String f14600c;

    /* renamed from: d, reason: collision with root package name */
    public int f14601d;

    /* renamed from: e, reason: collision with root package name */
    public int f14602e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f14603f;

    /* renamed from: l, reason: collision with root package name */
    public final TaskRunner f14604l;

    /* renamed from: m, reason: collision with root package name */
    public final TaskQueue f14605m;

    /* renamed from: n, reason: collision with root package name */
    public final TaskQueue f14606n;

    /* renamed from: o, reason: collision with root package name */
    public final TaskQueue f14607o;

    /* renamed from: p, reason: collision with root package name */
    public final PushObserver f14608p;

    /* renamed from: q, reason: collision with root package name */
    public long f14609q;

    /* renamed from: r, reason: collision with root package name */
    public long f14610r;

    /* renamed from: s, reason: collision with root package name */
    public long f14611s;

    /* renamed from: t, reason: collision with root package name */
    public long f14612t;

    /* renamed from: u, reason: collision with root package name */
    public long f14613u;

    /* renamed from: v, reason: collision with root package name */
    public final Settings f14614v;

    /* renamed from: w, reason: collision with root package name */
    public Settings f14615w;

    /* renamed from: x, reason: collision with root package name */
    public long f14616x;

    /* renamed from: y, reason: collision with root package name */
    public long f14617y;

    /* renamed from: z, reason: collision with root package name */
    public long f14618z;

    public static final class Builder {

        /* renamed from: a, reason: collision with root package name */
        public final TaskRunner f14643a;

        /* renamed from: b, reason: collision with root package name */
        public Socket f14644b;

        /* renamed from: c, reason: collision with root package name */
        public String f14645c;

        /* renamed from: d, reason: collision with root package name */
        public t f14646d;

        /* renamed from: e, reason: collision with root package name */
        public s f14647e;

        /* renamed from: f, reason: collision with root package name */
        public Listener f14648f;
        public final PushObserver g;

        /* renamed from: h, reason: collision with root package name */
        public int f14649h;

        public Builder(TaskRunner r22) {
            l.g(r22, "taskRunner");
            this.f14643a = r22;
            this.f14648f = Listener.f14650a;
            this.g = PushObserver.f14708a;
        }
    }

    public static final class Companion {
        public /* synthetic */ Companion(int r12) {
            this();
        }

        private Companion() {
        }
    }

    public static abstract class Listener {

        /* renamed from: a, reason: collision with root package name */
        public static final Http2Connection$Listener$Companion$REFUSE_INCOMING_STREAMS$1 f14650a = null;

        public static final class Companion {
            public /* synthetic */ Companion(int r12) {
                this();
            }

            private Companion() {
            }
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [okhttp3.internal.http2.Http2Connection$Listener$Companion$REFUSE_INCOMING_STREAMS$1] */
        static {
            new Companion(0);
            f14650a = new Http2Connection$Listener$Companion$REFUSE_INCOMING_STREAMS$1();
        }

        public Listener() {
        }

        public void a(Http2Connection r22, Settings r32) {
            l.g(r22, "connection");
            l.g(r32, "settings");
        }

        public abstract void b(Http2Stream r12);
    }

    public final class ReaderRunnable implements Http2Reader.Handler, a {

        /* renamed from: a, reason: collision with root package name */
        public final Http2Reader f14651a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Http2Connection f14652b;

        public ReaderRunnable(Http2Connection r22, Http2Reader r32) {
            l.g(r22, "this$0");
            this.f14652b = r22;
            this.f14651a = r32;
        }

        public final void b(final boolean r17, final int r18, t r19, final int r20) {
            l.g(r19, "source");
            this.f14652b.getClass();
            if (r18 != 0) goto L5;
        L7:
            boolean r52 = false;
        L9:
            if (r52 == false) goto L12;
            final Http2Connection r11 = this.f14652b;
            r11.getClass();
            final g r6 = new g();
            long r32 = r20;
            r19.q(r32);
            r19.g(r32, r6);
            final String r33 = r11.f14600c + '[' + r18 + "] onData";
            r11.f14606n.c(new Http2Connection$pushDataLater$$inlined$execute$default$1(r33, r11, r18, r6, r20, r17), 0);
            return;
        L12:
            Http2Stream r53 = this.f14652b.d(r18);
            if (r53 != null) goto L16;
            this.f14652b.n(r18, ErrorCode.f14555d);
            long r34 = r20;
            this.f14652b.k(r34);
            r19.r(r34);
            return;
        L16:
            byte[] r02 = Util.f14379a;
            Http2Stream.FramingSource r03 = r53.f14679i;
            long r62 = r20;
            r03.getClass();
        L18:
            if (r62 <= 0) goto L59;
            Http2Stream r8 = r03.f14693f;
            monitor-enter(r8);
            boolean r112 = r03.f14689b;     // Catch: Throwable -> L56
            if ((r03.f14691d.f7555b + r62) <= r03.f14688a) goto L25;
            boolean r12 = true;
        L26:
            monitor-exit(r8);
            if (r12 == true) goto L28;
            if (r112 == true) goto L30;
            long r113 = r19.g(r62, r03.f14690c);
            if (r113 == (-1)) goto L55;
            r62 = r62 - r113;
            Http2Stream r82 = r03.f14693f;
            monitor-enter(r82);
            if (r03.f14692e == false) goto L40;
            g r114 = r03.f14690c;     // Catch: Throwable -> L38
            long r122 = r114.f7555b;     // Catch: Throwable -> L38
            r114.b();     // Catch: Throwable -> L38
        L48:
            monitor-exit(r82);
            if (r122 <= 0) goto L18;
            r03.b(r122);
            goto L18
        L40:
            g r115 = r03.f14691d;     // Catch: Throwable -> L38
            if (r115.f7555b != 0) goto L43;
            boolean r123 = true;
        L44:
            r115.j(r03.f14690c);     // Catch: Throwable -> L38
            if (r123 == false) goto L47;
            r82.notifyAll();     // Catch: Throwable -> L38
        L47:
            r122 = 0;
            goto L48
        L43:
            r123 = false;
        L38:
            th = move-exception;
            throw th;
        L55:
            throw new EOFException();
        L30:
            r19.r(r62);
            goto L59
        L28:
            r19.r(r62);
            r03.f14693f.e(ErrorCode.f14557f);
            goto L59
        L25:
            r12 = false;
        L56:
            th = move-exception;
            throw th;
        L59:
            if (r17 == false) goto L74;
            r53.j(Util.f14380b, true);
            return;
        L74:
            return;
        L5:
            if ((r18 & 1) != 0) goto L7;
            r52 = true;
            goto L9
        }

        public final void c(int r42, ErrorCode r52, j r6) {
            l.g(r6, "debugData");
            r6.c();
            Http2Connection r53 = this.f14652b;
            monitor-enter(r53);
            int r02 = 0;
            Object[] r62 = r53.f14599b.values().toArray(new Http2Stream[0]);     // Catch: Throwable -> L18
            if (r62 == null) goto L17;
            r53.f14603f = true;     // Catch: Throwable -> L18
            monitor-exit(r53);
            Http2Stream[] r63 = (Http2Stream[]) r62;
            int r54 = r63.length;
        L9:
            if (r02 >= r54) goto L15;
            Http2Stream r12 = r63[r02];
            r02 = r02 + 1;
            if (r12.f14672a <= r42) goto L9;
            if (r12.h() == false) goto L9;
            r12.k(ErrorCode.f14558l);
            this.f14652b.f(r12.f14672a);
            goto L9
        L15:
            return;
        L17:
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");     // Catch: Throwable -> L18
        L18:
            th = move-exception;
            throw th;
        }

        public final void d(final int r11, final List r12, final boolean r13) {
            this.f14652b.getClass();
            if (r11 != 0) goto L5;
        L7:
            boolean r02 = false;
        L9:
            if (r02 == false) goto L12;
            final Http2Connection r03 = this.f14652b;
            r03.getClass();
            final String r52 = r03.f14600c + '[' + r11 + "] onHeaders";
            r03.f14606n.c(new Http2Connection$pushHeadersLater$$inlined$execute$default$1(r52, r03, r11, r12, r13), 0);
            return;
        L12:
            final Http2Connection r04 = this.f14652b;
            monitor-enter(r04);
            Http2Stream r42 = r04.d(r11);     // Catch: Throwable -> L31
            if (r42 == null) goto L17;
            monitor-exit(r04);
            r42.j(Util.v(r12), r13);
            return;
        L17:
            if (r04.f14603f == false) goto L21;
            monitor-exit(r04);
            return;
        L21:
            if (r11 > r04.f14601d) goto L25;
            monitor-exit(r04);
            return;
        L25:
            if ((r11 % 2) != (r04.f14602e % 2)) goto L28;
            monitor-exit(r04);
            return;
        L28:
            final Http2Stream r122 = new Http2Stream(r11, r04, false, r13, Util.v(r12));     // Catch: Throwable -> L31
            r04.f14601d = r11;     // Catch: Throwable -> L31
            r04.f14599b.put(Integer.valueOf(r11), r122);     // Catch: Throwable -> L31
            TaskQueue r132 = r04.f14604l.e();     // Catch: Throwable -> L31
            final String r112 = r04.f14600c + '[' + r11 + "] onStream";     // Catch: Throwable -> L31
            r132.c(new Http2Connection$ReaderRunnable$headers$lambda2$$inlined$execute$default$1(r112, r04, r122), 0);     // Catch: Throwable -> L31
            monitor-exit(r04);
            return;
        L31:
            th = move-exception;
            throw th;
        L5:
            if ((r11 & 1) != 0) goto L7;
            r02 = true;
            goto L9
        }

        public final void e(final int r52, final int r6, boolean r7) {
            if (r7 == false) goto L21;
            Http2Connection r62 = this.f14652b;
            monitor-enter(r62);
            if (r52 != 1) goto L8;
            r62.f14610r++;
        L23:
        L17:
            monitor-exit(r62);
            return;
        L8:
            if (r52 != 2) goto L10;
            r62.f14612t++;
            goto L23
        L10:
            if (r52 != 3) goto L17;
            r62.notifyAll();     // Catch: Throwable -> L13
        L13:
            th = move-exception;
            throw th;
        L21:
            Http2Connection r72 = this.f14652b;
            TaskQueue r02 = r72.f14605m;
            final String r73 = l.k(" ping", r72.f14600c);
            final Http2Connection r12 = this.f14652b;
            r02.c(new Http2Connection$ReaderRunnable$ping$$inlined$execute$default$1(r73, r12, r52, r6), 0);
        }

        public final void f(final int r52, final List r6) {
            final Http2Connection r02 = this.f14652b;
            r02.getClass();
            monitor-enter(r02);
        L9:
            th = move-exception;
            throw th;
        L5:
            if (r02.f14597E.contains(Integer.valueOf(r52)) == false) goto L11;
            r02.n(r52, ErrorCode.f14555d);     // Catch: Throwable -> L9
            monitor-exit(r02);
            return;
        L11:
            r02.f14597E.add(Integer.valueOf(r52));     // Catch: Throwable -> L9
            monitor-exit(r02);
            TaskQueue r12 = r02.f14606n;
            final String r22 = r02.f14600c + '[' + r52 + "] onRequest";
            r12.c(new Http2Connection$pushRequestLater$$inlined$execute$default$1(r22, r02, r52, r6), 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [okhttp3.internal.http2.Http2Connection] */
        /* JADX WARN: Type inference failed for: r3v0 */
        /* JADX WARN: Type inference failed for: r3v14 */
        /* JADX WARN: Type inference failed for: r3v15 */
        /* JADX WARN: Type inference failed for: r3v4 */
        /* JADX WARN: Type inference failed for: r3v5, types: [okhttp3.internal.http2.ErrorCode] */
        /* JADX WARN: Type inference failed for: r3v6 */
        /* JADX WARN: Type inference failed for: r3v8 */
        @Override // B5.a
        public final Object invoke() {
            ?? r02 = this.f14652b;
            Http2Reader r12 = this.f14651a;
            ErrorCode r22 = ErrorCode.f14556e;
            ?? r32 = 1;
            IOException e6 = null;
        L13:
            Throwable th = th;
        L30:
            r02.b(r32, r22, e6);
            Util.c(r12);
            throw th;
        L19:
            e = move-exception;
            e6 = e;
            ErrorCode r33 = r22;
        L26:
            r22 = ErrorCode.f14555d;     // Catch: Throwable -> L13
            r02.b(r22, r22, e6);
            r32 = r33;
        L12:
            Util.c(r12);
            return C1514n.f14137a;
        L24:
            th = move-exception;
            th = th;
        L18:
            r32 = r22;
            goto L30
        L4:
            if (r12.b(true, this) == false) goto L22;
        L34:
        L17:
            th = th;
            goto L18
        L7:
            if (r12.b(false, this) == true) goto L34;
            r33 = ErrorCode.f14554c;     // Catch: Throwable -> L17 IOException -> L19
            r22 = ErrorCode.f14559m;     // Catch: Throwable -> L13 IOException -> L15
            r02.b(r33, r22, null);
            r32 = r33;
        L15:
            e6 = e;
            goto L26
        L22:
            throw new IOException("Required SETTINGS preface not received");     // Catch: IOException -> L19 Throwable -> L24
        }
    }

    static {
        f14591F = new Companion(0);
        Settings r02 = new Settings();
        r02.c(7, 65535);
        r02.c(5, 16384);
        f14592G = r02;
    }

    public Http2Connection(Builder r7) {
        this.f14598a = r7.f14648f;
        this.f14599b = new LinkedHashMap();
        String r02 = r7.f14645c;
        if (r02 == null) goto L20;
        this.f14600c = r02;
        this.f14602e = 3;
        TaskRunner r22 = r7.f14643a;
        this.f14604l = r22;
        TaskQueue r32 = r22.e();
        this.f14605m = r32;
        this.f14606n = r22.e();
        this.f14607o = r22.e();
        this.f14608p = r7.g;
        Settings r23 = new Settings();
        r23.c(7, 16777216);
        this.f14614v = r23;
        this.f14615w = f14592G;
        this.f14593A = r2.a();
        Socket r24 = r7.f14644b;
        if (r24 == null) goto L18;
        this.f14594B = r24;
        s r42 = r7.f14647e;
        if (r42 == null) goto L16;
        this.f14595C = new Http2Writer(r42);
        t r52 = r7.f14646d;
        if (r52 == null) goto L14;
        this.f14596D = new ReaderRunnable(this, new Http2Reader(r52));
        this.f14597E = new LinkedHashSet();
        int r72 = r7.f14649h;
        if (r72 == 0) goto L22;
        final long r12 = TimeUnit.MILLISECONDS.toNanos(r72);
        final String r73 = l.k(" ping", r02);
        r32.c(new Http2Connection$special$$inlined$schedule$1(r73, this, r12), r12);
        return;
    L22:
        return;
    L14:
        l.l("source");
        throw null;
    L16:
        l.l("sink");
        throw null;
    L18:
        l.l("socket");
        throw null;
    L20:
        l.l("connectionName");
        throw null;
    }

    public final void b(ErrorCode r42, ErrorCode r52, IOException r6) {
        byte[] r02 = Util.f14379a;
        h(r42);     // Catch: IOException -> L30
    L4:
        monitor-enter(this);
        int r03 = 0;
        if (this.f14599b.isEmpty() == true) goto L14;
        Object[] r43 = this.f14599b.values().toArray(new Http2Stream[0]);     // Catch: Throwable -> L12
        if (r43 == null) goto L11;
        this.f14599b.clear();     // Catch: Throwable -> L12
    L15:
        monitor-exit(this);
        Http2Stream[] r44 = (Http2Stream[]) r43;
        if (r44 == null) goto L38;
        int r12 = r44.length;
    L20:
        if (r03 >= r12) goto L38;
        r44[r03].c(r52, r6);     // Catch: IOException -> L31
    L23:
        r03 = r03 + 1;
    L38:
        this.f14595C.close();     // Catch: IOException -> L32
    L34:
        this.f14594B.close();     // Catch: IOException -> L33
    L26:
        this.f14605m.f();
        this.f14606n.f();
        this.f14607o.f();
        return;
    L11:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");     // Catch: Throwable -> L12
    L14:
        r43 = null;
    L12:
        th = move-exception;
        throw th;
    }

    public final void c(IOException r22) {
        ErrorCode r02 = ErrorCode.f14555d;
        b(r02, r02, r22);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        b(ErrorCode.f14554c, ErrorCode.f14559m, null);
    }

    public final synchronized Http2Stream d(int r22) {
        monitor-enter(this);
        Http2Stream r23 = (Http2Stream) this.f14599b.get(Integer.valueOf(r22));     // Catch: Throwable -> L6
        monitor-exit(this);
        return r23;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized boolean e(long r7) {
        monitor-enter(this);
    L15:
        th = move-exception;
        throw th;
    L5:
        if (this.f14603f == false) goto L9;
        monitor-exit(this);
        return false;
    L9:
        if (this.f14612t >= this.f14611s) goto L17;
        if (r7 < this.f14613u) goto L17;
        monitor-exit(this);
        return false;
    L17:
        monitor-exit(this);
        return true;
    }

    public final synchronized Http2Stream f(int r22) {
        monitor-enter(this);
        Http2Stream r23 = (Http2Stream) this.f14599b.remove(Integer.valueOf(r22));     // Catch: Throwable -> L6
        notifyAll();     // Catch: Throwable -> L6
        monitor-exit(this);
        return r23;
    L6:
        th = move-exception;
        throw th;
    }

    public final void flush() {
        this.f14595C.flush();
    }

    public final void h(ErrorCode r52) {
        Http2Writer r02 = this.f14595C;
        monitor-enter(r02);
        monitor-enter(this);     // Catch: Throwable -> L10
    L18:
        th = move-exception;
        throw th;     // Catch: Throwable -> L10
    L6:
        if (this.f14603f == false) goto L13;
        monitor-exit(this);     // Catch: Throwable -> L10
        monitor-exit(r02);
        return;
    L13:
        this.f14603f = true;     // Catch: Throwable -> L18
        int r12 = this.f14601d;     // Catch: Throwable -> L18
        monitor-exit(this);     // Catch: Throwable -> L10
        this.f14595C.e(r12, r52, Util.f14379a);     // Catch: Throwable -> L10
        monitor-exit(r02);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    public final synchronized void k(long r32) {
        monitor-enter(this);
        long r02 = this.f14616x + r32;     // Catch: Throwable -> L7
        this.f14616x = r02;     // Catch: Throwable -> L7
        long r03 = r02 - this.f14617y;     // Catch: Throwable -> L7
        if (r03 < (this.f14614v.a() / 2)) goto L9;
        o(0, r03);     // Catch: Throwable -> L7
        this.f14617y += r03;
    L9:
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final void m(int r9, boolean r10, g r11, long r12) {
        if (r12 != 0) goto L7;
        this.f14595C.c(r10, r9, r11, 0);
        return;
    L7:
        if (r12 <= 0) goto L32;
        monitor-enter(this);
    L33:
        long r42 = this.f14618z;     // Catch: Throwable -> L14 InterruptedException -> L28
        long r6 = this.f14593A;     // Catch: Throwable -> L14 InterruptedException -> L28
        if (r42 < r6) goto L19;
        if (this.f14599b.containsKey(Integer.valueOf(r9)) == false) goto L17;
        wait();     // Catch: Throwable -> L14 InterruptedException -> L28
        goto L33
    L17:
        throw new IOException("stream closed");     // Catch: Throwable -> L14 InterruptedException -> L28
    L19:
        int r22 = Math.min((int) Math.min(r12, r6 - r42), this.f14595C.f14698c);     // Catch: Throwable -> L14
        long r62 = r22;
        this.f14618z += r62;
        monitor-exit(this);
        r12 = r12 - r62;
        Http2Writer r43 = this.f14595C;
        if (r10 == true) goto L24;
    L26:
        boolean r52 = false;
    L27:
        r43.c(r52, r9, r11, r22);
        goto L7
    L24:
        if (r12 != 0) goto L26;
        r52 = true;
    L14:
        th = move-exception;
        throw th;
    L28:
        Thread.currentThread().interrupt();     // Catch: Throwable -> L14
        throw new InterruptedIOException();     // Catch: Throwable -> L14
    }

    public final void n(final int r52, final ErrorCode r6) {
        final String r02 = this.f14600c + '[' + r52 + "] writeSynReset";
        this.f14605m.c(new Http2Connection$writeSynResetLater$$inlined$execute$default$1(r02, this, r52, r6), 0);
    }

    public final void o(final int r9, final long r10) {
        final String r32 = this.f14600c + '[' + r9 + "] windowUpdate";
        this.f14605m.c(new Http2Connection$writeWindowUpdateLater$$inlined$execute$default$1(r32, this, r9, r10), 0);
    }
}
