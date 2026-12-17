package okhttp3.internal.http2;

import Y5.j;
import Y5.x;
import Y5.z;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.l;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.Util;
import okhttp3.internal.connection.RealConnection;
import okhttp3.internal.http.ExchangeCodec;
import okhttp3.internal.http.HttpHeaders;
import okhttp3.internal.http.RealInterceptorChain;
import okhttp3.internal.http.RequestLine;
import okhttp3.internal.http.StatusLine;
import okhttp3.internal.http2.Http2Stream;

/* loaded from: classes.dex */
public final class Http2ExchangeCodec implements ExchangeCodec {
    public static final Companion g = null;

    /* renamed from: h, reason: collision with root package name */
    public static final List f14653h = null;

    /* renamed from: i, reason: collision with root package name */
    public static final List f14654i = null;

    /* renamed from: a, reason: collision with root package name */
    public final RealConnection f14655a;

    /* renamed from: b, reason: collision with root package name */
    public final RealInterceptorChain f14656b;

    /* renamed from: c, reason: collision with root package name */
    public final Http2Connection f14657c;

    /* renamed from: d, reason: collision with root package name */
    public volatile Http2Stream f14658d;

    /* renamed from: e, reason: collision with root package name */
    public final Protocol f14659e;

    /* renamed from: f, reason: collision with root package name */
    public volatile boolean f14660f;

    public static final class Companion {
        public /* synthetic */ Companion(int r12) {
            this();
        }

        private Companion() {
        }
    }

    static {
        g = new Companion(0);
        f14653h = Util.l(new String[]{"connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority"});
        f14654i = Util.l(new String[]{"connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade"});
    }

    public Http2ExchangeCodec(OkHttpClient r22, RealConnection r32, RealInterceptorChain r42, Http2Connection r52) {
        l.g(r32, "connection");
        l.g(r52, "http2Connection");
        this.f14655a = r32;
        this.f14656b = r42;
        this.f14657c = r52;
        Protocol r33 = Protocol.f14318l;
        if (r22.f14284w.contains(r33) == true) goto L6;
        r33 = Protocol.f14317f;
    L6:
        this.f14659e = r33;
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public final void a() {
        Http2Stream r02 = this.f14658d;
        l.d(r02);
        r02.g().close();
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public final void b(Request r18) {
        if (this.f14658d == null) goto L5;
        return;
    L5:
        boolean r32 = true;
        if (r18.f14325d == null) goto L8;
        boolean r22 = true;
    L9:
        g.getClass();
        Headers r6 = r18.f14324c;
        ArrayList r52 = new ArrayList(r6.size() + 4);
        r52.add(new Header(Header.f14564f, r18.f14323b));
        j r8 = Header.g;
        RequestLine r9 = RequestLine.f14522a;
        HttpUrl r10 = r18.f14322a;
        r9.getClass();
        r52.add(new Header(r8, RequestLine.a(r10)));
        String r02 = r18.f14324c.c("Host");
        if (r02 == null) goto L12;
        r52.add(new Header(Header.f14566i, r02));
    L12:
        r52.add(new Header(Header.f14565h, r10.f14236a));
        int r03 = r6.size();
        int r7 = 0;
    L13:
        if (r7 >= r03) goto L22;
        int r82 = r7 + 1;
        String r92 = r6.e(r7);
        Locale r102 = Locale.US;
        l.f(r102, "US");
        String r93 = r92.toLowerCase(r102);
        l.f(r93, "this as java.lang.String).toLowerCase(locale)");
        if (f14653h.contains(r93) == true) goto L17;
    L20:
        r52.add(new Header(r93, r6.l(r7)));
    L21:
        r7 = r82;
        goto L13
    L17:
        if (r93.equals("te") == false) goto L21;
        if (l.c(r6.l(r7), "trailers") == false) goto L21;
    L22:
        Http2Connection r62 = this.f14657c;
        r62.getClass();
        boolean r04 = !r22;
        Http2Writer r72 = r62.f14595C;
        monitor-enter(r72);
        monitor-enter(r62);     // Catch: Throwable -> L54
    L28:
        th = move-exception;
        throw th;     // Catch: Throwable -> L54
    L26:
        if (r62.f14602e <= 1073741823) goto L31;
        r62.h(ErrorCode.f14558l);     // Catch: Throwable -> L28
    L31:
        if (r62.f14603f == true) goto L57;
        int r83 = r62.f14602e;     // Catch: Throwable -> L28
        r62.f14602e = r83 + 2;     // Catch: Throwable -> L28
        Http2Stream r94 = new Http2Stream(r83, r62, r04, false, null);     // Catch: Throwable -> L28
        if (r22 == false) goto L41;
        if (r62.f14618z >= r62.f14593A) goto L41;
        if (r94.f14676e >= r94.f14677f) goto L41;
        r32 = false;
    L41:
        if (r94.i() == false) goto L43;
        r62.f14599b.put(Integer.valueOf(r83), r94);     // Catch: Throwable -> L28
    L43:
        monitor-exit(r62);     // Catch: Throwable -> L54
        r62.f14595C.f(r04, r83, r52);     // Catch: Throwable -> L54
        monitor-exit(r72);
        if (r32 == false) goto L48;
        r62.f14595C.flush();
    L48:
        this.f14658d = r94;
        if (this.f14660f == true) goto L52;
        Http2Stream r05 = this.f14658d;
        l.d(r05);
        Http2Stream.StreamTimeout r06 = r05.f14680k;
        long r23 = this.f14656b.g;
        TimeUnit r42 = TimeUnit.MILLISECONDS;
        r06.g(r23, r42);
        Http2Stream r07 = this.f14658d;
        l.d(r07);
        r07.f14681l.g(this.f14656b.f14518h, r42);
        return;
    L52:
        Http2Stream r08 = this.f14658d;
        l.d(r08);
        r08.e(ErrorCode.f14559m);
        throw new IOException("Canceled");
    L57:
        throw new ConnectionShutdownException();     // Catch: Throwable -> L28
    L54:
        th = move-exception;
        throw th;
    L8:
        r22 = false;
        goto L9
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public final void c() {
        this.f14657c.flush();
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public final void cancel() {
        this.f14660f = true;
        Http2Stream r02 = this.f14658d;
        if (r02 == null) goto L7;
        r02.e(ErrorCode.f14559m);
        return;
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public final long d(Response r32) {
        if (HttpHeaders.a(r32) == true) goto L6;
        return 0;
    L6:
        return Util.k(r32);
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public final z e(Response r12) {
        Http2Stream r13 = this.f14658d;
        l.d(r13);
        return r13.f14679i;
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public final x f(Request r12, long r22) {
        Http2Stream r13 = this.f14658d;
        l.d(r13);
        return r13.g();
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public final Response.Builder g(boolean r11) {
        Http2Stream r02 = this.f14658d;
        l.d(r02);
        monitor-enter(r02);
        r02.f14680k.i();     // Catch: Throwable -> L36
    L47:
        if (r02.g.isEmpty() == false) goto L13;
        if (r02.f14682m != null) goto L13;
        r02.l();     // Catch: Throwable -> L11
    L13:
        r02.f14680k.l();     // Catch: Throwable -> L36
        if (r02.g.isEmpty() == true) goto L38;
        Object r12 = r02.g.removeFirst();     // Catch: Throwable -> L36
        l.f(r12, "headersQueue.removeFirst()");     // Catch: Throwable -> L36
        Headers r13 = (Headers) r12;     // Catch: Throwable -> L36
        monitor-exit(r02);
        Companion r03 = g;
        Protocol r22 = this.f14659e;
        r03.getClass();
        l.g(r22, "protocol");
        Headers.Builder r04 = new Headers.Builder();
        int r32 = r13.size();
        int r52 = 0;
        StatusLine r6 = null;
    L18:
        if (r52 >= r32) goto L26;
        int r7 = r52 + 1;
        String r8 = r13.e(r52);
        String r53 = r13.l(r52);
        if (l.c(r8, ":status") == false) goto L24;
        StatusLine.Companion r62 = StatusLine.f14524d;
        String r54 = l.k(r53, "HTTP/1.1 ");
        r62.getClass();
        r6 = StatusLine.Companion.a(r54);
    L22:
        r52 = r7;
        goto L18
    L24:
        if (f14654i.contains(r8) == true) goto L22;
        r04.b(r8, r53);
        goto L22
    L26:
        if (r6 == null) goto L35;
        Response.Builder r14 = new Response.Builder();
        r14.f14355b = r22;
        r14.f14356c = r6.f14526b;
        String r23 = r6.f14527c;
        l.g(r23, "message");
        r14.f14357d = r23;
        r14.f14359f = r04.c().k();
        if (r11 == false) goto L33;
        if (r14.f14356c != 100) goto L33;
        return null;
    L33:
        return r14;
    L35:
        throw new ProtocolException("Expected ':status' header not present");
    L38:
        IOException r112 = r02.f14683n;     // Catch: Throwable -> L36
        if (r112 != null) goto L56;
        ErrorCode r15 = r02.f14682m;     // Catch: Throwable -> L36
        l.d(r15);     // Catch: Throwable -> L36
        throw new StreamResetException(r15);     // Catch: Throwable -> L36
    L56:
        throw r112;     // Catch: Throwable -> L36
    L11:
        th = move-exception;
        r02.f14680k.l();     // Catch: Throwable -> L36
        throw th;     // Catch: Throwable -> L36
    L36:
        th = move-exception;
        throw th;
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public final RealConnection h() {
        return this.f14655a;
    }
}
