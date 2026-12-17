package okhttp3.internal.tls;

import java.security.GeneralSecurityException;
import java.security.cert.X509Certificate;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class BasicCertificateChainCleaner extends CertificateChainCleaner {

    /* renamed from: b, reason: collision with root package name */
    public final TrustRootIndex f14777b;

    public static final class Companion {
        public /* synthetic */ Companion(int r12) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
    }

    public BasicCertificateChainCleaner(TrustRootIndex r22) {
        l.g(r22, "trustRootIndex");
        this.f14777b = r22;
    }

    @Override // okhttp3.internal.tls.CertificateChainCleaner
    public final List a(String r8, List r9) {
        l.g(r9, "chain");
        l.g(r8, "hostname");
        ArrayDeque r82 = new ArrayDeque(r9);
        ArrayList r92 = new ArrayList();
        Object r02 = r82.removeFirst();
        l.f(r02, "queue.removeFirst()");
        r92.add(r02);
        int r03 = 0;
        boolean r12 = false;
    L4:
        if (r03 >= 9) goto L35;
        r03 = r03 + 1;
        X509Certificate r22 = (X509Certificate) r92.get(r92.size() - 1);
        X509Certificate r42 = this.f14777b.a(r22);
        if (r42 != null) goto L8;
        Iterator r32 = r82.iterator();
        l.f(r32, "queue.iterator()");
    L20:
        if (r32.hasNext() == false) goto L30;
        Object r43 = r32.next();
        if (r43 == null) goto L29;
        X509Certificate r44 = (X509Certificate) r43;
        if (l.c(r22.getIssuerDN(), r44.getSubjectDN()) == false) goto L20;
        r22.verify(r44.getPublicKey());     // Catch: GeneralSecurityException -> L37
        r32.remove();
        r92.add(r44);
        goto L4
    L29:
        throw new NullPointerException("null cannot be cast to non-null type java.security.cert.X509Certificate");
    L30:
        if (r12 == false) goto L33;
        return r92;
    L33:
        throw new SSLPeerUnverifiedException(l.k(r22, "Failed to find a trusted cert that signed "));
    L8:
        if (r92.size() <= 1) goto L10;
    L11:
        r92.add(r42);
    L13:
        if (l.c(r42.getIssuerDN(), r42.getSubjectDN()) == true) goto L38;
    L17:
        r12 = true;
        goto L4
    L38:
        r42.verify(r42.getPublicKey());     // Catch: GeneralSecurityException -> L36
        return r92;
    L10:
        if (r22.equals(r42) == true) goto L13;
    L35:
        throw new SSLPeerUnverifiedException(l.k(r92, "Certificate chain too long: "));
    }

    public final boolean equals(Object r32) {
        if (r32 != this) goto L6;
        return true;
    L6:
        if ((r32 instanceof BasicCertificateChainCleaner) == true) goto L8;
    L10:
        return false;
    L8:
        if (l.c(((BasicCertificateChainCleaner) r32).f14777b, this.f14777b) == false) goto L10;
        return true;
    }

    public final int hashCode() {
        return this.f14777b.hashCode();
    }
}
