package okhttp3;

import K5.m;
import f5.f;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.l;
import o5.C1507g;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.internal.Util;
import okhttp3.internal.http.HttpMethod;
import p5.AbstractC1546l;
import p5.AbstractC1557w;
import p5.C1554t;

/* loaded from: classes.dex */
public final class Request {

    /* renamed from: a, reason: collision with root package name */
    public final HttpUrl f14322a;

    /* renamed from: b, reason: collision with root package name */
    public final String f14323b;

    /* renamed from: c, reason: collision with root package name */
    public final Headers f14324c;

    /* renamed from: d, reason: collision with root package name */
    public final RequestBody f14325d;

    /* renamed from: e, reason: collision with root package name */
    public final Map f14326e;

    /* renamed from: f, reason: collision with root package name */
    public CacheControl f14327f;

    public static class Builder {

        /* renamed from: a, reason: collision with root package name */
        public HttpUrl f14328a;

        /* renamed from: b, reason: collision with root package name */
        public String f14329b;

        /* renamed from: c, reason: collision with root package name */
        public Headers.Builder f14330c;

        /* renamed from: d, reason: collision with root package name */
        public RequestBody f14331d;

        /* renamed from: e, reason: collision with root package name */
        public LinkedHashMap f14332e;

        public Builder() {
            this.f14332e = new LinkedHashMap();
            this.f14329b = "GET";
            this.f14330c = new Headers.Builder();
        }

        public final Request a() {
            HttpUrl r12 = this.f14328a;
            if (r12 == null) goto L12;
            String r22 = this.f14329b;
            Headers r32 = this.f14330c.c();
            RequestBody r42 = this.f14331d;
            LinkedHashMap r02 = this.f14332e;
            byte[] r52 = Util.f14379a;
            l.g(r02, "<this>");
            if (r02.isEmpty() == false) goto L8;
            Map r03 = C1554t.f14915a;
        L10:
            return new Request(r12, r22, r32, r42, r03);
        L8:
            r03 = Collections.unmodifiableMap(new LinkedHashMap(r02));
            l.f(r03, "{\n    Collections.unmodi…(LinkedHashMap(this))\n  }");
            goto L10
        L12:
            throw new IllegalStateException("url == null");
        }

        public final void b(String r32, String r42) {
            l.g(r42, "value");
            Headers.Builder r02 = this.f14330c;
            r02.getClass();
            Headers.f14232b.getClass();
            Headers.Companion.a(r32);
            Headers.Companion.b(r42, r32);
            r02.d(r32);
            r02.b(r32, r42);
        }

        public final void c(String r32, RequestBody r42) {
            l.g(r32, "method");
            if (r32.length() <= 0) goto L26;
            if (r42 != null) goto L20;
            HttpMethod r12 = HttpMethod.f14511a;
            if (r32.equals("POST") == true) goto L18;
            if (r32.equals("PUT") == true) goto L18;
            if (r32.equals("PATCH") == true) goto L18;
            if (r32.equals("PROPPATCH") == true) goto L18;
            if (r32.equals("REPORT") == true) goto L18;
        L21:
            this.f14329b = r32;
            this.f14331d = r42;
            return;
        L18:
            throw new IllegalArgumentException(f.s("method ", r32, " must have a request body.").toString());
        L20:
            if (HttpMethod.a(r32) == true) goto L21;
            throw new IllegalArgumentException(f.s("method ", r32, " must not have a request body.").toString());
        L26:
            throw new IllegalArgumentException("method.isEmpty() == true");
        }

        public final void d(String r42) {
            if (m.i0(r42, "ws:", true) == false) goto L6;
            String r43 = r42.substring(3);
            l.f(r43, "this as java.lang.String).substring(startIndex)");
            r42 = l.k(r43, "http:");
        L8:
            HttpUrl.j.getClass();
            l.g(r42, "<this>");
            HttpUrl.Builder r02 = new HttpUrl.Builder();
            r02.b(null, r42);
            this.f14328a = r02.a();
            return;
        L6:
            if (m.i0(r42, "wss:", true) == false) goto L8;
            String r44 = r42.substring(4);
            l.f(r44, "this as java.lang.String).substring(startIndex)");
            r42 = l.k(r44, "https:");
            goto L8
        }
    }

    public Request(HttpUrl r22, String r32, Headers r42, RequestBody r52, Map r6) {
        l.g(r22, "url");
        l.g(r32, "method");
        this.f14322a = r22;
        this.f14323b = r32;
        this.f14324c = r42;
        this.f14325d = r52;
        this.f14326e = r6;
    }

    public final Builder a() {
        Builder r02 = new Builder();
        r02.f14332e = new LinkedHashMap();
        r02.f14328a = this.f14322a;
        r02.f14329b = this.f14323b;
        r02.f14331d = this.f14325d;
        Map r12 = this.f14326e;
        if (r12.isEmpty() == false) goto L5;
        LinkedHashMap r13 = new LinkedHashMap();
    L6:
        r02.f14332e = r13;
        r02.f14330c = this.f14324c.k();
        return r02;
    L5:
        r13 = AbstractC1557w.d0(r12);
        goto L6
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("Request{method=");
        r02.append(this.f14323b);
        r02.append(", url=");
        r02.append(this.f14322a);
        Headers r12 = this.f14324c;
        if (r12.size() == 0) goto L16;
        r02.append(", headers=[");
        Iterator<C1507g> r13 = r12.iterator();
        int r22 = 0;
    L6:
        if (r13.hasNext() == false) goto L15;
        C1507g r32 = r13.next();
        int r42 = r22 + 1;
        if (r22 < 0) goto L13;
        C1507g r33 = r32;
        String r52 = (String) r33.f14126a;
        String r34 = (String) r33.f14127b;
        if (r22 <= 0) goto L12;
        r02.append(", ");
    L12:
        r02.append(r52);
        r02.append(':');
        r02.append(r34);
        r22 = r42;
        goto L6
    L13:
        AbstractC1546l.h0();
        throw null;
    L15:
        r02.append(']');
    L16:
        Map r14 = this.f14326e;
        if (r14.isEmpty() == true) goto L19;
        r02.append(", tags=");
        r02.append(r14);
    L19:
        r02.append('}');
        String r03 = r02.toString();
        l.f(r03, "StringBuilder().apply(builderAction).toString()");
        return r03;
    }
}
