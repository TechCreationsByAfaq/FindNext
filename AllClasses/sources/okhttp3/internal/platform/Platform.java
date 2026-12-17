package okhttp3.internal.platform;

import Y5.g;
import android.util.Log;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.GeneralSecurityException;
import java.security.Security;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.l;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.internal.platform.android.AndroidLog;
import okhttp3.internal.platform.android.AndroidLogHandler;
import okhttp3.internal.tls.BasicCertificateChainCleaner;
import okhttp3.internal.tls.BasicTrustRootIndex;
import okhttp3.internal.tls.CertificateChainCleaner;
import okhttp3.internal.tls.TrustRootIndex;
import p5.AbstractC1547m;

/* loaded from: classes.dex */
public class Platform {

    /* renamed from: a, reason: collision with root package name */
    public static final Companion f14741a = null;

    /* renamed from: b, reason: collision with root package name */
    public static volatile Platform f14742b;

    /* renamed from: c, reason: collision with root package name */
    public static final Logger f14743c = null;

    public static final class Companion {
        public /* synthetic */ Companion(int r12) {
            this();
        }

        public static ArrayList a(List r42) {
            l.g(r42, "protocols");
            ArrayList r02 = new ArrayList();
            Iterator r43 = r42.iterator();
        L4:
            if (r43.hasNext() == false) goto L8;
            Object r12 = r43.next();
            if (((Protocol) r12) == Protocol.f14314c) goto L4;
            r02.add(r12);
            goto L4
        L8:
            ArrayList r44 = new ArrayList(AbstractC1547m.i0(r02));
            Iterator r03 = r02.iterator();
        L10:
            if (r03.hasNext() == false) goto L12;
            r44.add(((Protocol) r03.next()).f14321a);
            goto L10
        L12:
            return r44;
        }

        public static byte[] b(List r32) {
            l.g(r32, "protocols");
            g r02 = new g();
            Iterator r33 = a(r32).iterator();
        L4:
            if (r33.hasNext() == false) goto L7;
            String r12 = (String) r33.next();
            r02.H(r12.length());
            r02.M(r12);
            goto L4
        L7:
            return r02.t(r02.f7555b);
        }

        private Companion() {
        }
    }

    static {
        f14741a = new Companion(0);
        Platform r42 = null;
        if ("Dalvik".equals(System.getProperty("java.vm.name")) == false) goto L28;
        AndroidLog.f14748a.getClass();
        Iterator r02 = AndroidLog.f14750c.entrySet().iterator();
    L6:
        if (r02.hasNext() == false) goto L17;
        Map.Entry r12 = (Map.Entry) r02.next();
        String r22 = (String) r12.getKey();
        String r13 = (String) r12.getValue();
        Logger r23 = Logger.getLogger(r22);
        if (AndroidLog.f14749b.add(r23) == false) goto L6;
        r23.setUseParentHandlers(false);
        if (Log.isLoggable(r13, 3) == false) goto L13;
        Level r14 = Level.FINE;
    L16:
        r23.setLevel(r14);
        r23.addHandler(AndroidLogHandler.f14751a);
        goto L6
    L13:
        if (Log.isLoggable(r13, 4) == false) goto L15;
        r14 = Level.INFO;
        goto L16
    L15:
        r14 = Level.WARNING;
        goto L16
    L17:
        Android10Platform.f14713e.getClass();
        if (Android10Platform.f14714f == false) goto L20;
        Platform r03 = new Android10Platform();
    L21:
        if (r03 != null) goto L67;
        AndroidPlatform.f14716f.getClass();
        if (AndroidPlatform.g == false) goto L25;
        r42 = new AndroidPlatform();
    L25:
        l.d(r42);
    L26:
        r03 = r42;
    L67:
        f14742b = r03;
        f14743c = Logger.getLogger(OkHttpClient.class.getName());
        return;
    L20:
        r03 = null;
        goto L21
    L28:
        if ("Conscrypt".equals(Security.getProviders()[0].getName()) == false) goto L36;
        ConscryptPlatform.f14724e.getClass();
        if (ConscryptPlatform.f14725f == false) goto L32;
        Platform r24 = new ConscryptPlatform(0);
    L33:
        if (r24 == null) goto L36;
    L34:
        r03 = r24;
        goto L67
    L32:
        r24 = null;
    L36:
        if ("BC".equals(Security.getProviders()[0].getName()) == false) goto L44;
        BouncyCastlePlatform.f14721e.getClass();
        if (BouncyCastlePlatform.f14722f == false) goto L40;
        r24 = new BouncyCastlePlatform(0);
    L41:
        if (r24 == null) goto L44;
    L40:
        r24 = null;
    L44:
        if ("OpenJSSE".equals(Security.getProviders()[0].getName()) == false) goto L51;
        OpenJSSEPlatform.f14738e.getClass();
        if (OpenJSSEPlatform.f14739f == false) goto L48;
        r24 = new OpenJSSEPlatform(0);
    L49:
        if (r24 == null) goto L51;
    L48:
        r24 = null;
    L51:
        Jdk9Platform.f14736d.getClass();
        if (Jdk9Platform.f14737e == false) goto L54;
        r24 = new Jdk9Platform();
    L55:
        if (r24 != null) goto L34;
        Jdk8WithJettyBootPlatform.f14728i.getClass();
        String r52 = System.getProperty("java.specification.version", "unknown");
        l.f(r52, "jvmVersion");     // Catch: NumberFormatException -> L70
        if (Integer.parseInt(r52) < 9) goto L73;
    L64:
        if (r42 != null) goto L26;
        r03 = new Platform();
    L73:
        Class<?> r53 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);     // Catch: Throwable -> L69
        Class<?> r6 = Class.forName(l.k("$Provider", "org.eclipse.jetty.alpn.ALPN"), true, null);     // Catch: Throwable -> L69
        Class<?> r122 = Class.forName(l.k("$ClientProvider", "org.eclipse.jetty.alpn.ALPN"), true, null);     // Catch: Throwable -> L69
        Class<?> r132 = Class.forName(l.k("$ServerProvider", "org.eclipse.jetty.alpn.ALPN"), true, null);     // Catch: Throwable -> L69
        Method r9 = r53.getMethod("put", new Class[]{SSLSocket.class, r6});     // Catch: Throwable -> L69
        Method r10 = r53.getMethod("get", new Class[]{SSLSocket.class});     // Catch: Throwable -> L69
        Method r11 = r53.getMethod("remove", new Class[]{SSLSocket.class});     // Catch: Throwable -> L69
        l.f(r9, "putMethod");     // Catch: Throwable -> L69
        l.f(r10, "getMethod");     // Catch: Throwable -> L69
        l.f(r11, "removeMethod");     // Catch: Throwable -> L69
        l.f(r122, "clientProviderClass");     // Catch: Throwable -> L69
        l.f(r132, "serverProviderClass");     // Catch: Throwable -> L69
        r42 = new Jdk8WithJettyBootPlatform(r9, r10, r11, r122, r132);     // Catch: Throwable -> L69
        goto L64
    L54:
        r24 = null;
        goto L55
    }

    public Platform() {
    }

    public static void i(String r12, int r22, Throwable r32) {
        l.g(r12, "message");
        if (r22 != 5) goto L5;
        Level r23 = Level.WARNING;
    L6:
        f14743c.log(r23, r12, r32);
        return;
    L5:
        r23 = Level.INFO;
        goto L6
    }

    public void a(SSLSocket r12) {
    }

    public CertificateChainCleaner b(X509TrustManager r22) {
        return new BasicCertificateChainCleaner(c(r22));
    }

    public TrustRootIndex c(X509TrustManager r32) {
        X509Certificate[] r33 = r32.getAcceptedIssuers();
        l.f(r33, "trustManager.acceptedIssuers");
        return new BasicTrustRootIndex((X509Certificate[]) Arrays.copyOf(r33, r33.length));
    }

    public void d(SSLSocket r12, String r22, List r32) {
        l.g(r32, "protocols");
    }

    public void e(Socket r22, InetSocketAddress r32, int r42) {
        l.g(r32, "address");
        r22.connect(r32, r42);
    }

    public String f(SSLSocket r12) {
        return null;
    }

    public Object g() {
        if (f14743c.isLoggable(Level.FINE) == true) goto L7;
        return null;
    L7:
        return new Throwable("response.body().close()");
    }

    public boolean h(String r22) {
        l.g(r22, "hostname");
        return true;
    }

    public void j(Object r22, String r32) {
        l.g(r32, "message");
        if (r22 != null) goto L5;
        r32 = l.k(" To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);", r32);
    L5:
        i(r32, 5, (Throwable) r22);
    }

    public SSLContext k() {
        SSLContext r02 = SSLContext.getInstance("TLS");
        l.f(r02, "getInstance(\"TLS\")");
        return r02;
    }

    public SSLSocketFactory l(X509TrustManager r42) {
        SSLContext r02 = k();     // Catch: GeneralSecurityException -> L4
        r02.init(null, new TrustManager[]{r42}, null);     // Catch: GeneralSecurityException -> L4
        SSLSocketFactory r43 = r02.getSocketFactory();     // Catch: GeneralSecurityException -> L4
        l.f(r43, "newSSLContext().apply {\n…ll)\n      }.socketFactory");     // Catch: GeneralSecurityException -> L4
        return r43;
    L4:
        e = move-exception;
        throw new AssertionError(l.k(e, "No System TLS: "), e);
    }

    public X509TrustManager m() {
        TrustManagerFactory r02 = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        r02.init(null);
        TrustManager[] r03 = r02.getTrustManagers();
        l.d(r03);
        if (r03.length != 1) goto L11;
        TrustManager r12 = r03[0];
        if ((r12 instanceof X509TrustManager) == false) goto L11;
        if (r12 == null) goto L10;
        return (X509TrustManager) r12;
    L10:
        throw new NullPointerException("null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
    L11:
        String r04 = Arrays.toString(r03);
        l.f(r04, "toString(this)");
        throw new IllegalStateException(l.k(r04, "Unexpected default trust managers: ").toString());
    }

    public final String toString() {
        return getClass().getSimpleName();
    }
}
