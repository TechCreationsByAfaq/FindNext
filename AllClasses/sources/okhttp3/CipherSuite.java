package okhttp3;

import K5.m;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class CipherSuite {

    /* renamed from: b, reason: collision with root package name */
    public static final Companion f14173b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final CipherSuite$Companion$ORDER_BY_NAME$1 f14174c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final LinkedHashMap f14175d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final CipherSuite f14176e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final CipherSuite f14177f = null;
    public static final CipherSuite g = null;

    /* renamed from: h, reason: collision with root package name */
    public static final CipherSuite f14178h = null;

    /* renamed from: i, reason: collision with root package name */
    public static final CipherSuite f14179i = null;
    public static final CipherSuite j = null;

    /* renamed from: k, reason: collision with root package name */
    public static final CipherSuite f14180k = null;

    /* renamed from: l, reason: collision with root package name */
    public static final CipherSuite f14181l = null;

    /* renamed from: m, reason: collision with root package name */
    public static final CipherSuite f14182m = null;

    /* renamed from: n, reason: collision with root package name */
    public static final CipherSuite f14183n = null;

    /* renamed from: o, reason: collision with root package name */
    public static final CipherSuite f14184o = null;

    /* renamed from: p, reason: collision with root package name */
    public static final CipherSuite f14185p = null;

    /* renamed from: q, reason: collision with root package name */
    public static final CipherSuite f14186q = null;

    /* renamed from: r, reason: collision with root package name */
    public static final CipherSuite f14187r = null;

    /* renamed from: s, reason: collision with root package name */
    public static final CipherSuite f14188s = null;

    /* renamed from: t, reason: collision with root package name */
    public static final CipherSuite f14189t = null;

    /* renamed from: a, reason: collision with root package name */
    public final String f14190a;

    public static final class Companion {
        public /* synthetic */ Companion(int r12) {
            this();
        }

        public static final CipherSuite a(Companion r12, String r22) {
            CipherSuite r13 = new CipherSuite(r22);
            CipherSuite.f14175d.put(r22, r13);
            return r13;
        }

        public final synchronized CipherSuite b(String r8) {
            monitor-enter(this);
            l.g(r8, "javaName");     // Catch: Throwable -> L15
            LinkedHashMap r02 = CipherSuite.f14175d;     // Catch: Throwable -> L15
            CipherSuite r12 = (CipherSuite) r02.get(r8);     // Catch: Throwable -> L15
            if (r12 == null) goto L6;
        L18:
            monitor-exit(this);
            return r12;
        L6:
            if (m.i0(r8, "TLS_", false) == false) goto L9;
            String r13 = r8.substring(4);     // Catch: Throwable -> L15
            l.f(r13, "this as java.lang.String).substring(startIndex)");     // Catch: Throwable -> L15
            String r14 = l.k(r13, "SSL_");     // Catch: Throwable -> L15
        L12:
            r12 = (CipherSuite) r02.get(r14);     // Catch: Throwable -> L15
            if (r12 != null) goto L17;
            r12 = new CipherSuite(r8);     // Catch: Throwable -> L15
        L17:
            r02.put(r8, r12);     // Catch: Throwable -> L15
            goto L18
        L9:
            if (m.i0(r8, "SSL_", false) == false) goto L11;
            String r22 = r8.substring(4);     // Catch: Throwable -> L15
            l.f(r22, "this as java.lang.String).substring(startIndex)");     // Catch: Throwable -> L15
            r14 = l.k(r22, "TLS_");     // Catch: Throwable -> L15
            goto L12
        L11:
            r14 = r8;
        L15:
            th = move-exception;
            throw th;
        }

        private Companion() {
        }
    }

    static {
        Companion r02 = new Companion(0);
        f14173b = r02;
        f14174c = new CipherSuite$Companion$ORDER_BY_NAME$1();
        f14175d = new LinkedHashMap();
        Companion.a(r02, "SSL_RSA_WITH_NULL_MD5");
        Companion.a(r02, "SSL_RSA_WITH_NULL_SHA");
        Companion.a(r02, "SSL_RSA_EXPORT_WITH_RC4_40_MD5");
        Companion.a(r02, "SSL_RSA_WITH_RC4_128_MD5");
        Companion.a(r02, "SSL_RSA_WITH_RC4_128_SHA");
        Companion.a(r02, "SSL_RSA_EXPORT_WITH_DES40_CBC_SHA");
        Companion.a(r02, "SSL_RSA_WITH_DES_CBC_SHA");
        f14176e = Companion.a(r02, "SSL_RSA_WITH_3DES_EDE_CBC_SHA");
        Companion.a(r02, "SSL_DHE_DSS_EXPORT_WITH_DES40_CBC_SHA");
        Companion.a(r02, "SSL_DHE_DSS_WITH_DES_CBC_SHA");
        Companion.a(r02, "SSL_DHE_DSS_WITH_3DES_EDE_CBC_SHA");
        Companion.a(r02, "SSL_DHE_RSA_EXPORT_WITH_DES40_CBC_SHA");
        Companion.a(r02, "SSL_DHE_RSA_WITH_DES_CBC_SHA");
        Companion.a(r02, "SSL_DHE_RSA_WITH_3DES_EDE_CBC_SHA");
        Companion.a(r02, "SSL_DH_anon_EXPORT_WITH_RC4_40_MD5");
        Companion.a(r02, "SSL_DH_anon_WITH_RC4_128_MD5");
        Companion.a(r02, "SSL_DH_anon_EXPORT_WITH_DES40_CBC_SHA");
        Companion.a(r02, "SSL_DH_anon_WITH_DES_CBC_SHA");
        Companion.a(r02, "SSL_DH_anon_WITH_3DES_EDE_CBC_SHA");
        Companion.a(r02, "TLS_KRB5_WITH_DES_CBC_SHA");
        Companion.a(r02, "TLS_KRB5_WITH_3DES_EDE_CBC_SHA");
        Companion.a(r02, "TLS_KRB5_WITH_RC4_128_SHA");
        Companion.a(r02, "TLS_KRB5_WITH_DES_CBC_MD5");
        Companion.a(r02, "TLS_KRB5_WITH_3DES_EDE_CBC_MD5");
        Companion.a(r02, "TLS_KRB5_WITH_RC4_128_MD5");
        Companion.a(r02, "TLS_KRB5_EXPORT_WITH_DES_CBC_40_SHA");
        Companion.a(r02, "TLS_KRB5_EXPORT_WITH_RC4_40_SHA");
        Companion.a(r02, "TLS_KRB5_EXPORT_WITH_DES_CBC_40_MD5");
        Companion.a(r02, "TLS_KRB5_EXPORT_WITH_RC4_40_MD5");
        f14177f = Companion.a(r02, "TLS_RSA_WITH_AES_128_CBC_SHA");
        Companion.a(r02, "TLS_DHE_DSS_WITH_AES_128_CBC_SHA");
        Companion.a(r02, "TLS_DHE_RSA_WITH_AES_128_CBC_SHA");
        Companion.a(r02, "TLS_DH_anon_WITH_AES_128_CBC_SHA");
        g = Companion.a(r02, "TLS_RSA_WITH_AES_256_CBC_SHA");
        Companion.a(r02, "TLS_DHE_DSS_WITH_AES_256_CBC_SHA");
        Companion.a(r02, "TLS_DHE_RSA_WITH_AES_256_CBC_SHA");
        Companion.a(r02, "TLS_DH_anon_WITH_AES_256_CBC_SHA");
        Companion.a(r02, "TLS_RSA_WITH_NULL_SHA256");
        Companion.a(r02, "TLS_RSA_WITH_AES_128_CBC_SHA256");
        Companion.a(r02, "TLS_RSA_WITH_AES_256_CBC_SHA256");
        Companion.a(r02, "TLS_DHE_DSS_WITH_AES_128_CBC_SHA256");
        Companion.a(r02, "TLS_RSA_WITH_CAMELLIA_128_CBC_SHA");
        Companion.a(r02, "TLS_DHE_DSS_WITH_CAMELLIA_128_CBC_SHA");
        Companion.a(r02, "TLS_DHE_RSA_WITH_CAMELLIA_128_CBC_SHA");
        Companion.a(r02, "TLS_DHE_RSA_WITH_AES_128_CBC_SHA256");
        Companion.a(r02, "TLS_DHE_DSS_WITH_AES_256_CBC_SHA256");
        Companion.a(r02, "TLS_DHE_RSA_WITH_AES_256_CBC_SHA256");
        Companion.a(r02, "TLS_DH_anon_WITH_AES_128_CBC_SHA256");
        Companion.a(r02, "TLS_DH_anon_WITH_AES_256_CBC_SHA256");
        Companion.a(r02, "TLS_RSA_WITH_CAMELLIA_256_CBC_SHA");
        Companion.a(r02, "TLS_DHE_DSS_WITH_CAMELLIA_256_CBC_SHA");
        Companion.a(r02, "TLS_DHE_RSA_WITH_CAMELLIA_256_CBC_SHA");
        Companion.a(r02, "TLS_PSK_WITH_RC4_128_SHA");
        Companion.a(r02, "TLS_PSK_WITH_3DES_EDE_CBC_SHA");
        Companion.a(r02, "TLS_PSK_WITH_AES_128_CBC_SHA");
        Companion.a(r02, "TLS_PSK_WITH_AES_256_CBC_SHA");
        Companion.a(r02, "TLS_RSA_WITH_SEED_CBC_SHA");
        f14178h = Companion.a(r02, "TLS_RSA_WITH_AES_128_GCM_SHA256");
        f14179i = Companion.a(r02, "TLS_RSA_WITH_AES_256_GCM_SHA384");
        Companion.a(r02, "TLS_DHE_RSA_WITH_AES_128_GCM_SHA256");
        Companion.a(r02, "TLS_DHE_RSA_WITH_AES_256_GCM_SHA384");
        Companion.a(r02, "TLS_DHE_DSS_WITH_AES_128_GCM_SHA256");
        Companion.a(r02, "TLS_DHE_DSS_WITH_AES_256_GCM_SHA384");
        Companion.a(r02, "TLS_DH_anon_WITH_AES_128_GCM_SHA256");
        Companion.a(r02, "TLS_DH_anon_WITH_AES_256_GCM_SHA384");
        Companion.a(r02, "TLS_EMPTY_RENEGOTIATION_INFO_SCSV");
        Companion.a(r02, "TLS_FALLBACK_SCSV");
        Companion.a(r02, "TLS_ECDH_ECDSA_WITH_NULL_SHA");
        Companion.a(r02, "TLS_ECDH_ECDSA_WITH_RC4_128_SHA");
        Companion.a(r02, "TLS_ECDH_ECDSA_WITH_3DES_EDE_CBC_SHA");
        Companion.a(r02, "TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA");
        Companion.a(r02, "TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA");
        Companion.a(r02, "TLS_ECDHE_ECDSA_WITH_NULL_SHA");
        Companion.a(r02, "TLS_ECDHE_ECDSA_WITH_RC4_128_SHA");
        Companion.a(r02, "TLS_ECDHE_ECDSA_WITH_3DES_EDE_CBC_SHA");
        Companion.a(r02, "TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA");
        Companion.a(r02, "TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA");
        Companion.a(r02, "TLS_ECDH_RSA_WITH_NULL_SHA");
        Companion.a(r02, "TLS_ECDH_RSA_WITH_RC4_128_SHA");
        Companion.a(r02, "TLS_ECDH_RSA_WITH_3DES_EDE_CBC_SHA");
        Companion.a(r02, "TLS_ECDH_RSA_WITH_AES_128_CBC_SHA");
        Companion.a(r02, "TLS_ECDH_RSA_WITH_AES_256_CBC_SHA");
        Companion.a(r02, "TLS_ECDHE_RSA_WITH_NULL_SHA");
        Companion.a(r02, "TLS_ECDHE_RSA_WITH_RC4_128_SHA");
        Companion.a(r02, "TLS_ECDHE_RSA_WITH_3DES_EDE_CBC_SHA");
        j = Companion.a(r02, "TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA");
        f14180k = Companion.a(r02, "TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA");
        Companion.a(r02, "TLS_ECDH_anon_WITH_NULL_SHA");
        Companion.a(r02, "TLS_ECDH_anon_WITH_RC4_128_SHA");
        Companion.a(r02, "TLS_ECDH_anon_WITH_3DES_EDE_CBC_SHA");
        Companion.a(r02, "TLS_ECDH_anon_WITH_AES_128_CBC_SHA");
        Companion.a(r02, "TLS_ECDH_anon_WITH_AES_256_CBC_SHA");
        Companion.a(r02, "TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA256");
        Companion.a(r02, "TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA384");
        Companion.a(r02, "TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA256");
        Companion.a(r02, "TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA384");
        Companion.a(r02, "TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA256");
        Companion.a(r02, "TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA384");
        Companion.a(r02, "TLS_ECDH_RSA_WITH_AES_128_CBC_SHA256");
        Companion.a(r02, "TLS_ECDH_RSA_WITH_AES_256_CBC_SHA384");
        f14181l = Companion.a(r02, "TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256");
        f14182m = Companion.a(r02, "TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384");
        Companion.a(r02, "TLS_ECDH_ECDSA_WITH_AES_128_GCM_SHA256");
        Companion.a(r02, "TLS_ECDH_ECDSA_WITH_AES_256_GCM_SHA384");
        f14183n = Companion.a(r02, "TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256");
        f14184o = Companion.a(r02, "TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384");
        Companion.a(r02, "TLS_ECDH_RSA_WITH_AES_128_GCM_SHA256");
        Companion.a(r02, "TLS_ECDH_RSA_WITH_AES_256_GCM_SHA384");
        Companion.a(r02, "TLS_ECDHE_PSK_WITH_AES_128_CBC_SHA");
        Companion.a(r02, "TLS_ECDHE_PSK_WITH_AES_256_CBC_SHA");
        f14185p = Companion.a(r02, "TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256");
        f14186q = Companion.a(r02, "TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256");
        Companion.a(r02, "TLS_DHE_RSA_WITH_CHACHA20_POLY1305_SHA256");
        Companion.a(r02, "TLS_ECDHE_PSK_WITH_CHACHA20_POLY1305_SHA256");
        f14187r = Companion.a(r02, "TLS_AES_128_GCM_SHA256");
        f14188s = Companion.a(r02, "TLS_AES_256_GCM_SHA384");
        f14189t = Companion.a(r02, "TLS_CHACHA20_POLY1305_SHA256");
        Companion.a(r02, "TLS_AES_128_CCM_SHA256");
        Companion.a(r02, "TLS_AES_128_CCM_8_SHA256");
    }

    public CipherSuite(String r12) {
        this.f14190a = r12;
    }

    public final String toString() {
        return this.f14190a;
    }
}
