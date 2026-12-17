package okhttp3;

import kotlin.jvm.internal.l;
import okhttp3.internal.authenticator.JavaNetAuthenticator;

/* loaded from: classes.dex */
public interface Authenticator {

    /* renamed from: a, reason: collision with root package name */
    public static final Authenticator f14148a = null;

    public static final class Companion {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int f14149a = 0;

        public static final class AuthenticatorNone implements Authenticator {
            public AuthenticatorNone() {
            }

            @Override // okhttp3.Authenticator
            public final Request a(Route r12, Response r22) {
                l.g(r22, "response");
                return null;
            }
        }

        static {
            new Companion();
        }

        private Companion() {
        }
    }

    static {
        int r02 = Companion.f14149a;
        f14148a = new Companion.AuthenticatorNone();
        new JavaNetAuthenticator(0);
    }

    Request a(Route r12, Response r22);
}
