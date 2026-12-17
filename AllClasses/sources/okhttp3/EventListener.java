package okhttp3;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;
import kotlin.jvm.internal.l;
import okhttp3.internal.connection.RealCall;

/* loaded from: classes.dex */
public abstract class EventListener {
    public static final Companion Companion = null;
    public static final EventListener NONE = null;

    public static final class Companion {
        public /* synthetic */ Companion(int r12) {
            this();
        }

        private Companion() {
        }
    }

    public interface Factory {
        EventListener b(RealCall r12);
    }

    static {
        Companion = new Companion(0);
        NONE = new EventListener$Companion$NONE$1();
    }

    public EventListener() {
    }

    public void cacheConditionalHit(Call r22, Response r32) {
        l.g(r22, "call");
        l.g(r32, "cachedResponse");
    }

    public void cacheHit(Call r22, Response r32) {
        l.g(r22, "call");
        l.g(r32, "response");
    }

    public void cacheMiss(Call r22) {
        l.g(r22, "call");
    }

    public void callEnd(Call r22) {
        l.g(r22, "call");
    }

    public void callFailed(Call r22, IOException r32) {
        l.g(r22, "call");
        l.g(r32, "ioe");
    }

    public void callStart(Call r22) {
        l.g(r22, "call");
    }

    public void canceled(Call r22) {
        l.g(r22, "call");
    }

    public void connectEnd(Call r12, InetSocketAddress r22, Proxy r32, Protocol r42) {
        l.g(r12, "call");
        l.g(r22, "inetSocketAddress");
        l.g(r32, "proxy");
    }

    public void connectFailed(Call r12, InetSocketAddress r22, Proxy r32, Protocol r42, IOException r52) {
        l.g(r12, "call");
        l.g(r22, "inetSocketAddress");
        l.g(r32, "proxy");
        l.g(r52, "ioe");
    }

    public void connectStart(Call r22, InetSocketAddress r32, Proxy r42) {
        l.g(r22, "call");
        l.g(r32, "inetSocketAddress");
        l.g(r42, "proxy");
    }

    public void connectionAcquired(Call r22, Connection r32) {
        l.g(r22, "call");
        l.g(r32, "connection");
    }

    public void connectionReleased(Call r22, Connection r32) {
        l.g(r22, "call");
        l.g(r32, "connection");
    }

    public void dnsEnd(Call r22, String r32, List<InetAddress> r42) {
        l.g(r22, "call");
        l.g(r32, "domainName");
        l.g(r42, "inetAddressList");
    }

    public void dnsStart(Call r22, String r32) {
        l.g(r22, "call");
        l.g(r32, "domainName");
    }

    public void proxySelectEnd(Call r22, HttpUrl r32, List<Proxy> r42) {
        l.g(r22, "call");
        l.g(r32, "url");
        l.g(r42, "proxies");
    }

    public void proxySelectStart(Call r22, HttpUrl r32) {
        l.g(r22, "call");
        l.g(r32, "url");
    }

    public void requestBodyEnd(Call r12, long r22) {
        l.g(r12, "call");
    }

    public void requestBodyStart(Call r22) {
        l.g(r22, "call");
    }

    public void requestFailed(Call r22, IOException r32) {
        l.g(r22, "call");
        l.g(r32, "ioe");
    }

    public void requestHeadersEnd(Call r22, Request r32) {
        l.g(r22, "call");
        l.g(r32, "request");
    }

    public void requestHeadersStart(Call r22) {
        l.g(r22, "call");
    }

    public void responseBodyEnd(Call r12, long r22) {
        l.g(r12, "call");
    }

    public void responseBodyStart(Call r22) {
        l.g(r22, "call");
    }

    public void responseFailed(Call r22, IOException r32) {
        l.g(r22, "call");
        l.g(r32, "ioe");
    }

    public void responseHeadersEnd(Call r22, Response r32) {
        l.g(r22, "call");
        l.g(r32, "response");
    }

    public void responseHeadersStart(Call r22) {
        l.g(r22, "call");
    }

    public void satisfactionFailure(Call r22, Response r32) {
        l.g(r22, "call");
        l.g(r32, "response");
    }

    public void secureConnectEnd(Call r12, Handshake r22) {
        l.g(r12, "call");
    }

    public void secureConnectStart(Call r22) {
        l.g(r22, "call");
    }
}
