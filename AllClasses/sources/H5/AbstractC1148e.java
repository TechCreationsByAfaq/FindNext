package h5;

import com.mapbox.common.HttpHeaders;
import java.io.IOException;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: h5.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1148e {

    /* renamed from: a, reason: collision with root package name */
    public static final Y5.j f12274a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final C1145b[] f12275b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final Map f12276c = null;

    static {
        Y5.j r32 = Y5.j.f7556d;
        f12274a = W3.a.g(":");
        C1145b r33 = new C1145b(C1145b.f12258h, "");
        Y5.j r6 = C1145b.f12256e;
        C1145b r42 = new C1145b(r6, "GET");
        C1145b r7 = new C1145b(r6, "POST");
        Y5.j r8 = C1145b.f12257f;
        C1145b r62 = new C1145b(r8, "/");
        C1145b r9 = new C1145b(r8, "/index.html");
        Y5.j r10 = C1145b.g;
        C1145b r82 = new C1145b(r10, "http");
        C1145b r11 = new C1145b(r10, "https");
        Y5.j r12 = C1145b.f12255d;
        int r22 = 0;
        C1145b[] r52 = {r33, r42, r7, r62, r9, r82, r11, new C1145b(r12, "200"), new C1145b(r12, "204"), new C1145b(r12, "206"), new C1145b(r12, "304"), new C1145b(r12, "400"), new C1145b(r12, "404"), new C1145b(r12, "500"), new C1145b("accept-charset", ""), new C1145b("accept-encoding", "gzip, deflate"), new C1145b("accept-language", ""), new C1145b("accept-ranges", ""), new C1145b(HttpHeaders.ACCEPT, ""), new C1145b("access-control-allow-origin", ""), new C1145b(HttpHeaders.AGE, ""), new C1145b("allow", ""), new C1145b("authorization", ""), new C1145b(HttpHeaders.CACHE_CONTROL, ""), new C1145b("content-disposition", ""), new C1145b(HttpHeaders.CONTENT_ENCODING, ""), new C1145b("content-language", ""), new C1145b(HttpHeaders.CONTENT_LENGTH, ""), new C1145b("content-location", ""), new C1145b("content-range", ""), new C1145b(HttpHeaders.CONTENT_TYPE, ""), new C1145b("cookie", ""), new C1145b(HttpHeaders.DATE, ""), new C1145b(HttpHeaders.ETAG, ""), new C1145b("expect", ""), new C1145b("expires", ""), new C1145b("from", ""), new C1145b("host", ""), new C1145b("if-match", ""), new C1145b("if-modified-since", ""), new C1145b(HttpHeaders.IF_NONE_MATCH, ""), new C1145b("if-range", ""), new C1145b("if-unmodified-since", ""), new C1145b(HttpHeaders.LAST_MODIFIED, ""), new C1145b("link", ""), new C1145b("location", ""), new C1145b("max-forwards", ""), new C1145b("proxy-authenticate", ""), new C1145b("proxy-authorization", ""), new C1145b("range", ""), new C1145b("referer", ""), new C1145b("refresh", ""), new C1145b(HttpHeaders.RETRY_AFTER, ""), new C1145b("server", ""), new C1145b("set-cookie", ""), new C1145b("strict-transport-security", ""), new C1145b("transfer-encoding", ""), new C1145b(HttpHeaders.USER_AGENT, ""), new C1145b("vary", ""), new C1145b("via", ""), new C1145b("www-authenticate", "")};
        f12275b = r52;
        LinkedHashMap r02 = new LinkedHashMap(61);
    L3:
        if (r22 >= 61) goto L8;
        if (r02.containsKey(r52[r22].f12259a) == true) goto L7;
        r02.put(r52[r22].f12259a, Integer.valueOf(r22));
    L7:
        r22 = r22 + 1;
        goto L3
    L8:
        f12276c = Collections.unmodifiableMap(r02);
    }

    public static void a(Y5.j r42) {
        int r02 = r42.c();
        int r12 = 0;
    L3:
        if (r12 >= r02) goto L12;
        byte r22 = r42.f(r12);
        if (r22 < 65) goto L11;
        if (r22 > 90) goto L11;
        throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: ".concat(r42.l()));
    L11:
        r12 = r12 + 1;
        goto L3
    }
}
