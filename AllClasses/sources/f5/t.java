package f5;

import java.io.IOException;
import java.net.Socket;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* loaded from: classes.dex */
public abstract class t {

    /* renamed from: a, reason: collision with root package name */
    public static final List f12100a = null;

    static {
        f12100a = Collections.unmodifiableList(Arrays.asList(new g5.l[]{g5.l.f12192e}));
    }

    /* JADX WARN: Type inference failed for: r7v8, types: [java.io.Serializable, java.lang.String[]] */
    public static SSLSocket a(SSLSocketFactory r42, Socket r52, String r6, int r7, g5.c r8) {
        v0.c.t(r42, "sslSocketFactory");
        v0.c.t(r52, "socket");
        v0.c.t(r8, "spec");
        SSLSocket r43 = (SSLSocket) r42.createSocket(r52, r6, r7, true);
        List r53 = null;
        String[] r72 = r8.f12160b;
        if (r72 == null) goto L5;
        String[] r73 = (String[]) g5.n.a(r72, r43.getEnabledCipherSuites());
    L6:
        String[] r12 = (String[]) g5.n.a(r8.f12161c, r43.getEnabledProtocols());
        g5.b r22 = new g5.b(r8);
        if (r22.f12154a == false) goto L50;
        if (r73 != null) goto L10;
        r22.f12156c = null;
    L12:
        if (r22.f12154a == false) goto L48;
        if (r12 != null) goto L15;
        r22.f12157d = null;
    L16:
        g5.c r74 = new g5.c(r22);
        r43.setEnabledProtocols(r74.f12161c);
        String[] r75 = r74.f12160b;
        if (r75 == null) goto L19;
        r43.setEnabledCipherSuites(r75);
    L19:
        q r76 = q.f12097c;
        boolean r82 = r8.f12162d;
        List r13 = f12100a;
        if (r82 == false) goto L22;
        r53 = r13;
    L22:
        String r54 = r76.d(r43, r6, r53);
        if (r54.equals("http/1.0") == false) goto L26;
        g5.l r77 = g5.l.f12189b;
    L34:
        v0.c.y(r54, "Only " + r13 + " are supported, but negotiated protocol is %s", r13.contains(r77));
        g5.e r55 = g5.e.f12169a;
        if (r6.startsWith("[") == true) goto L37;
    L39:
        String r78 = r6;
    L41:
        if (r55.verify(r78, r43.getSession()) == false) goto L44;
        return r43;
    L44:
        throw new SSLPeerUnverifiedException("Cannot verify hostname: ".concat(r6));
    L37:
        if (r6.endsWith("]") == false) goto L39;
        r78 = r6.substring(1, r6.length() - 1);
        goto L41
    L26:
        if (r54.equals("http/1.1") == false) goto L29;
        r77 = g5.l.f12190c;
        goto L34
    L29:
        if (r54.equals("h2") == false) goto L32;
        r77 = g5.l.f12192e;
        goto L34
    L32:
        if (r54.equals("spdy/3.1") == false) goto L46;
        r77 = g5.l.f12191d;
        goto L34
    L46:
        throw new IOException("Unexpected protocol: ".concat(r54));
    L15:
        r22.f12157d = (String[]) r12.clone();
        goto L16
    L48:
        throw new IllegalStateException("no TLS versions for cleartext connections");
    L10:
        r22.f12156c = (String[]) r73.clone();
        goto L12
    L50:
        throw new IllegalStateException("no cipher suites for cleartext connections");
    L5:
        r73 = null;
        goto L6
    }
}
