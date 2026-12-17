package okhttp3.internal.http1;

import Y5.t;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class HeadersReader {

    /* renamed from: a, reason: collision with root package name */
    public final t f14528a;

    /* renamed from: b, reason: collision with root package name */
    public long f14529b;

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

    public HeadersReader(t r32) {
        l.g(r32, "source");
        this.f14528a = r32;
        this.f14529b = 262144;
    }
}
