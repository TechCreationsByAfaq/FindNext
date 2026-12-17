package g5;

import B.O;
import java.lang.reflect.Method;
import java.net.Socket;
import java.security.AccessController;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import java.security.Security;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;

/* loaded from: classes.dex */
public class k {

    /* renamed from: b, reason: collision with root package name */
    public static final Logger f12185b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final String[] f12186c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final k f12187d = null;

    /* renamed from: a, reason: collision with root package name */
    public final Provider f12188a;

    static {
        f12185b = Logger.getLogger(k.class.getName());
        f12186c = new String[]{"com.google.android.gms.org.conscrypt.OpenSSLProvider", "org.conscrypt.OpenSSLProvider", "com.android.org.conscrypt.OpenSSLProvider", "org.apache.harmony.xnet.provider.jsse.OpenSSLProvider", "com.google.android.libraries.stitch.sslguard.SslGuardProvider"};
        Provider[] r8 = Security.getProviders();
        int r9 = r8.length;
        int r10 = 0;
    L3:
        Logger r11 = f12185b;
        if (r10 >= r9) goto L12;
        Provider r13 = r8[r10];
        String[] r14 = f12186c;
        int r15 = r14.length;
        int r12 = 0;
    L6:
        if (r12 >= r15) goto L11;
        String r22 = r14[r12];
        if (r22.equals(r13.getClass().getName()) == true) goto L9;
        r12 = r12 + 1;
        goto L6
    L9:
        r11.log(Level.FINE, "Found registered provider {0}", r22);
        Provider r222 = r13;
    L13:
        if (r222 == null) goto L44;
        Object r7 = null;
        int r82 = 24;
        O r16 = new O(r7, "setUseSessionTickets", new Class[]{Boolean.TYPE}, r82);
        O r23 = new O(r7, "setHostname", new Class[]{String.class}, r82);
        O r92 = new O(byte[].class, "getAlpnSelectedProtocol", new Class[0], r82);
        O r102 = new O(r7, "setAlpnProtocols", new Class[]{byte[].class}, r82);
        Class<?> r02 = Class.forName("android.net.TrafficStats");     // Catch: Throwable -> L43
        r02.getMethod("tagSocket", new Class[]{Socket.class});     // Catch: Throwable -> L43
        r02.getMethod("untagSocket", new Class[]{Socket.class});     // Catch: Throwable -> L43
    L17:
        if (r222.getName().equals("GmsCore_OpenSSL") == false) goto L19;
    L24:
        int r232 = 1;
    L31:
        k r03 = new g(r16, r23, r92, r102, r222, r232);
    L38:
        f12187d = r03;
        return;
    L19:
        if (r222.getName().equals("Conscrypt") == true) goto L24;
        if (r222.getName().equals("Ssl_Guard") == true) goto L24;
        k.class.getClassLoader().loadClass("android.net.Network");     // Catch: ClassNotFoundException -> L25
    L25:
        e = move-exception;
        r11.log(Level.FINE, "Can't find class", e);
        k.class.getClassLoader().loadClass("android.app.ActivityOptions");     // Catch: ClassNotFoundException -> L29
        r232 = 2;
    L29:
        e = move-exception;
        r11.log(Level.FINE, "Can't find class", e);
        r232 = 3;
        goto L31
    L44:
        Provider r17 = SSLContext.getDefault().getProvider();     // Catch: NoSuchAlgorithmException -> L40
        SSLContext r24 = SSLContext.getInstance("TLS", r17);     // Catch: Throwable -> L35
        r24.init(null, null, null);     // Catch: Throwable -> L35
        ((Method) AccessController.doPrivileged(new f(0))).invoke(r24.createSSLEngine(), new Object[0]);     // Catch: Throwable -> L35
        r03 = new h(r17, (Method) AccessController.doPrivileged(new f(1)), (Method) AccessController.doPrivileged(new f(2)));     // Catch: Throwable -> L35
    L35:
        Class<?> r25 = Class.forName("org.eclipse.jetty.alpn.ALPN");     // Catch: Throwable -> L37
        Class<?> r52 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider");     // Catch: Throwable -> L37
        r03 = new i(r25.getMethod("put", new Class[]{SSLSocket.class, r52}), r25.getMethod("get", new Class[]{SSLSocket.class}), r25.getMethod("remove", new Class[]{SSLSocket.class}), Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider"), Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider"), r17);     // Catch: Throwable -> L37
    L37:
        r03 = new k(r17);
    L40:
        e = move-exception;
        throw new RuntimeException(e);
    L11:
        r10 = r10 + 1;
        goto L3
    L12:
        r11.log(Level.WARNING, "Unable to find Conscrypt");
        r222 = null;
        goto L13
    }

    public k(Provider r12) {
        this.f12188a = r12;
    }

    public static byte[] b(List r52) {
        Y5.g r02 = new Y5.g();
        int r12 = r52.size();
        int r22 = 0;
    L3:
        if (r22 >= r12) goto L10;
        l r32 = (l) r52.get(r22);
        if (r32 == l.f12189b) goto L8;
        r02.H(r32.f12194a.length());
        r02.M(r32.f12194a);
    L8:
        r22 = r22 + 1;
        goto L3
    L10:
        return r02.t(r02.f7555b);
    }

    public String d(SSLSocket r12) {
        return null;
    }

    public int e() {
        return 3;
    }

    public void a(SSLSocket r12) {
    }

    public void c(SSLSocket r12, String r22, List r32) {
    }
}
