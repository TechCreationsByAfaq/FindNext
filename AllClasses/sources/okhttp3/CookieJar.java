package okhttp3;

import java.util.List;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public interface CookieJar {

    /* renamed from: a, reason: collision with root package name */
    public static final CookieJar f14214a = null;

    public static final class Companion {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int f14215a = 0;

        public static final class NoCookies implements CookieJar {
            public NoCookies() {
            }

            @Override // okhttp3.CookieJar
            public final void a(HttpUrl r22) {
                l.g(r22, "url");
            }

            @Override // okhttp3.CookieJar
            public final void b(HttpUrl r12, List r22) {
                l.g(r12, "url");
            }
        }

        static {
            new Companion();
        }

        private Companion() {
        }
    }

    static {
        int r02 = Companion.f14215a;
        f14214a = new Companion.NoCookies();
    }

    void a(HttpUrl r12);

    void b(HttpUrl r12, List r22);
}
