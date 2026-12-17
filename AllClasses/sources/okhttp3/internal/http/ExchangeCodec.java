package okhttp3.internal.http;

import Y5.x;
import Y5.z;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.connection.RealConnection;

/* loaded from: classes.dex */
public interface ExchangeCodec {

    public static final class Companion {
        static {
            new Companion();
        }

        private Companion() {
        }
    }

    void a();

    void b(Request r12);

    void c();

    void cancel();

    long d(Response r12);

    z e(Response r12);

    x f(Request r12, long r22);

    Response.Builder g(boolean r12);

    RealConnection h();
}
