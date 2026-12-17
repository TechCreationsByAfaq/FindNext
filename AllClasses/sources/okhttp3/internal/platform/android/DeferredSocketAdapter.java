package okhttp3.internal.platform.android;

import java.util.List;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class DeferredSocketAdapter implements SocketAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final Factory f14766a;

    /* renamed from: b, reason: collision with root package name */
    public SocketAdapter f14767b;

    public interface Factory {
        boolean a(SSLSocket r12);

        SocketAdapter b(SSLSocket r12);
    }

    public DeferredSocketAdapter(Factory r22) {
        l.g(r22, "socketAdapterFactory");
        this.f14766a = r22;
    }

    @Override // okhttp3.internal.platform.android.SocketAdapter
    public final boolean a(SSLSocket r22) {
        return this.f14766a.a(r22);
    }

    @Override // okhttp3.internal.platform.android.SocketAdapter
    public final String b(SSLSocket r22) {
        SocketAdapter r02 = e(r22);
        if (r02 != null) goto L6;
        return null;
    L6:
        return r02.b(r22);
    }

    @Override // okhttp3.internal.platform.android.SocketAdapter
    public final boolean c() {
        return true;
    }

    @Override // okhttp3.internal.platform.android.SocketAdapter
    public final void d(SSLSocket r22, String r32, List r42) {
        l.g(r42, "protocols");
        SocketAdapter r02 = e(r22);
        if (r02 == null) goto L7;
        r02.d(r22, r32, r42);
        return;
    }

    public final synchronized SocketAdapter e(SSLSocket r22) {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (this.f14767b == null) goto L6;
    L10:
        SocketAdapter r23 = this.f14767b;     // Catch: Throwable -> L8
        monitor-exit(this);
        return r23;
    L6:
        if (this.f14766a.a(r22) == false) goto L10;
        this.f14767b = this.f14766a.b(r22);     // Catch: Throwable -> L8
        goto L10
    }
}
