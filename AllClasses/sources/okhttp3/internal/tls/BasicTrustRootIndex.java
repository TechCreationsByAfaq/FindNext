package okhttp3.internal.tls;

import java.security.cert.X509Certificate;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import javax.security.auth.x500.X500Principal;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class BasicTrustRootIndex implements TrustRootIndex {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f14778a;

    public BasicTrustRootIndex(X509Certificate... r7) {
        l.g(r7, "caCerts");
        LinkedHashMap r02 = new LinkedHashMap();
        int r12 = r7.length;
        int r22 = 0;
    L3:
        if (r22 >= r12) goto L8;
        X509Certificate r32 = r7[r22];
        r22 = r22 + 1;
        X500Principal r42 = r32.getSubjectX500Principal();
        l.f(r42, "caCert.subjectX500Principal");
        Object r52 = r02.get(r42);
        if (r52 != null) goto L7;
        r52 = new LinkedHashSet();
        r02.put(r42, r52);
    L7:
        ((Set) r52).add(r32);
        goto L3
    L8:
        this.f14778a = r02;
    }

    @Override // okhttp3.internal.tls.TrustRootIndex
    public final X509Certificate a(X509Certificate r52) {
        l.g(r52, "cert");
        X500Principal r02 = r52.getIssuerX500Principal();
        Set r03 = (Set) this.f14778a.get(r02);
        Object r12 = null;
        if (r03 != null) goto L5;
        return null;
    L5:
        Iterator r04 = r03.iterator();
    L7:
        if (r04.hasNext() == false) goto L12;
        Object r22 = r04.next();
        r52.verify(((X509Certificate) r22).getPublicKey());     // Catch: Exception -> L13
        r12 = r22;
    L12:
        return (X509Certificate) r12;
    }

    public final boolean equals(Object r22) {
        if (r22 != this) goto L4;
    L9:
        return true;
    L4:
        if ((r22 instanceof BasicTrustRootIndex) == true) goto L6;
    L8:
        return false;
    L6:
        if (l.c(((BasicTrustRootIndex) r22).f14778a, this.f14778a) == false) goto L8;
        goto L8
    }

    public final int hashCode() {
        return this.f14778a.hashCode();
    }
}
