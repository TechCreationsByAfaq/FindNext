package okhttp3.internal.connection;

import Y5.g;
import Y5.l;
import Y5.m;
import Y5.s;
import Y5.t;
import Y5.x;
import Y5.z;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.Socket;
import okhttp3.EventListener;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.internal.http.ExchangeCodec;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.StreamResetException;

/* loaded from: classes.dex */
public final class Exchange {

    /* renamed from: a, reason: collision with root package name */
    public final RealCall f14420a;

    /* renamed from: b, reason: collision with root package name */
    public final EventListener f14421b;

    /* renamed from: c, reason: collision with root package name */
    public final ExchangeFinder f14422c;

    /* renamed from: d, reason: collision with root package name */
    public final ExchangeCodec f14423d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f14424e;

    /* renamed from: f, reason: collision with root package name */
    public final RealConnection f14425f;

    public final class RequestBodySink extends l {

        /* renamed from: b, reason: collision with root package name */
        public final long f14426b;

        /* renamed from: c, reason: collision with root package name */
        public boolean f14427c;

        /* renamed from: d, reason: collision with root package name */
        public long f14428d;

        /* renamed from: e, reason: collision with root package name */
        public boolean f14429e;

        /* renamed from: f, reason: collision with root package name */
        public final /* synthetic */ Exchange f14430f;

        public RequestBodySink(Exchange r22, x r32, long r42) {
            kotlin.jvm.internal.l.g(r22, "this$0");
            kotlin.jvm.internal.l.g(r32, "delegate");
            this.f14430f = r22;
            super(r32);
            this.f14426b = r42;
        }

        public final IOException b(IOException r8) {
            if (this.f14427c == false) goto L5;
            return r8;
        L5:
            this.f14427c = true;
            long r22 = this.f14428d;
            return this.f14430f.a(r22, false, true, r8);
        }

        @Override // Y5.l, Y5.x, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            if (this.f14429e == false) goto L5;
            return;
        L5:
            this.f14429e = true;
            long r02 = this.f14426b;
            if (r02 != (-1)) goto L8;
        L17:
            super.close();     // Catch: IOException -> L14
            b(null);     // Catch: IOException -> L14
            return;
        L14:
            e = move-exception;
            throw b(e);
        L8:
            if (this.f14428d == r02) goto L17;
            throw new ProtocolException("unexpected end of stream");
        }

        @Override // Y5.l, Y5.x, java.io.Flushable
        public final void flush() {
            super.flush();     // Catch: IOException -> L4
            return;
        L4:
            e = move-exception;
            throw b(e);
        }

        @Override // Y5.l, Y5.x
        public final void i(long r52, g r7) {
            if (this.f14429e == true) goto L17;
            long r02 = this.f14426b;
            if (r02 != (-1)) goto L7;
        L18:
            super.i(r52, r7);     // Catch: IOException -> L13
            this.f14428d += r52;
            return;
        L13:
            e = move-exception;
            throw b(e);
        L7:
            if ((this.f14428d + r52) <= r02) goto L18;
            throw new ProtocolException("expected " + r02 + " bytes but received " + (this.f14428d + r52));
        L17:
            throw new IllegalStateException("closed");
        }
    }

    public final class ResponseBodySource extends m {

        /* renamed from: b, reason: collision with root package name */
        public final long f14431b;

        /* renamed from: c, reason: collision with root package name */
        public long f14432c;

        /* renamed from: d, reason: collision with root package name */
        public boolean f14433d;

        /* renamed from: e, reason: collision with root package name */
        public boolean f14434e;

        /* renamed from: f, reason: collision with root package name */
        public boolean f14435f;

        /* renamed from: l, reason: collision with root package name */
        public final /* synthetic */ Exchange f14436l;

        public ResponseBodySource(Exchange r22, z r32, long r42) {
            kotlin.jvm.internal.l.g(r22, "this$0");
            kotlin.jvm.internal.l.g(r32, "delegate");
            this.f14436l = r22;
            super(r32);
            this.f14431b = r42;
            this.f14433d = true;
            if (r42 != 0) goto L6;
            b(null);
            return;
        }

        public final IOException b(IOException r9) {
            if (this.f14434e == false) goto L5;
            return r9;
        L5:
            this.f14434e = true;
            if (r9 == null) goto L8;
        L10:
            long r32 = this.f14432c;
            return this.f14436l.a(r32, true, false, r9);
        L8:
            if (this.f14433d == false) goto L10;
            this.f14433d = false;
            Exchange r02 = this.f14436l;
            r02.f14421b.responseBodyStart(r02.f14420a);
            goto L10
        }

        @Override // Y5.m, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            if (this.f14435f == false) goto L5;
            return;
        L5:
            this.f14435f = true;
            super.close();     // Catch: IOException -> L8
            b(null);     // Catch: IOException -> L8
            return;
        L8:
            e = move-exception;
            throw b(e);
        }

        @Override // Y5.m, Y5.z
        public final long g(long r9, g r11) {
            kotlin.jvm.internal.l.g(r11, "sink");
            if (this.f14435f == true) goto L28;
            long r92 = this.f7564a.g(r9, r11);     // Catch: IOException -> L7
            if (this.f14433d == false) goto L10;
            this.f14433d = false;     // Catch: IOException -> L7
            Exchange r112 = this.f14436l;     // Catch: IOException -> L7
            r112.f14421b.responseBodyStart(r112.f14420a);     // Catch: IOException -> L7
        L10:
            if (r92 != (-1)) goto L14;
            b(null);     // Catch: IOException -> L7
            return -1;
        L14:
            long r42 = this.f14432c + r92;
            long r6 = this.f14431b;
            if (r6 != (-1)) goto L17;
        L21:
            this.f14432c = r42;     // Catch: IOException -> L7
            if (r42 != r6) goto L24;
            b(null);     // Catch: IOException -> L7
        L24:
            return r92;
        L17:
            if (r42 <= r6) goto L21;
            throw new ProtocolException("expected " + r6 + " bytes but received " + r42);     // Catch: IOException -> L7
        L7:
            e = move-exception;
            throw b(e);
        L28:
            throw new IllegalStateException("closed");
        }
    }

    public Exchange(RealCall r22, EventListener r32, ExchangeFinder r42, ExchangeCodec r52) {
        kotlin.jvm.internal.l.g(r22, "call");
        kotlin.jvm.internal.l.g(r32, "eventListener");
        kotlin.jvm.internal.l.g(r42, "finder");
        this.f14420a = r22;
        this.f14421b = r32;
        this.f14422c = r42;
        this.f14423d = r52;
        this.f14425f = r52.h();
    }

    public final IOException a(long r32, boolean r52, boolean r6, IOException r7) {
        if (r7 == null) goto L4;
        e(r7);
    L4:
        EventListener r02 = this.f14421b;
        RealCall r12 = this.f14420a;
        if (r6 == false) goto L9;
        if (r7 == null) goto L8;
        r02.requestFailed(r12, r7);
        goto L9
    L8:
        r02.requestBodyEnd(r12, r32);
    L9:
        if (r52 == false) goto L14;
        if (r7 == null) goto L12;
        r02.responseFailed(r12, r7);
        goto L14
    L12:
        r02.responseBodyEnd(r12, r32);
    L14:
        return r12.h(this, r6, r52, r7);
    }

    public final x b(Request r42, boolean r52) {
        this.f14424e = r52;
        RequestBody r53 = r42.f14325d;
        kotlin.jvm.internal.l.d(r53);
        long r02 = r53.contentLength();
        this.f14421b.requestBodyStart(this.f14420a);
        return new RequestBodySink(this, this.f14423d.f(r42, r02), r02);
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [okhttp3.internal.connection.RealConnection$newWebSocketStreams$1] */
    public final RealConnection$newWebSocketStreams$1 c() {
        RealCall r02 = this.f14420a;
        if (r02.f14455p == true) goto L7;
        r02.f14455p = true;
        r02.f14450f.j();
        RealConnection r03 = this.f14423d.h();
        r03.getClass();
        Socket r12 = r03.f14470d;
        kotlin.jvm.internal.l.d(r12);
        final t r22 = r03.f14473h;
        kotlin.jvm.internal.l.d(r22);
        final s r32 = r03.f14474i;
        kotlin.jvm.internal.l.d(r32);
        r12.setSoTimeout(0);
        r03.l();
        return new RealConnection$newWebSocketStreams$1(r22, r32, this);
    L7:
        throw new IllegalStateException("Check failed.");
    }

    public final Response.Builder d(boolean r32) {
        Response.Builder r33 = this.f14423d.g(r32);     // Catch: IOException -> L7
        if (r33 == null) goto L6;
        r33.f14364m = this;     // Catch: IOException -> L7
    L6:
        return r33;
    L7:
        e = move-exception;
        this.f14421b.responseFailed(this.f14420a, e);
        e(e);
        throw e;
    }

    public final void e(IOException r6) {
        this.f14422c.c(r6);
        RealConnection r02 = this.f14423d.h();
        RealCall r12 = this.f14420a;
        monitor-enter(r02);
        kotlin.jvm.internal.l.g(r12, "call");     // Catch: Throwable -> L11
        if ((r6 instanceof StreamResetException) == false) goto L20;
        if (((StreamResetException) r6).f14712a != ErrorCode.f14558l) goto L14;
        int r62 = r02.f14478n + 1;     // Catch: Throwable -> L11
        r02.f14478n = r62;     // Catch: Throwable -> L11
        if (r62 <= 1) goto L29;
        r02.j = true;     // Catch: Throwable -> L11
        r02.f14476l++;
    L29:
        monitor-exit(r02);
        return;
    L14:
        if (((StreamResetException) r6).f14712a == ErrorCode.f14559m) goto L16;
    L18:
        r02.j = true;     // Catch: Throwable -> L11
        r02.f14476l++;
        goto L29
    L16:
        if (r12.f14460u == false) goto L18;
    L20:
        if (r02.g == null) goto L22;
        boolean r22 = true;
    L23:
        if (r22 == true) goto L25;
    L26:
        r02.j = true;     // Catch: Throwable -> L11
        if (r02.f14477m != 0) goto L29;
        RealConnection.d(r12.f14445a, r02.f14468b, r6);     // Catch: Throwable -> L11
        r02.f14476l++;
        goto L29
    L25:
        if ((r6 instanceof ConnectionShutdownException) == false) goto L29;
    L22:
        r22 = false;
    L11:
        th = move-exception;
        throw th;
    }
}
