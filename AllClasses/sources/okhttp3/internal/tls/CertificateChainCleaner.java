package okhttp3.internal.tls;

import java.util.List;

/* loaded from: classes.dex */
public abstract class CertificateChainCleaner {

    /* renamed from: a, reason: collision with root package name */
    public static final Companion f14779a = null;

    public static final class Companion {
        public /* synthetic */ Companion(int r12) {
            this();
        }

        private Companion() {
        }
    }

    static {
        f14779a = new Companion(0);
    }

    public CertificateChainCleaner() {
    }

    public abstract List a(String r12, List r22);
}
