package f5;

import e5.AbstractC1033d0;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLSocket;

/* loaded from: classes.dex */
public class q {

    /* renamed from: b, reason: collision with root package name */
    public static final Logger f12096b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final q f12097c = null;

    /* renamed from: a, reason: collision with root package name */
    public final g5.k f12098a;

    static {
        f12096b = Logger.getLogger(q.class.getName());
        g5.k r12 = g5.k.f12187d;
        ClassLoader r02 = q.class.getClassLoader();
        r02.loadClass("com.android.org.conscrypt.OpenSSLSocketImpl");     // Catch: ClassNotFoundException -> L5
    L8:
        q r03 = new p(r12);
    L11:
        f12097c = r03;
        return;
    L5:
        e = move-exception;
        Level r32 = Level.FINE;
        Logger r42 = f12096b;
        r42.log(r32, "Unable to find Conscrypt. Skipping", e);
        r02.loadClass("org.apache.harmony.xnet.provider.jsse.OpenSSLSocketImpl");     // Catch: ClassNotFoundException -> L9
    L9:
        e = move-exception;
        r42.log(Level.FINE, "Unable to find any OpenSSLSocketImpl. Skipping", e);
        r03 = new q(r12);
        goto L11
    }

    public q(g5.k r22) {
        v0.c.t(r22, "platform");
        this.f12098a = r22;
    }

    public static boolean c(String r42) {
        if (r42.contains("_") == false) goto L12;
        return false;
    L12:
    L11:
        return false;
    L6:
        if (AbstractC1033d0.a(r42).getAuthority().indexOf(64) != (-1)) goto L8;
        boolean r02 = true;
    L9:
        v0.c.n(r42, "Userinfo must not be present on authority: '%s'", r02);     // Catch: IllegalArgumentException -> L11
        return true;
    L8:
        r02 = false;
        goto L9
    }

    public void a(SSLSocket r22, String r32, List r42) {
        this.f12098a.c(r22, r32, r42);
    }

    public String b(SSLSocket r22) {
        return this.f12098a.d(r22);
    }

    public String d(SSLSocket r42, String r52, List r6) {
        g5.k r02 = this.f12098a;
        if (r6 == null) goto L14;
        a(r42, r52, r6);
    L14:
        r42.startHandshake();     // Catch: Throwable -> L11
        String r53 = b(r42);     // Catch: Throwable -> L11
        if (r53 == null) goto L10;
        r02.a(r42);
        return r53;
    L10:
        throw new RuntimeException("TLS ALPN negotiation failed with protocols: " + r6);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        r02.a(r42);
        throw th;
    }
}
