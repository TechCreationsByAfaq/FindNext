package okhttp3.internal.connection;

import java.io.IOException;
import kotlin.jvm.internal.l;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Response;
import okhttp3.internal.http.RealInterceptorChain;

/* loaded from: classes.dex */
public final class ConnectInterceptor implements Interceptor {

    /* renamed from: a, reason: collision with root package name */
    public static final ConnectInterceptor f14415a = null;

    static {
        f14415a = new ConnectInterceptor();
    }

    private ConnectInterceptor() {
    }

    @Override // okhttp3.Interceptor
    public final Response a(RealInterceptorChain r12) {
        RealCall r02 = r12.f14512a;
        r02.getClass();
        monitor-enter(r02);
    L36:
        th = move-exception;
        throw th;
    L5:
        if (r02.f14459t == false) goto L41;
        if (r02.f14458s == true) goto L39;
        if (r02.f14457r == true) goto L35;
        monitor-exit(r02);
        ExchangeFinder r13 = r02.f14453n;
        l.d(r13);
        OkHttpClient r9 = r02.f14445a;
        Exchange r32 = new Exchange(r02, r02.f14449e, r13, r13.a(r12.f14517f, r12.g, r12.f14518h, r9.f14264D, r9.f14272f, !l.c(r12.f14516e.f14323b, "GET")).k(r9, r12));
        r02.f14456q = r32;
        r02.f14461v = r32;
        monitor-enter(r02);
        r02.f14457r = true;     // Catch: Throwable -> L23
        r02.f14458s = true;     // Catch: Throwable -> L23
        monitor-exit(r02);
        if (r02.f14460u == true) goto L22;
        return RealInterceptorChain.a(r12, 0, r32, null, 61).b(r12.f14516e);
    L22:
        throw new IOException("Canceled");
    L23:
        th = move-exception;
        throw th;
    L26:
        e = move-exception;
        r13.c(e);
        throw new RouteException(e);
    L28:
        e = move-exception;
        r13.c(e.f14495b);
        throw e;
    L35:
        throw new IllegalStateException("Check failed.");     // Catch: Throwable -> L36
    L39:
        throw new IllegalStateException("Check failed.");     // Catch: Throwable -> L36
    L41:
        throw new IllegalStateException("released");     // Catch: Throwable -> L36
    }
}
