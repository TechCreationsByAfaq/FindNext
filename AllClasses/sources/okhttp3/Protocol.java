package okhttp3;

import java.io.IOException;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public enum Protocol extends Enum<Protocol> {

    /* renamed from: b, reason: collision with root package name */
    public static final Companion f14313b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final Protocol f14314c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final Protocol f14315d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final Protocol f14316e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final Protocol f14317f = null;

    /* renamed from: l, reason: collision with root package name */
    public static final Protocol f14318l = null;

    /* renamed from: m, reason: collision with root package name */
    public static final Protocol f14319m = null;

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ Protocol[] f14320n = null;

    /* renamed from: a, reason: collision with root package name */
    public final String f14321a;

    public static final class Companion {
        public /* synthetic */ Companion(int r12) {
            this();
        }

        public static Protocol a(String r22) {
            Protocol r02 = Protocol.f14314c;
            if (r22.equals("http/1.0") == true) goto L19;
            r02 = Protocol.f14315d;
            if (r22.equals("http/1.1") == true) goto L19;
            r02 = Protocol.f14318l;
            if (r22.equals("h2_prior_knowledge") == true) goto L19;
            r02 = Protocol.f14317f;
            if (r22.equals("h2") == true) goto L19;
            r02 = Protocol.f14316e;
            if (r22.equals("spdy/3.1") == true) goto L19;
            r02 = Protocol.f14319m;
            if (r22.equals("quic") == true) goto L19;
            throw new IOException(l.k(r22, "Unexpected protocol: "));
        L19:
            return r02;
        }

        private Companion() {
        }
    }

    static {
        Protocol r02 = new Protocol("HTTP_1_0", 0, "http/1.0");
        f14314c = r02;
        Protocol r12 = new Protocol("HTTP_1_1", 1, "http/1.1");
        f14315d = r12;
        Protocol r22 = new Protocol("SPDY_3", 2, "spdy/3.1");
        f14316e = r22;
        Protocol r42 = new Protocol("HTTP_2", 3, "h2");
        f14317f = r42;
        Protocol r6 = new Protocol("H2_PRIOR_KNOWLEDGE", 4, "h2_prior_knowledge");
        f14318l = r6;
        Protocol r8 = new Protocol("QUIC", 5, "quic");
        f14319m = r8;
        f14320n = new Protocol[]{r02, r12, r22, r42, r6, r8};
        f14313b = new Companion(0);
    }

    Protocol(String r12, int r22, String r32) {
        this.f14321a = r32;
    }

    public static Protocol valueOf(String r12) {
        return (Protocol) Enum.valueOf(Protocol.class, r12);
    }

    public static Protocol[] values() {
        return (Protocol[]) f14320n.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f14321a;
    }
}
