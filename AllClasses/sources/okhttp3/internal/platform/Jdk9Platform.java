package okhttp3.internal.platform;

import K5.m;
import java.util.List;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.l;
import o0.f;
import okhttp3.internal.platform.Platform;

/* loaded from: classes.dex */
public class Jdk9Platform extends Platform {

    /* renamed from: d, reason: collision with root package name */
    public static final Companion f14736d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final boolean f14737e = false;

    public static final class Companion {
        public /* synthetic */ Companion(int r12) {
            this();
        }

        private Companion() {
        }
    }

    static {
        boolean r12 = false;
        r12 = false;
        f14736d = new Companion(r12 ? 1 : 0);
        String r02 = System.getProperty("java.specification.version");
        if (r02 != null) goto L5;
        Integer r03 = null;
    L7:
        if (r03 != null) goto L9;
        SSLSocket.class.getMethod("getApplicationProtocol", new Class[0]);     // Catch: NoSuchMethodException -> L15
    L10:
        r12 = true;
    L13:
        f14737e = r12;
        return;
    L9:
        if (r03.intValue() < 9) goto L13;
    L5:
        r03 = m.j0(r02);
        goto L7
    }

    public Jdk9Platform() {
    }

    @Override // okhttp3.internal.platform.Platform
    public final void d(SSLSocket r22, String r32, List r42) {
        l.g(r42, "protocols");
        SSLParameters r33 = r22.getSSLParameters();
        Platform.f14741a.getClass();
        Object[] r43 = Platform.Companion.a(r42).toArray(new String[0]);
        if (r43 == null) goto L7;
        f.l(r33, (String[]) r43);
        r22.setSSLParameters(r33);
        return;
    L7:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
    }

    @Override // okhttp3.internal.platform.Platform
    public final String f(SSLSocket r32) {
        String r33 = f.d(r32);     // Catch: UnsupportedOperationException -> L11
        if (r33 != null) goto L6;
        boolean r12 = true;
    L7:
        if (r12 == false) goto L10;
        return null;
    L10:
        return r33;
    L6:
        r12 = r33.equals("");     // Catch: UnsupportedOperationException -> L11
    L15:
        return null;
    }
}
