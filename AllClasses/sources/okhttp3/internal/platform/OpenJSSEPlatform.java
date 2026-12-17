package okhttp3.internal.platform;

import java.security.Provider;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.l;
import org.openjsse.net.ssl.OpenJSSE;

/* loaded from: classes.dex */
public final class OpenJSSEPlatform extends Platform {

    /* renamed from: e, reason: collision with root package name */
    public static final Companion f14738e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final boolean f14739f = false;

    /* renamed from: d, reason: collision with root package name */
    public final Provider f14740d;

    public static final class Companion {
        public /* synthetic */ Companion(int r12) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        boolean r12 = false;
        f14738e = new Companion(0 == true ? 1 : 0);
        Class.forName("org.openjsse.net.ssl.OpenJSSE", false, Companion.class.getClassLoader());     // Catch: ClassNotFoundException -> L7
        r12 = true;
    L5:
        f14739f = r12;
    }

    public /* synthetic */ OpenJSSEPlatform(int r12) {
        this();
    }

    @Override // okhttp3.internal.platform.Platform
    public final void d(SSLSocket r22, String r32, List r42) {
        l.g(r42, "protocols");
        super.d(r22, r32, r42);
    }

    @Override // okhttp3.internal.platform.Platform
    public final String f(SSLSocket r12) {
        return null;
    }

    @Override // okhttp3.internal.platform.Platform
    public final SSLContext k() {
        SSLContext r02 = SSLContext.getInstance("TLSv1.3", this.f14740d);
        l.f(r02, "getInstance(\"TLSv1.3\", provider)");
        return r02;
    }

    @Override // okhttp3.internal.platform.Platform
    public final X509TrustManager m() {
        TrustManagerFactory r02 = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm(), this.f14740d);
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

    private OpenJSSEPlatform() {
        this.f14740d = new OpenJSSE();
    }
}
