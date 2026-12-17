package okhttp3.internal.proxy;

import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.util.List;
import v0.c;

/* loaded from: classes.dex */
public final class NullProxySelector extends ProxySelector {

    /* renamed from: a, reason: collision with root package name */
    public static final NullProxySelector f14769a = null;

    static {
        f14769a = new NullProxySelector();
    }

    private NullProxySelector() {
    }

    @Override // java.net.ProxySelector
    public final void connectFailed(URI r12, SocketAddress r22, IOException r32) {
    }

    @Override // java.net.ProxySelector
    public final List select(URI r22) {
        if (r22 == null) goto L6;
        return c.W(Proxy.NO_PROXY);
    L6:
        throw new IllegalArgumentException("uri must not be null");
    }
}
