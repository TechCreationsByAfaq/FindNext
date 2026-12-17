package okhttp3.internal.platform.android;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import okhttp3.OkHttpClient;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.http2.Http2;
import p5.AbstractC1557w;
import p5.C1554t;

/* loaded from: classes.dex */
public final class AndroidLog {

    /* renamed from: a, reason: collision with root package name */
    public static final AndroidLog f14748a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final CopyOnWriteArraySet f14749b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final Map f14750c = null;

    static {
        f14748a = new AndroidLog();
        f14749b = new CopyOnWriteArraySet();
        LinkedHashMap r02 = new LinkedHashMap();
        Package r22 = OkHttpClient.class.getPackage();
        if (r22 != null) goto L5;
        String r23 = null;
    L6:
        if (r23 == null) goto L8;
        r02.put(r23, "OkHttp");
    L8:
        r02.put(OkHttpClient.class.getName(), "okhttp.OkHttpClient");
        r02.put(Http2.class.getName(), "okhttp.Http2");
        r02.put(TaskRunner.class.getName(), "okhttp.TaskRunner");
        r02.put("okhttp3.mockwebserver.MockWebServer", "okhttp.MockWebServer");
        int r12 = r02.size();
        if (r12 != 0) goto L11;
        Map r03 = C1554t.f14915a;
    L15:
        f14750c = r03;
        return;
    L11:
        if (r12 == 1) goto L13;
        r03 = AbstractC1557w.d0(r02);
        goto L15
    L13:
        r03 = AbstractC1557w.e0(r02);
        goto L15
    L5:
        r23 = r22.getName();
        goto L6
    }

    private AndroidLog() {
    }
}
