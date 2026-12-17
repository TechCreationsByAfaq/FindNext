package okhttp3.internal.platform.android;

import android.net.http.X509TrustManagerExtensions;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.l;
import okhttp3.internal.tls.CertificateChainCleaner;

/* loaded from: classes.dex */
public final class AndroidCertificateChainCleaner extends CertificateChainCleaner {

    /* renamed from: d, reason: collision with root package name */
    public static final Companion f14745d = null;

    /* renamed from: b, reason: collision with root package name */
    public final X509TrustManager f14746b;

    /* renamed from: c, reason: collision with root package name */
    public final X509TrustManagerExtensions f14747c;

    public static final class Companion {
        public /* synthetic */ Companion(int r12) {
            this();
        }

        private Companion() {
        }
    }

    static {
        f14745d = new Companion(0);
    }

    public AndroidCertificateChainCleaner(X509TrustManager r12, X509TrustManagerExtensions r22) {
        this.f14746b = r12;
        this.f14747c = r22;
    }

    @Override // okhttp3.internal.tls.CertificateChainCleaner
    public final List a(String r32, List r42) {
        l.g(r42, "chain");
        l.g(r32, "hostname");
        Object[] r43 = r42.toArray(new X509Certificate[0]);
        if (r43 == null) goto L11;
        X509Certificate[] r44 = (X509Certificate[]) r43;
        List<X509Certificate> r33 = this.f14747c.checkServerTrusted(r44, "RSA", r32);     // Catch: CertificateException -> L7
        l.f(r33, "x509TrustManagerExtensio…ficates, \"RSA\", hostname)");     // Catch: CertificateException -> L7
        return r33;
    L7:
        e = move-exception;
        SSLPeerUnverifiedException r45 = new SSLPeerUnverifiedException(e.getMessage());
        r45.initCause(e);
        throw r45;
    L11:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
    }

    public final boolean equals(Object r22) {
        if ((r22 instanceof AndroidCertificateChainCleaner) == true) goto L5;
    L7:
        return false;
    L5:
        if (((AndroidCertificateChainCleaner) r22).f14746b != this.f14746b) goto L7;
        return true;
    }

    public final int hashCode() {
        return System.identityHashCode(this.f14746b);
    }
}
