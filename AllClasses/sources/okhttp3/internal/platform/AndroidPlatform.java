package okhttp3.internal.platform;

import android.net.http.X509TrustManagerExtensions;
import android.os.Build;
import android.security.NetworkSecurityPolicy;
import i.AbstractC1162k;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.l;
import okhttp3.internal.platform.android.AndroidCertificateChainCleaner;
import okhttp3.internal.platform.android.AndroidSocketAdapter;
import okhttp3.internal.platform.android.BouncyCastleSocketAdapter;
import okhttp3.internal.platform.android.CloseGuard;
import okhttp3.internal.platform.android.ConscryptSocketAdapter;
import okhttp3.internal.platform.android.DeferredSocketAdapter;
import okhttp3.internal.platform.android.SocketAdapter;
import okhttp3.internal.platform.android.StandardAndroidSocketAdapter;
import okhttp3.internal.tls.BasicCertificateChainCleaner;
import okhttp3.internal.tls.CertificateChainCleaner;
import okhttp3.internal.tls.TrustRootIndex;
import p5.AbstractC1544j;

/* loaded from: classes.dex */
public final class AndroidPlatform extends Platform {

    /* renamed from: f, reason: collision with root package name */
    public static final Companion f14716f = null;
    public static final boolean g = false;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f14717d;

    /* renamed from: e, reason: collision with root package name */
    public final CloseGuard f14718e;

    public static final class Companion {
        public /* synthetic */ Companion(int r12) {
            this();
        }

        private Companion() {
        }
    }

    public static final class CustomTrustRootIndex implements TrustRootIndex {

        /* renamed from: a, reason: collision with root package name */
        public final X509TrustManager f14719a;

        /* renamed from: b, reason: collision with root package name */
        public final Method f14720b;

        public CustomTrustRootIndex(X509TrustManager r12, Method r22) {
            this.f14719a = r12;
            this.f14720b = r22;
        }

        @Override // okhttp3.internal.tls.TrustRootIndex
        public final X509Certificate a(X509Certificate r52) {
            l.g(r52, "cert");
            Object r53 = this.f14720b.invoke(this.f14719a, new Object[]{r52});     // Catch: IllegalAccessException -> L6 InvocationTargetException -> L10
            if (r53 == null) goto L9;
            return ((TrustAnchor) r53).getTrustedCert();
        L9:
            throw new NullPointerException("null cannot be cast to non-null type java.security.cert.TrustAnchor");     // Catch: IllegalAccessException -> L6 InvocationTargetException -> L10
        L6:
            e = move-exception;
            throw new AssertionError("unable to get issues and signature", e);
        L10:
            return null;
        }

        public final boolean equals(Object r52) {
            if (this != r52) goto L6;
            return true;
        L6:
            if ((r52 instanceof CustomTrustRootIndex) == true) goto L8;
            return false;
        L8:
            CustomTrustRootIndex r53 = (CustomTrustRootIndex) r52;
            X509TrustManager r12 = r53.f14719a;
            if (l.c(this.f14719a, r12) == true) goto L12;
            return false;
        L12:
            if (l.c(this.f14720b, r53.f14720b) == true) goto L14;
            return false;
        L14:
            return true;
        }

        public final int hashCode() {
            int r02 = this.f14719a.hashCode() * 31;
            return this.f14720b.hashCode() + r02;
        }

        public final String toString() {
            return "CustomTrustRootIndex(trustManager=" + this.f14719a + ", findByIssuerAndSignatureMethod=" + this.f14720b + ')';
        }
    }

    static {
        boolean r12 = false;
        r12 = false;
        f14716f = new Companion(r12 ? 1 : 0);
        Platform.f14741a.getClass();
        if ("Dalvik".equals(System.getProperty("java.vm.name")) == true) goto L6;
    L9:
        g = r12;
        return;
    L6:
        if (Build.VERSION.SDK_INT >= 30) goto L9;
        r12 = true;
        goto L9
    }

    public AndroidPlatform() {
        StandardAndroidSocketAdapter.f14768h.getClass();
        Method r22 = null;
        Class<?> r42 = Class.forName(l.k(".OpenSSLSocketImpl", "com.android.org.conscrypt"));     // Catch: Exception -> L5
        Class.forName(l.k(".OpenSSLSocketFactoryImpl", "com.android.org.conscrypt"));     // Catch: Exception -> L5
        Class.forName(l.k(".SSLParametersImpl", "com.android.org.conscrypt"));     // Catch: Exception -> L5
        StandardAndroidSocketAdapter r32 = new StandardAndroidSocketAdapter(r42);     // Catch: Exception -> L5
    L7:
        AndroidSocketAdapter.f14752f.getClass();
        DeferredSocketAdapter r43 = new DeferredSocketAdapter(AndroidSocketAdapter.g);
        ConscryptSocketAdapter.f14764a.getClass();
        DeferredSocketAdapter r52 = new DeferredSocketAdapter(ConscryptSocketAdapter.f14765b);
        BouncyCastleSocketAdapter.f14758a.getClass();
        ArrayList r33 = AbstractC1544j.f0(new SocketAdapter[]{r32, r43, r52, new DeferredSocketAdapter(BouncyCastleSocketAdapter.f14759b)});
        ArrayList r44 = new ArrayList();
        Iterator r34 = r33.iterator();
    L9:
        if (r34.hasNext() == false) goto L13;
        Object r53 = r34.next();
        if (((SocketAdapter) r53).c() == false) goto L9;
        r44.add(r53);
        goto L9
    L13:
        this.f14717d = r44;
        CloseGuard.f14760d.getClass();
        Class<?> r35 = Class.forName("dalvik.system.CloseGuard");     // Catch: Exception -> L16
        Method r45 = r35.getMethod("get", new Class[0]);     // Catch: Exception -> L16
        Method r02 = r35.getMethod("open", new Class[]{String.class});     // Catch: Exception -> L16
        Method r12 = r35.getMethod("warnIfOpen", new Class[0]);     // Catch: Exception -> L16
        r22 = r45;
    L17:
        this.f14718e = new CloseGuard(r22, r02, r12);
        return;
    L16:
        r02 = null;
        r12 = null;
    L5:
        e = move-exception;
        Platform.f14741a.getClass();
        Platform.f14742b.getClass();
        Platform.i("unable to load android socket classes", 5, e);
        r32 = null;
        goto L7
    }

    @Override // okhttp3.internal.platform.Platform
    public final CertificateChainCleaner b(X509TrustManager r32) {
        AndroidCertificateChainCleaner.f14745d.getClass();
        AndroidCertificateChainCleaner r02 = null;
        X509TrustManagerExtensions r12 = new X509TrustManagerExtensions(r32);     // Catch: IllegalArgumentException -> L5
    L6:
        if (r12 == null) goto L8;
        r02 = new AndroidCertificateChainCleaner(r32, r12);
    L8:
        if (r02 == null) goto L10;
        return r02;
    L10:
        return new BasicCertificateChainCleaner(c(r32));
    L5:
        r12 = null;
        goto L6
    }

    @Override // okhttp3.internal.platform.Platform
    public final TrustRootIndex c(X509TrustManager r7) {
        Method r12 = r7.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", new Class[]{X509Certificate.class});     // Catch: NoSuchMethodException -> L5
        r12.setAccessible(true);     // Catch: NoSuchMethodException -> L5
        return new CustomTrustRootIndex(r7, r12);
    L6:
        return super.c(r7);
    }

    @Override // okhttp3.internal.platform.Platform
    public final void d(SSLSocket r42, String r52, List r6) {
        l.g(r6, "protocols");
        Iterator r02 = this.f14717d.iterator();
    L4:
        if (r02.hasNext() == false) goto L8;
        Object r12 = r02.next();
        if (((SocketAdapter) r12).a(r42) == false) goto L4;
    L9:
        SocketAdapter r13 = (SocketAdapter) r12;
        if (r13 == null) goto L17;
        r13.d(r42, r52, r6);
        return;
    L17:
        return;
    L8:
        r12 = null;
        goto L9
    }

    @Override // okhttp3.internal.platform.Platform
    public final void e(Socket r22, InetSocketAddress r32, int r42) {
        l.g(r32, "address");
        r22.connect(r32, r42);     // Catch: ClassCastException -> L5
        return;
    L5:
        e = move-exception;
        if (Build.VERSION.SDK_INT == 26) goto L9;
        throw e;
    L9:
        throw new IOException("Exception in connect", e);
    }

    @Override // okhttp3.internal.platform.Platform
    public final String f(SSLSocket r52) {
        Iterator r02 = this.f14717d.iterator();
    L4:
        if (r02.hasNext() == false) goto L8;
        Object r12 = r02.next();
        if (((SocketAdapter) r12).a(r52) == false) goto L4;
    L9:
        SocketAdapter r13 = (SocketAdapter) r12;
        if (r13 != null) goto L13;
        return null;
    L13:
        return r13.b(r52);
    L8:
        r12 = null;
        goto L9
    }

    @Override // okhttp3.internal.platform.Platform
    public final Object g() {
        CloseGuard r12 = this.f14718e;
        r12.getClass();
        Method r32 = r12.f14761a;
        if (r32 == null) goto L10;
        Object r33 = r32.invoke(null, new Object[0]);     // Catch: Exception -> L7
        Method r13 = r12.f14762b;     // Catch: Exception -> L7
        l.d(r13);     // Catch: Exception -> L7
        r13.invoke(r33, new Object[]{"response.body().close()"});     // Catch: Exception -> L7
        return r33;
    L11:
        return null;
    L10:
        return null;
    }

    @Override // okhttp3.internal.platform.Platform
    public final boolean h(String r32) {
        l.g(r32, "hostname");
        if (Build.VERSION.SDK_INT < 24) goto L6;
        return AbstractC1162k.o(NetworkSecurityPolicy.getInstance(), r32);
    L6:
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted();
    }

    @Override // okhttp3.internal.platform.Platform
    public final void j(Object r32, String r42) {
        l.g(r42, "message");
        CloseGuard r02 = this.f14718e;
        r02.getClass();
        if (r32 != null) goto L9;
    L6:
        Platform.i(r42, 5, null);
        return;
    L9:
        Method r03 = r02.f14763c;     // Catch: Exception -> L8
        l.d(r03);     // Catch: Exception -> L8
        r03.invoke(r32, new Object[0]);     // Catch: Exception -> L8
    }
}
