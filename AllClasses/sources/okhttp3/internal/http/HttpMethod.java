package okhttp3.internal.http;

import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class HttpMethod {

    /* renamed from: a, reason: collision with root package name */
    public static final HttpMethod f14511a = null;

    static {
        f14511a = new HttpMethod();
    }

    private HttpMethod() {
    }

    public static final boolean a(String r12) {
        l.g(r12, "method");
        if (r12.equals("GET") == false) goto L5;
    L7:
        return false;
    L5:
        if (r12.equals("HEAD") == true) goto L7;
        return true;
    }
}
