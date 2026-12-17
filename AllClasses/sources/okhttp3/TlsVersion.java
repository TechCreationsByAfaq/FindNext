package okhttp3;

import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public enum TlsVersion extends Enum<TlsVersion> {

    /* renamed from: b, reason: collision with root package name */
    public static final Companion f14371b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final TlsVersion f14372c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final TlsVersion f14373d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final TlsVersion f14374e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final TlsVersion f14375f = null;

    /* renamed from: l, reason: collision with root package name */
    public static final TlsVersion f14376l = null;

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ TlsVersion[] f14377m = null;

    /* renamed from: a, reason: collision with root package name */
    public final String f14378a;

    public static final class Companion {
        public /* synthetic */ Companion(int r12) {
            this();
        }

        public static TlsVersion a(String r22) {
            l.g(r22, "javaName");
            int r02 = r22.hashCode();
            if (r02 == 79201641) goto L21;
            if (r02 == 79923350) goto L18;
            switch(r02) {
                case -503070503: goto L15;
                case -503070502: goto L12;
                case -503070501: goto L9;
                default: goto L25;
            };
        L9:
            if (r22.equals("TLSv1.3") == false) goto L25;
            return TlsVersion.f14372c;
        L12:
            if (r22.equals("TLSv1.2") == false) goto L25;
            return TlsVersion.f14373d;
        L15:
            if (r22.equals("TLSv1.1") == false) goto L25;
            return TlsVersion.f14374e;
        L25:
            throw new IllegalArgumentException(l.k(r22, "Unexpected TLS version: "));
        L18:
            if (r22.equals("TLSv1") == false) goto L25;
            return TlsVersion.f14375f;
        L21:
            if (r22.equals("SSLv3") == false) goto L25;
            return TlsVersion.f14376l;
        }

        private Companion() {
        }
    }

    static {
        TlsVersion r02 = new TlsVersion("TLS_1_3", 0, "TLSv1.3");
        f14372c = r02;
        TlsVersion r12 = new TlsVersion("TLS_1_2", 1, "TLSv1.2");
        f14373d = r12;
        TlsVersion r22 = new TlsVersion("TLS_1_1", 2, "TLSv1.1");
        f14374e = r22;
        TlsVersion r42 = new TlsVersion("TLS_1_0", 3, "TLSv1");
        f14375f = r42;
        TlsVersion r6 = new TlsVersion("SSL_3_0", 4, "SSLv3");
        f14376l = r6;
        f14377m = new TlsVersion[]{r02, r12, r22, r42, r6};
        f14371b = new Companion(0);
    }

    TlsVersion(String r12, int r22, String r32) {
        this.f14378a = r32;
    }

    public static TlsVersion valueOf(String r12) {
        return (TlsVersion) Enum.valueOf(TlsVersion.class, r12);
    }

    public static TlsVersion[] values() {
        return (TlsVersion[]) f14377m.clone();
    }
}
