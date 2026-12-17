package e5;

import c5.C0835x;
import java.net.Authenticator;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MalformedURLException;
import java.net.PasswordAuthentication;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: e5.r1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1075r1 {

    /* renamed from: d, reason: collision with root package name */
    public static final Logger f11767d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final e2 f11768e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final e2 f11769f = null;

    /* renamed from: a, reason: collision with root package name */
    public final e2 f11770a;

    /* renamed from: b, reason: collision with root package name */
    public final e2 f11771b;

    /* renamed from: c, reason: collision with root package name */
    public final InetSocketAddress f11772c;

    static {
        f11767d = Logger.getLogger(C1075r1.class.getName());
        f11768e = new e2(15);
        f11769f = new e2(16);
    }

    public C1075r1() {
        String r02 = System.getenv("GRPC_PROXY_EXP");
        e2 r12 = f11769f;
        r12.getClass();
        this.f11770a = r12;
        e2 r13 = f11768e;
        r13.getClass();
        this.f11771b = r13;
        if (r02 == null) goto L9;
        String[] r03 = r02.split(":", 2);
        if (r03.length <= 1) goto L7;
        int r14 = Integer.parseInt(r03[1]);
    L8:
        f11767d.warning("Detected GRPC_PROXY_EXP and will honor it, but this feature will be removed in a future release. Use the JVM flags \"-Dhttps.proxyHost=HOST -Dhttps.proxyPort=PORT\" to set the https proxy for this JVM.");
        this.f11772c = new InetSocketAddress(r03[0], r14);
        return;
    L7:
        r14 = 80;
        goto L8
    L9:
        this.f11772c = null;
    }

    public final C0835x a(InetSocketAddress r14) {
        String r32 = null;
        if ((r14 instanceof InetSocketAddress) == true) goto L5;
        return null;
    L5:
        InetSocketAddress r22 = this.f11772c;
        if (r22 == null) goto L9;
        int r02 = C0835x.f10052e;
        v0.c.t(r14, "targetAddress");
        return new C0835x(r22, r14, null, null);
    L9:
        Logger r23 = f11767d;
        URI r12 = new URI("https", null, AbstractC1033d0.d(r14), r14.getPort(), null, null, null);     // Catch: URISyntaxException -> L37
        this.f11770a.getClass();
        ProxySelector r42 = ProxySelector.getDefault();
        if (r42 != null) goto L15;
        r23.log(Level.FINE, "proxy selector is null, so continuing without proxy lookup");
        return null;
    L15:
        List<Proxy> r43 = r42.select(r12);
        if (r43.size() <= 1) goto L18;
        r23.warning("More than 1 proxy detected, gRPC will select the first one");
    L18:
        Proxy r44 = r43.get(0);
        if (r44.type() == Proxy.Type.DIRECT) goto L51;
        InetSocketAddress r45 = (InetSocketAddress) r44.address();
        String r52 = AbstractC1033d0.d(r45);
        InetAddress r6 = r45.getAddress();
        int r7 = r45.getPort();
        this.f11771b.getClass();
        URL r11 = new URL("https", r52, r7, "");     // Catch: MalformedURLException -> L24
    L25:
        PasswordAuthentication r03 = Authenticator.requestPasswordAuthentication(r52, r6, r7, "https", "", null, r11, Authenticator.RequestorType.PROXY);
        if (r45.isUnresolved() == false) goto L28;
        r45 = new InetSocketAddress(InetAddress.getByName(r45.getHostName()), r45.getPort());
    L28:
        int r13 = C0835x.f10052e;
        if (r03 != null) goto L32;
        C0835x r04 = new C0835x(r45, r14, null, null);
    L49:
        return r04;
    L32:
        String r15 = r03.getUserName();
        if (r03.getPassword() == null) goto L36;
        r32 = new String(r03.getPassword());
    L36:
        r04 = new C0835x(r45, r14, r15, r32);
    L24:
        r23.log(Level.WARNING, "failed to create URL for Authenticator: {0} {1}", new Object[]{"https", r52});
        r11 = null;
        goto L25
    L51:
        return null;
    L37:
        e = move-exception;
        r23.log(Level.WARNING, "Failed to construct URI for proxy lookup, proceeding without proxy", e);
        return null;
    L39:
        th = move-exception;
        r23.log(Level.WARNING, "Failed to get host for proxy lookup, proceeding without proxy", th);
        return null;
    }
}
