package okhttp3;

import java.io.Closeable;
import kotlin.jvm.internal.l;
import okhttp3.Headers;
import okhttp3.internal.connection.Exchange;

/* loaded from: classes.dex */
public final class Response implements Closeable {

    /* renamed from: a, reason: collision with root package name */
    public final Request f14341a;

    /* renamed from: b, reason: collision with root package name */
    public final Protocol f14342b;

    /* renamed from: c, reason: collision with root package name */
    public final String f14343c;

    /* renamed from: d, reason: collision with root package name */
    public final int f14344d;

    /* renamed from: e, reason: collision with root package name */
    public final Handshake f14345e;

    /* renamed from: f, reason: collision with root package name */
    public final Headers f14346f;

    /* renamed from: l, reason: collision with root package name */
    public final ResponseBody f14347l;

    /* renamed from: m, reason: collision with root package name */
    public final Response f14348m;

    /* renamed from: n, reason: collision with root package name */
    public final Response f14349n;

    /* renamed from: o, reason: collision with root package name */
    public final Response f14350o;

    /* renamed from: p, reason: collision with root package name */
    public final long f14351p;

    /* renamed from: q, reason: collision with root package name */
    public final long f14352q;

    /* renamed from: r, reason: collision with root package name */
    public final Exchange f14353r;

    public static class Builder {

        /* renamed from: a, reason: collision with root package name */
        public Request f14354a;

        /* renamed from: b, reason: collision with root package name */
        public Protocol f14355b;

        /* renamed from: c, reason: collision with root package name */
        public int f14356c;

        /* renamed from: d, reason: collision with root package name */
        public String f14357d;

        /* renamed from: e, reason: collision with root package name */
        public Handshake f14358e;

        /* renamed from: f, reason: collision with root package name */
        public Headers.Builder f14359f;
        public ResponseBody g;

        /* renamed from: h, reason: collision with root package name */
        public Response f14360h;

        /* renamed from: i, reason: collision with root package name */
        public Response f14361i;
        public Response j;

        /* renamed from: k, reason: collision with root package name */
        public long f14362k;

        /* renamed from: l, reason: collision with root package name */
        public long f14363l;

        /* renamed from: m, reason: collision with root package name */
        public Exchange f14364m;

        public Builder() {
            this.f14356c = -1;
            this.f14359f = new Headers.Builder();
        }

        public static void b(String r12, Response r22) {
            if (r22 != null) goto L5;
            return;
        L5:
            if (r22.f14347l != null) goto L20;
            if (r22.f14348m != null) goto L18;
            if (r22.f14349n != null) goto L16;
            if (r22.f14350o != null) goto L14;
            return;
        L14:
            throw new IllegalArgumentException(l.k(".priorResponse != null", r12).toString());
        L16:
            throw new IllegalArgumentException(l.k(".cacheResponse != null", r12).toString());
        L18:
            throw new IllegalArgumentException(l.k(".networkResponse != null", r12).toString());
        L20:
            throw new IllegalArgumentException(l.k(".body != null", r12).toString());
        }

        public final Response a() {
            int r52 = this.f14356c;
            if (r52 < 0) goto L19;
            Request r22 = this.f14354a;
            if (r22 == null) goto L17;
            Protocol r32 = this.f14355b;
            if (r32 == null) goto L15;
            String r42 = this.f14357d;
            if (r42 == null) goto L13;
            return new Response(r22, r32, r42, r52, this.f14358e, this.f14359f.c(), this.g, this.f14360h, this.f14361i, this.j, this.f14362k, this.f14363l, this.f14364m);
        L13:
            throw new IllegalStateException("message == null");
        L15:
            throw new IllegalStateException("protocol == null");
        L17:
            throw new IllegalStateException("request == null");
        L19:
            throw new IllegalStateException(l.k(Integer.valueOf(r52), "code < 0: ").toString());
        }
    }

    public Response(Request r6, Protocol r7, String r8, int r9, Handshake r10, Headers r11, ResponseBody r12, Response r13, Response r14, Response r15, long r16, long r18, Exchange r20) {
        l.g(r6, "request");
        l.g(r7, "protocol");
        l.g(r8, "message");
        this.f14341a = r6;
        this.f14342b = r7;
        this.f14343c = r8;
        this.f14344d = r9;
        this.f14345e = r10;
        this.f14346f = r11;
        this.f14347l = r12;
        this.f14348m = r13;
        this.f14349n = r14;
        this.f14350o = r15;
        this.f14351p = r16;
        this.f14352q = r18;
        this.f14353r = r20;
    }

    public static String b(String r02, Response r12) {
        r12.getClass();
        String r03 = r12.f14346f.c(r02);
        if (r03 != null) goto L6;
        return null;
    L6:
        return r03;
    }

    public final Builder c() {
        Builder r02 = new Builder();
        r02.f14354a = this.f14341a;
        r02.f14355b = this.f14342b;
        r02.f14356c = this.f14344d;
        r02.f14357d = this.f14343c;
        r02.f14358e = this.f14345e;
        r02.f14359f = this.f14346f.k();
        r02.g = this.f14347l;
        r02.f14360h = this.f14348m;
        r02.f14361i = this.f14349n;
        r02.j = this.f14350o;
        r02.f14362k = this.f14351p;
        r02.f14363l = this.f14352q;
        r02.f14364m = this.f14353r;
        return r02;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ResponseBody r02 = this.f14347l;
        if (r02 == null) goto L7;
        r02.close();
        return;
    L7:
        throw new IllegalStateException("response is not eligible for a body and must not be closed");
    }

    public final String toString() {
        return "Response{protocol=" + this.f14342b + ", code=" + this.f14344d + ", message=" + this.f14343c + ", url=" + this.f14341a.f14322a + '}';
    }
}
