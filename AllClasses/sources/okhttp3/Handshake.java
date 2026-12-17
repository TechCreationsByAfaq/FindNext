package okhttp3;

import B5.a;
import I2.b;
import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import kotlin.jvm.internal.l;
import o5.C1511k;
import okhttp3.TlsVersion;
import okhttp3.internal.Util;
import p5.AbstractC1547m;
import p5.C1553s;

/* loaded from: classes.dex */
public final class Handshake {

    /* renamed from: e, reason: collision with root package name */
    public static final Companion f14225e = null;

    /* renamed from: a, reason: collision with root package name */
    public final TlsVersion f14226a;

    /* renamed from: b, reason: collision with root package name */
    public final CipherSuite f14227b;

    /* renamed from: c, reason: collision with root package name */
    public final List f14228c;

    /* renamed from: d, reason: collision with root package name */
    public final C1511k f14229d;

    public static final class Companion {
        public /* synthetic */ Companion(int r12) {
            this();
        }

        public static Handshake a(SSLSession r52) {
            List r02 = C1553s.f14914a;
            String r12 = r52.getCipherSuite();
            if (r12 == null) goto L31;
            if (r12.equals("TLS_NULL_WITH_NULL_NULL") == false) goto L7;
            boolean r22 = true;
        L8:
            if (r22 == true) goto L29;
            CipherSuite r13 = CipherSuite.f14173b.b(r12);
            String r23 = r52.getProtocol();
            if (r23 == null) goto L27;
            if ("NONE".equals(r23) == true) goto L25;
            TlsVersion.f14371b.getClass();
            TlsVersion r24 = TlsVersion.Companion.a(r23);
            Certificate[] r32 = r52.getPeerCertificates();     // Catch: SSLPeerUnverifiedException -> L32
            if (r32 == null) goto L18;
            List r33 = Util.l(Arrays.copyOf(r32, r32.length));     // Catch: SSLPeerUnverifiedException -> L32
        L19:
            Certificate[] r53 = r52.getLocalCertificates();
            if (r53 == null) goto L23;
            r02 = Util.l(Arrays.copyOf(r53, r53.length));
        L23:
            return new Handshake(r24, r13, r02, new Handshake$Companion$handshake$1(r33));
        L18:
            r33 = r02;
            goto L19
        L25:
            throw new IOException("tlsVersion == NONE");
        L27:
            throw new IllegalStateException("tlsVersion == null");
        L29:
            throw new IOException(l.k(r12, "cipherSuite == "));
        L7:
            r22 = r12.equals("SSL_NULL_WITH_NULL_NULL");
            goto L8
        L31:
            throw new IllegalStateException("cipherSuite == null");
        }

        private Companion() {
        }
    }

    static {
        f14225e = new Companion(0);
    }

    public Handshake(TlsVersion r12, CipherSuite r22, List r32, a r42) {
        this.f14226a = r12;
        this.f14227b = r22;
        this.f14228c = r32;
        this.f14229d = b.L(new Handshake$peerCertificates$2(r42));
    }

    public final List a() {
        return (List) this.f14229d.getValue();
    }

    public final boolean equals(Object r32) {
        if ((r32 instanceof Handshake) == false) goto L13;
        Handshake r33 = (Handshake) r32;
        if (r33.f14226a != this.f14226a) goto L13;
        if (l.c(r33.f14227b, this.f14227b) == false) goto L13;
        if (l.c(r33.a(), a()) == false) goto L13;
        if (l.c(r33.f14228c, this.f14228c) == false) goto L13;
        return true;
    L13:
        return false;
    }

    public final int hashCode() {
        int r02 = (this.f14226a.hashCode() + 527) * 31;
        int r12 = (this.f14227b.hashCode() + r02) * 31;
        int r03 = (a().hashCode() + r12) * 31;
        return this.f14228c.hashCode() + r03;
    }

    public final String toString() {
        List r02 = a();
        ArrayList r12 = new ArrayList(AbstractC1547m.i0(r02));
        Iterator r03 = r02.iterator();
    L4:
        if (r03.hasNext() == false) goto L10;
        Certificate r22 = (Certificate) r03.next();
        if ((r22 instanceof X509Certificate) == false) goto L8;
        String r23 = ((X509Certificate) r22).getSubjectDN().toString();
    L9:
        r12.add(r23);
        goto L4
    L8:
        r23 = r22.getType();
        l.f(r23, "type");
        goto L9
    L10:
        String r04 = r12.toString();
        StringBuilder r13 = new StringBuilder("Handshake{tlsVersion=");
        r13.append(this.f14226a);
        r13.append(" cipherSuite=");
        r13.append(this.f14227b);
        r13.append(" peerCertificates=");
        r13.append(r04);
        r13.append(" localCertificates=");
        List r24 = this.f14228c;
        ArrayList r05 = new ArrayList(AbstractC1547m.i0(r24));
        Iterator r25 = r24.iterator();
    L12:
        if (r25.hasNext() == false) goto L18;
        Certificate r42 = (Certificate) r25.next();
        if ((r42 instanceof X509Certificate) == false) goto L16;
        String r43 = ((X509Certificate) r42).getSubjectDN().toString();
    L17:
        r05.add(r43);
        goto L12
    L16:
        r43 = r42.getType();
        l.f(r43, "type");
        goto L17
    L18:
        r13.append(r05);
        r13.append('}');
        return r13.toString();
    }
}
