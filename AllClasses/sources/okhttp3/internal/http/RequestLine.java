package okhttp3.internal.http;

import kotlin.jvm.internal.l;
import okhttp3.HttpUrl;

/* loaded from: classes.dex */
public final class RequestLine {

    /* renamed from: a, reason: collision with root package name */
    public static final RequestLine f14522a = null;

    static {
        f14522a = new RequestLine();
    }

    private RequestLine() {
    }

    public static String a(HttpUrl r22) {
        l.g(r22, "url");
        String r02 = r22.b();
        String r23 = r22.d();
        if (r23 != null) goto L5;
        return r02;
    L5:
        return r02 + '?' + r23;
    }
}
