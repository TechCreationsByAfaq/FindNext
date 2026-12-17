package okhttp3;

import B5.a;
import K5.m;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.l;
import okhttp3.internal.tls.CertificateChainCleaner;
import p5.AbstractC1545k;

/* loaded from: classes.dex */
public final class CertificatePinner {

    /* renamed from: c, reason: collision with root package name */
    public static final Companion f14163c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final CertificatePinner f14164d = null;

    /* renamed from: a, reason: collision with root package name */
    public final Set f14165a;

    /* renamed from: b, reason: collision with root package name */
    public final CertificateChainCleaner f14166b;

    public static final class Builder {

        /* renamed from: a, reason: collision with root package name */
        public final ArrayList f14167a;

        public Builder() {
            this.f14167a = new ArrayList();
        }
    }

    public static final class Companion {
        public /* synthetic */ Companion(int r12) {
            this();
        }

        private Companion() {
        }
    }

    public static final class Pin {
        public final boolean equals(Object r52) {
            if (this != r52) goto L6;
            return true;
        L6:
            if ((r52 instanceof Pin) == true) goto L8;
            return false;
        L8:
            Pin r53 = (Pin) r52;
            r53.getClass();
            if (l.c(null, null) == true) goto L11;
            return false;
        L11:
            r53.getClass();
            if (l.c(null, null) == true) goto L14;
            return false;
        L14:
            r53.getClass();
            if (l.c(null, null) == true) goto L17;
            return false;
        L17:
            return true;
        }

        public final int hashCode() {
            throw null;
        }

        public final String toString() {
            throw null;
        }
    }

    static {
        f14163c = new Companion(0);
        f14164d = new CertificatePinner(AbstractC1545k.N0(new Builder().f14167a), null);
    }

    public CertificatePinner(Set r12, CertificateChainCleaner r22) {
        this.f14165a = r12;
        this.f14166b = r22;
    }

    public final void a(String r22, List r32) {
        l.g(r22, "hostname");
        l.g(r32, "peerCertificates");
        b(r22, new CertificatePinner$check$1(this, r32, r22));
    }

    public final void b(String r22, a r32) {
        l.g(r22, "hostname");
        Iterator r23 = this.f14165a.iterator();
        if (r23.hasNext() == true) goto L5;
        return;
    L5:
        ((Pin) r23.next()).getClass();
        m.i0(null, "**.", false);
        throw null;
    }

    public final boolean equals(Object r32) {
        if ((r32 instanceof CertificatePinner) == false) goto L9;
        CertificatePinner r33 = (CertificatePinner) r32;
        if (l.c(r33.f14165a, this.f14165a) == false) goto L9;
        if (l.c(r33.f14166b, this.f14166b) == false) goto L9;
        return true;
    L9:
        return false;
    }

    public final int hashCode() {
        int r02 = (this.f14165a.hashCode() + 1517) * 41;
        CertificateChainCleaner r12 = this.f14166b;
        if (r12 == null) goto L5;
        int r13 = r12.hashCode();
    L7:
        return r02 + r13;
    L5:
        r13 = 0;
        goto L7
    }
}
