package okhttp3.internal.cache;

import okhttp3.Request;
import okhttp3.Response;

/* loaded from: classes.dex */
public final class CacheStrategy {

    /* renamed from: a, reason: collision with root package name */
    public final Request f14389a;

    /* renamed from: b, reason: collision with root package name */
    public final Response f14390b;

    public static final class Companion {
        public /* synthetic */ Companion(int r12) {
            this();
        }

        private Companion() {
        }
    }

    public static final class Factory {
    }

    static {
        new Companion(0);
    }

    public CacheStrategy(Request r12, Response r22) {
        this.f14389a = r12;
        this.f14390b = r22;
    }
}
