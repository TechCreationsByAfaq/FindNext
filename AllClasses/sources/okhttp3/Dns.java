package okhttp3;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.List;
import kotlin.jvm.internal.l;
import p5.AbstractC1544j;

/* loaded from: classes.dex */
public interface Dns {

    /* renamed from: a, reason: collision with root package name */
    public static final Dns f14222a = null;

    public static final class Companion {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int f14223a = 0;

        public static final class DnsSystem implements Dns {
            public DnsSystem() {
            }

            @Override // okhttp3.Dns
            public final List a(String r42) {
                l.g(r42, "hostname");
                InetAddress[] r02 = InetAddress.getAllByName(r42);     // Catch: NullPointerException -> L5
                l.f(r02, "getAllByName(hostname)");     // Catch: NullPointerException -> L5
                return AbstractC1544j.k0(r02);
            L5:
                e = move-exception;
                UnknownHostException r12 = new UnknownHostException(l.k(r42, "Broken system behaviour for dns lookup of "));
                r12.initCause(e);
                throw r12;
            }
        }

        static {
            new Companion();
        }

        private Companion() {
        }
    }

    static {
        int r02 = Companion.f14223a;
        f14222a = new Companion.DnsSystem();
    }

    List a(String r12);
}
