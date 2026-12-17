package okhttp3.internal.platform;

import java.security.Provider;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.l;
import okhttp3.internal.platform.Platform;
import org.conscrypt.Conscrypt;
import org.conscrypt.ConscryptHostnameVerifier;

/* loaded from: classes.dex */
public final class ConscryptPlatform extends Platform {

    /* renamed from: e, reason: collision with root package name */
    public static final Companion f14724e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final boolean f14725f = false;

    /* renamed from: d, reason: collision with root package name */
    public final Provider f14726d;

    public static final class Companion {
        public /* synthetic */ Companion(int r12) {
            this();
        }

        public static boolean a() {
            Conscrypt.Version r02 = Conscrypt.version();
            if (r02.major() == 2) goto L10;
            if (r02.major() <= 2) goto L8;
            return true;
        L8:
            return false;
        L10:
            if (r02.minor() == 1) goto L17;
            if (r02.minor() <= 1) goto L15;
            return true;
        L15:
            return false;
        L17:
            if (r02.patch() < 0) goto L20;
            return true;
        L20:
            return false;
        }

        public static boolean b() {
            return ConscryptPlatform.f14725f;
        }

        private Companion() {
        }
    }

    public static final class DisabledHostnameVerifier implements ConscryptHostnameVerifier {

        /* renamed from: a, reason: collision with root package name */
        public static final DisabledHostnameVerifier f14727a = null;

        static {
            f14727a = new DisabledHostnameVerifier();
        }

        private DisabledHostnameVerifier() {
        }
    }

    static {
        boolean r12 = false;
        r12 = false;
        r12 = false;
        f14724e = new Companion(r12 ? 1 : 0);
        Class.forName("org.conscrypt.Conscrypt$Version", false, Companion.class.getClassLoader());     // Catch: Throwable -> L10
        if (Conscrypt.isAvailable() == false) goto L8;
        if (Companion.a() == false) goto L8;
        r12 = true;
    L8:
        f14725f = r12;
    }

    public /* synthetic */ ConscryptPlatform(int r12) {
        this();
    }

    @Override // okhttp3.internal.platform.Platform
    public final void d(SSLSocket r22, String r32, List r42) {
        l.g(r42, "protocols");
        if (Conscrypt.isConscrypt(r22) == false) goto L9;
        Conscrypt.setUseSessionTickets(r22, true);
        Platform.f14741a.getClass();
        Object[] r33 = Platform.Companion.a(r42).toArray(new String[0]);
        if (r33 == null) goto L8;
        Conscrypt.setApplicationProtocols(r22, (String[]) r33);
        return;
    L8:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
    L9:
        super.d(r22, r32, r42);
    }

    @Override // okhttp3.internal.platform.Platform
    public final String f(SSLSocket r22) {
        if (Conscrypt.isConscrypt(r22) == true) goto L7;
        return null;
    L7:
        return Conscrypt.getApplicationProtocol(r22);
    }

    @Override // okhttp3.internal.platform.Platform
    public final SSLContext k() {
        SSLContext r02 = SSLContext.getInstance("TLS", this.f14726d);
        l.f(r02, "getInstance(\"TLS\", provider)");
        return r02;
    }

    @Override // okhttp3.internal.platform.Platform
    public final SSLSocketFactory l(X509TrustManager r52) {
        SSLContext r02 = k();
        r02.init(null, new TrustManager[]{r52}, null);
        SSLSocketFactory r53 = r02.getSocketFactory();
        l.f(r53, "newSSLContext().apply {\n…null)\n    }.socketFactory");
        return r53;
    }

    @Override // okhttp3.internal.platform.Platform
    public final X509TrustManager m() {
        TrustManagerFactory r02 = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        r02.init(null);
        TrustManager[] r03 = r02.getTrustManagers();
        l.d(r03);
        if (r03.length != 1) goto L11;
        TrustManager r12 = r03[0];
        if ((r12 instanceof X509TrustManager) == false) goto L11;
        if (r12 == null) goto L10;
        X509TrustManager r13 = (X509TrustManager) r12;
        Conscrypt.setHostnameVerifier(r13, DisabledHostnameVerifier.f14727a);
        return r13;
    L10:
        throw new NullPointerException("null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
    L11:
        String r04 = Arrays.toString(r03);
        l.f(r04, "toString(this)");
        throw new IllegalStateException(l.k(r04, "Unexpected default trust managers: ").toString());
    }

    private ConscryptPlatform() {
        Provider r02 = Conscrypt.newProvider();
        l.f(r02, "newProvider()");
        this.f14726d = r02;
    }
}
