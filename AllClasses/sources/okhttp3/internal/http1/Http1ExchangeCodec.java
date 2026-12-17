package okhttp3.internal.http1;

import K5.f;
import K5.m;
import Y5.B;
import Y5.g;
import Y5.n;
import Y5.s;
import Y5.t;
import Y5.x;
import Y5.z;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.l;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.internal.Util;
import okhttp3.internal.connection.RealConnection;
import okhttp3.internal.http.ExchangeCodec;
import okhttp3.internal.http.HttpHeaders;
import okhttp3.internal.http.RequestLine;
import okhttp3.internal.http.StatusLine;

/* loaded from: classes.dex */
public final class Http1ExchangeCodec implements ExchangeCodec {

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f14530h = 0;

    /* renamed from: a, reason: collision with root package name */
    public final OkHttpClient f14531a;

    /* renamed from: b, reason: collision with root package name */
    public final RealConnection f14532b;

    /* renamed from: c, reason: collision with root package name */
    public final t f14533c;

    /* renamed from: d, reason: collision with root package name */
    public final s f14534d;

    /* renamed from: e, reason: collision with root package name */
    public int f14535e;

    /* renamed from: f, reason: collision with root package name */
    public final HeadersReader f14536f;
    public Headers g;

    public abstract class AbstractSource implements z {

        /* renamed from: a, reason: collision with root package name */
        public final n f14537a;

        /* renamed from: b, reason: collision with root package name */
        public boolean f14538b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Http1ExchangeCodec f14539c;

        public AbstractSource(Http1ExchangeCodec r22) {
            l.g(r22, "this$0");
            this.f14539c = r22;
            this.f14537a = new n(r22.f14533c.f7580a.a());
        }

        @Override // Y5.z
        public final B a() {
            return this.f14537a;
        }

        public final void b() {
            Http1ExchangeCodec r02 = this.f14539c;
            int r12 = r02.f14535e;
            if (r12 != 6) goto L6;
            return;
        L6:
            if (r12 != 5) goto L10;
            n r13 = this.f14537a;
            B r32 = r13.f7565e;
            r13.f7565e = B.f7529d;
            r32.a();
            r32.b();
            r02.f14535e = 6;
            return;
        L10:
            throw new IllegalStateException(l.k(Integer.valueOf(r02.f14535e), "state: "));
        }

        @Override // Y5.z
        public long g(long r32, g r52) {
            Http1ExchangeCodec r02 = this.f14539c;
            l.g(r52, "sink");
            return r02.f14533c.g(r32, r52);
        L5:
            e = move-exception;
            r02.f14532b.l();
            b();
            throw e;
        }
    }

    public final class ChunkedSink implements x {

        /* renamed from: a, reason: collision with root package name */
        public final n f14540a;

        /* renamed from: b, reason: collision with root package name */
        public boolean f14541b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Http1ExchangeCodec f14542c;

        public ChunkedSink(Http1ExchangeCodec r22) {
            l.g(r22, "this$0");
            this.f14542c = r22;
            this.f14540a = new n(r22.f14534d.f7577a.a());
        }

        @Override // Y5.x
        public final B a() {
            return this.f14540a;
        }

        @Override // Y5.x, java.io.Closeable, java.lang.AutoCloseable
        public final synchronized void close() {
            monitor-enter(this);
        L11:
            th = move-exception;
            throw th;
        L4:
            if (this.f14541b == false) goto L8;
            monitor-exit(this);
            return;
        L8:
            this.f14541b = true;     // Catch: Throwable -> L11
            this.f14542c.f14534d.l("0\r\n\r\n");     // Catch: Throwable -> L11
            Http1ExchangeCodec r02 = this.f14542c;     // Catch: Throwable -> L11
            n r12 = this.f14540a;     // Catch: Throwable -> L11
            r02.getClass();     // Catch: Throwable -> L11
            B r03 = r12.f7565e;     // Catch: Throwable -> L11
            r12.f7565e = B.f7529d;     // Catch: Throwable -> L11
            r03.a();     // Catch: Throwable -> L11
            r03.b();     // Catch: Throwable -> L11
            this.f14542c.f14535e = 3;     // Catch: Throwable -> L11
            monitor-exit(this);
        }

        @Override // Y5.x, java.io.Flushable
        public final synchronized void flush() {
            monitor-enter(this);
        L10:
            th = move-exception;
            throw th;
        L4:
            if (this.f14541b == false) goto L7;
            monitor-exit(this);
            return;
        L7:
            this.f14542c.f14534d.flush();     // Catch: Throwable -> L10
            monitor-exit(this);
        }

        @Override // Y5.x
        public final void i(long r52, g r7) {
            if (this.f14541b == true) goto L14;
            if (r52 != 0) goto L7;
            return;
        L7:
            Http1ExchangeCodec r02 = this.f14542c;
            s r22 = r02.f14534d;
            if (r22.f7579c == true) goto L12;
            r22.f7578b.I(r52);
            r22.b();
            s r03 = r02.f14534d;
            r03.l("\r\n");
            r03.i(r52, r7);
            r03.l("\r\n");
            return;
        L12:
            throw new IllegalStateException("closed");
        L14:
            throw new IllegalStateException("closed");
        }
    }

    public final class ChunkedSource extends AbstractSource {

        /* renamed from: d, reason: collision with root package name */
        public final HttpUrl f14543d;

        /* renamed from: e, reason: collision with root package name */
        public long f14544e;

        /* renamed from: f, reason: collision with root package name */
        public boolean f14545f;

        /* renamed from: l, reason: collision with root package name */
        public final /* synthetic */ Http1ExchangeCodec f14546l;

        public ChunkedSource(Http1ExchangeCodec r22, HttpUrl r32) {
            l.g(r22, "this$0");
            l.g(r32, "url");
            this.f14546l = r22;
            super(r22);
            this.f14543d = r32;
            this.f14544e = -1;
            this.f14545f = true;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            if (this.f14538b == false) goto L6;
            return;
        L6:
            if (this.f14545f == true) goto L8;
        L10:
            this.f14538b = true;
            return;
        L8:
            if (Util.h(this, TimeUnit.MILLISECONDS) == true) goto L10;
            this.f14546l.f14532b.l();
            b();
            goto L10
        }

        @Override // okhttp3.internal.http1.Http1ExchangeCodec.AbstractSource, Y5.z
        public final long g(long r13, g r15) {
            l.g(r15, "sink");
            if (r13 < 0) goto L54;
            if (this.f14538b == true) goto L52;
            if (this.f14545f == true) goto L9;
            return -1;
        L9:
            long r52 = this.f14544e;
            Http1ExchangeCodec r7 = this.f14546l;
            if (r52 == 0) goto L14;
            if (r52 == (-1)) goto L14;
        L41:
            long r132 = super.g(Math.min(r13, this.f14544e), r15);
            if (r132 == (-1)) goto L45;
            this.f14544e -= r132;
            return r132;
        L45:
            r7.f14532b.l();
            ProtocolException r133 = new ProtocolException("unexpected end of stream");
            b();
            throw r133;
        L14:
            if (r52 == (-1)) goto L55;
            r7.f14533c.o(Long.MAX_VALUE);
        L55:
            this.f14544e = r7.f14533c.h();     // Catch: NumberFormatException -> L23
            String r53 = f.C0(r7.f14533c.o(Long.MAX_VALUE)).toString();     // Catch: NumberFormatException -> L23
            if (this.f14544e < 0) goto L48;
            if (r53.length() <= 0) goto L26;
            if (m.i0(r53, ";", false) == false) goto L48;
        L26:
            if (this.f14544e != 0) goto L39;
            this.f14545f = false;
            HeadersReader r02 = r7.f14536f;
            r02.getClass();
            Headers.Builder r12 = new Headers.Builder();
        L28:
            String r22 = r02.f14528a.o(r02.f14529b);
            r02.f14529b -= r22.length();
            if (r22.length() == 0) goto L30;
            int r9 = f.r0(r22, ':', 1, 4);
            if (r9 != (-1)) goto L33;
            if (r22.charAt(0) == ':') goto L36;
            r12.b("", r22);
            goto L28
        L36:
            String r23 = r22.substring(1);
            l.f(r23, "this as java.lang.String).substring(startIndex)");
            r12.b("", r23);
            goto L28
        L33:
            String r54 = r22.substring(0, r9);
            l.f(r54, "this as java.lang.String…ing(startIndex, endIndex)");
            String r24 = r22.substring(r9 + 1);
            l.f(r24, "this as java.lang.String).substring(startIndex)");
            r12.b(r54, r24);
            goto L28
        L30:
            r7.g = r12.c();
            OkHttpClient r03 = r7.f14531a;
            l.d(r03);
            Headers r14 = r7.g;
            l.d(r14);
            HttpHeaders.d(r03.f14276o, this.f14543d, r14);
            b();
        L39:
            if (this.f14545f == true) goto L41;
            return -1;
        L48:
            throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.f14544e + r53 + '\"');     // Catch: NumberFormatException -> L23
        L23:
            e = move-exception;
            throw new ProtocolException(e.getMessage());
        L52:
            throw new IllegalStateException("closed");
        L54:
            throw new IllegalArgumentException(l.k(Long.valueOf(r13), "byteCount < 0: ").toString());
        }
    }

    public static final class Companion {
        public /* synthetic */ Companion(int r12) {
            this();
        }

        private Companion() {
        }
    }

    public final class FixedLengthSource extends AbstractSource {

        /* renamed from: d, reason: collision with root package name */
        public long f14547d;

        /* renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Http1ExchangeCodec f14548e;

        public FixedLengthSource(Http1ExchangeCodec r32, long r42) {
            l.g(r32, "this$0");
            this.f14548e = r32;
            super(r32);
            this.f14547d = r42;
            if (r42 != 0) goto L6;
            b();
            return;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            if (this.f14538b == false) goto L6;
            return;
        L6:
            if (this.f14547d != 0) goto L8;
        L10:
            this.f14538b = true;
            return;
        L8:
            if (Util.h(this, TimeUnit.MILLISECONDS) == true) goto L10;
            this.f14548e.f14532b.l();
            b();
            goto L10
        }

        @Override // okhttp3.internal.http1.Http1ExchangeCodec.AbstractSource, Y5.z
        public final long g(long r8, g r10) {
            l.g(r10, "sink");
            if (r8 < 0) goto L20;
            if (this.f14538b == true) goto L18;
            long r22 = this.f14547d;
            if (r22 != 0) goto L9;
            return -1;
        L9:
            long r82 = super.g(Math.min(r22, r8), r10);
            if (r82 == (-1)) goto L15;
            long r23 = this.f14547d - r82;
            this.f14547d = r23;
            if (r23 != 0) goto L14;
            b();
        L14:
            return r82;
        L15:
            this.f14548e.f14532b.l();
            ProtocolException r83 = new ProtocolException("unexpected end of stream");
            b();
            throw r83;
        L18:
            throw new IllegalStateException("closed");
        L20:
            throw new IllegalArgumentException(l.k(Long.valueOf(r8), "byteCount < 0: ").toString());
        }
    }

    public final class KnownLengthSink implements x {

        /* renamed from: a, reason: collision with root package name */
        public final n f14549a;

        /* renamed from: b, reason: collision with root package name */
        public boolean f14550b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Http1ExchangeCodec f14551c;

        public KnownLengthSink(Http1ExchangeCodec r22) {
            l.g(r22, "this$0");
            this.f14551c = r22;
            this.f14549a = new n(r22.f14534d.f7577a.a());
        }

        @Override // Y5.x
        public final B a() {
            return this.f14549a;
        }

        @Override // Y5.x, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            if (this.f14550b == false) goto L5;
            return;
        L5:
            this.f14550b = true;
            int r02 = Http1ExchangeCodec.f14530h;
            Http1ExchangeCodec r03 = this.f14551c;
            r03.getClass();
            n r12 = this.f14549a;
            B r22 = r12.f7565e;
            r12.f7565e = B.f7529d;
            r22.a();
            r22.b();
            r03.f14535e = 3;
        }

        @Override // Y5.x, java.io.Flushable
        public final void flush() {
            if (this.f14550b == false) goto L5;
            return;
        L5:
            this.f14551c.f14534d.flush();
        }

        @Override // Y5.x
        public final void i(long r6, g r8) {
            if (this.f14550b == true) goto L15;
            long r02 = r8.f7555b;
            byte[] r22 = Util.f14379a;
            if (r6 < 0) goto L13;
            if (0 > r02) goto L13;
            if (r02 < r6) goto L13;
            this.f14551c.f14534d.i(r6, r8);
            return;
        L13:
            throw new ArrayIndexOutOfBoundsException();
        L15:
            throw new IllegalStateException("closed");
        }
    }

    public final class UnknownLengthSource extends AbstractSource {

        /* renamed from: d, reason: collision with root package name */
        public boolean f14552d;

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            if (this.f14538b == false) goto L6;
            return;
        L6:
            if (this.f14552d == true) goto L8;
            b();
        L8:
            this.f14538b = true;
        }

        @Override // okhttp3.internal.http1.Http1ExchangeCodec.AbstractSource, Y5.z
        public final long g(long r42, g r6) {
            l.g(r6, "sink");
            if (r42 < 0) goto L17;
            if (this.f14538b == true) goto L15;
            if (this.f14552d == false) goto L9;
            return -1;
        L9:
            long r43 = super.g(r42, r6);
            if (r43 != (-1)) goto L13;
            this.f14552d = true;
            b();
            return -1;
        L13:
            return r43;
        L15:
            throw new IllegalStateException("closed");
        L17:
            throw new IllegalArgumentException(l.k(Long.valueOf(r42), "byteCount < 0: ").toString());
        }
    }

    static {
        new Companion(0);
    }

    public Http1ExchangeCodec(OkHttpClient r22, RealConnection r32, t r42, s r52) {
        l.g(r32, "connection");
        l.g(r42, "source");
        l.g(r52, "sink");
        this.f14531a = r22;
        this.f14532b = r32;
        this.f14533c = r42;
        this.f14534d = r52;
        this.f14536f = new HeadersReader(r42);
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public final void a() {
        this.f14534d.flush();
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public final void b(Request r52) {
        RequestLine r02 = RequestLine.f14522a;
        Proxy.Type r12 = this.f14532b.f14468b.f14369b.type();
        l.f(r12, "connection.route().proxy.type()");
        r02.getClass();
        StringBuilder r03 = new StringBuilder();
        r03.append(r52.f14323b);
        r03.append(' ');
        HttpUrl r22 = r52.f14322a;
        if (r22.f14243i == false) goto L5;
    L7:
        r03.append(RequestLine.a(r22));
    L8:
        r03.append(" HTTP/1.1");
        String r04 = r03.toString();
        l.f(r04, "StringBuilder().apply(builderAction).toString()");
        k(r52.f14324c, r04);
        return;
    L5:
        if (r12 != Proxy.Type.HTTP) goto L7;
        r03.append(r22);
        goto L8
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public final void c() {
        this.f14534d.flush();
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public final void cancel() {
        Socket r02 = this.f14532b.f14469c;
        if (r02 == null) goto L7;
        Util.d(r02);
        return;
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public final long d(Response r32) {
        if (HttpHeaders.a(r32) == true) goto L6;
        return 0;
    L6:
        if ("chunked".equalsIgnoreCase(Response.b("Transfer-Encoding", r32)) == false) goto L9;
        return -1;
    L9:
        return Util.k(r32);
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public final z e(Response r9) {
        if (HttpHeaders.a(r9) == true) goto L6;
        return i(0);
    L6:
        if ("chunked".equalsIgnoreCase(Response.b("Transfer-Encoding", r9)) == false) goto L12;
        HttpUrl r92 = r9.f14341a.f14322a;
        int r02 = this.f14535e;
        if (r02 != 4) goto L11;
        this.f14535e = 5;
        return new ChunkedSource(this, r92);
    L11:
        throw new IllegalStateException(l.k(Integer.valueOf(r02), "state: ").toString());
    L12:
        long r42 = Util.k(r9);
        if (r42 != (-1)) goto L23;
        int r93 = this.f14535e;
        if (r93 != 4) goto L20;
        this.f14535e = 5;
        this.f14532b.l();
        return new UnknownLengthSource(this);
    L20:
        throw new IllegalStateException(l.k(Integer.valueOf(r93), "state: ").toString());
    L23:
        return i(r42);
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public final x f(Request r6, long r7) {
        RequestBody r02 = r6.f14325d;
        if (r02 == null) goto L10;
        if (r02.isDuplex() == false) goto L10;
        throw new ProtocolException("Duplex connections are not supported for HTTP/1");
    L10:
        if ("chunked".equalsIgnoreCase(r6.f14324c.c("Transfer-Encoding")) == false) goto L17;
        int r62 = this.f14535e;
        if (r62 != 1) goto L15;
        this.f14535e = 2;
        return new ChunkedSink(this);
    L15:
        throw new IllegalStateException(l.k(Integer.valueOf(r62), "state: ").toString());
    L17:
        if (r7 == (-1)) goto L25;
        int r63 = this.f14535e;
        if (r63 != 1) goto L23;
        this.f14535e = 2;
        return new KnownLengthSink(this);
    L23:
        throw new IllegalStateException(l.k(Integer.valueOf(r63), "state: ").toString());
    L25:
        throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public final Response.Builder g(boolean r13) {
        HeadersReader r02 = this.f14536f;
        int r12 = this.f14535e;
        if (r12 == 1) goto L33;
        if (r12 == 3) goto L33;
        throw new IllegalStateException(l.k(Integer.valueOf(r12), "state: ").toString());
    L33:
        StatusLine.Companion r14 = StatusLine.f14524d;     // Catch: EOFException -> L19
        String r42 = r02.f14528a.o(r02.f14529b);     // Catch: EOFException -> L19
        r02.f14529b -= r42.length();
        r14.getClass();     // Catch: EOFException -> L19
        StatusLine r15 = StatusLine.Companion.a(r42);     // Catch: EOFException -> L19
        int r43 = r15.f14526b;
        Response.Builder r52 = new Response.Builder();     // Catch: EOFException -> L19
        Protocol r6 = r15.f14525a;     // Catch: EOFException -> L19
        l.g(r6, "protocol");     // Catch: EOFException -> L19
        r52.f14355b = r6;     // Catch: EOFException -> L19
        r52.f14356c = r43;     // Catch: EOFException -> L19
        String r16 = r15.f14527c;     // Catch: EOFException -> L19
        l.g(r16, "message");     // Catch: EOFException -> L19
        r52.f14357d = r16;     // Catch: EOFException -> L19
        Headers.Builder r17 = new Headers.Builder();     // Catch: EOFException -> L19
    L11:
        String r62 = r02.f14528a.o(r02.f14529b);     // Catch: EOFException -> L19
        r02.f14529b -= r62.length();
        if (r62.length() == 0) goto L13;
        int r8 = f.r0(r62, ':', 1, 4);     // Catch: EOFException -> L19
        if (r8 != (-1)) goto L25;
        if (r62.charAt(0) == ':') goto L28;
        r17.b("", r62);     // Catch: EOFException -> L19
        goto L11
    L28:
        String r63 = r62.substring(1);     // Catch: EOFException -> L19
        l.f(r63, "this as java.lang.String).substring(startIndex)");     // Catch: EOFException -> L19
        r17.b("", r63);     // Catch: EOFException -> L19
        goto L11
    L25:
        String r7 = r62.substring(0, r8);     // Catch: EOFException -> L19
        l.f(r7, "this as java.lang.String…ing(startIndex, endIndex)");     // Catch: EOFException -> L19
        String r64 = r62.substring(r8 + 1);     // Catch: EOFException -> L19
        l.f(r64, "this as java.lang.String).substring(startIndex)");     // Catch: EOFException -> L19
        r17.b(r7, r64);     // Catch: EOFException -> L19
        goto L11
    L13:
        r52.f14359f = r17.c().k();     // Catch: EOFException -> L19
        if (r13 == false) goto L17;
        if (r43 != 100) goto L17;
        return null;
    L17:
        if (r43 != 100) goto L21;
        this.f14535e = 3;     // Catch: EOFException -> L19
        return r52;
    L21:
        this.f14535e = 4;     // Catch: EOFException -> L19
        return r52;
    L19:
        e = move-exception;
        throw new IOException(l.k(this.f14532b.f14468b.f14368a.f14146h.f(), "unexpected end of stream on "), e);
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public final RealConnection h() {
        return this.f14532b;
    }

    public final z i(long r32) {
        int r02 = this.f14535e;
        if (r02 != 4) goto L7;
        this.f14535e = 5;
        return new FixedLengthSource(this, r32);
    L7:
        throw new IllegalStateException(l.k(Integer.valueOf(r02), "state: ").toString());
    }

    public final void j(Response r52) {
        long r02 = Util.k(r52);
        if (r02 != (-1)) goto L5;
        return;
    L5:
        z r53 = i(r02);
        Util.u(r53, com.google.android.gms.common.api.f.API_PRIORITY_OTHER, TimeUnit.MILLISECONDS);
        ((FixedLengthSource) r53).close();
    }

    public final void k(Headers r6, String r7) {
        l.g(r7, "requestLine");
        int r02 = this.f14535e;
        if (r02 != 0) goto L10;
        s r03 = this.f14534d;
        r03.l(r7);
        r03.l("\r\n");
        int r12 = r6.size();
        int r22 = 0;
    L5:
        if (r22 >= r12) goto L7;
        int r32 = r22 + 1;
        r03.l(r6.e(r22));
        r03.l(": ");
        r03.l(r6.l(r22));
        r03.l("\r\n");
        r22 = r32;
        goto L5
    L7:
        r03.l("\r\n");
        this.f14535e = 1;
        return;
    L10:
        throw new IllegalStateException(l.k(Integer.valueOf(r02), "state: ").toString());
    }
}
