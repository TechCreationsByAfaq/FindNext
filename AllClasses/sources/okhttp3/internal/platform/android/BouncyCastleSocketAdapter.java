package okhttp3.internal.platform.android;

import java.util.List;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.l;
import okhttp3.internal.platform.BouncyCastlePlatform;
import okhttp3.internal.platform.Platform;
import org.bouncycastle.jsse.BCSSLParameters;
import org.bouncycastle.jsse.BCSSLSocket;

/* loaded from: classes.dex */
public final class BouncyCastleSocketAdapter implements SocketAdapter {

    /* renamed from: a, reason: collision with root package name */
    public static final Companion f14758a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final BouncyCastleSocketAdapter$Companion$factory$1 f14759b = null;

    public static final class Companion {
        public /* synthetic */ Companion(int r12) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [okhttp3.internal.platform.android.BouncyCastleSocketAdapter$Companion$factory$1] */
    static {
        f14758a = new Companion(0);
        f14759b = new BouncyCastleSocketAdapter$Companion$factory$1();
    }

    public BouncyCastleSocketAdapter() {
    }

    @Override // okhttp3.internal.platform.android.SocketAdapter
    public final boolean a(SSLSocket r12) {
        return false;
    }

    @Override // okhttp3.internal.platform.android.SocketAdapter
    public final String b(SSLSocket r22) {
        String r23 = ((BCSSLSocket) r22).getApplicationProtocol();
        if (r23 != null) goto L5;
        boolean r02 = true;
    L6:
        if (r02 == false) goto L9;
        return null;
    L9:
        return r23;
    L5:
        r02 = l.c(r23, "");
        goto L6
    }

    @Override // okhttp3.internal.platform.android.SocketAdapter
    public final boolean c() {
        BouncyCastlePlatform.f14721e.getClass();
        return BouncyCastlePlatform.f14722f;
    }

    @Override // okhttp3.internal.platform.android.SocketAdapter
    public final void d(SSLSocket r22, String r32, List r42) {
        l.g(r42, "protocols");
        if (a(r22) == false) goto L9;
        BCSSLSocket r23 = (BCSSLSocket) r22;
        BCSSLParameters r33 = r23.getParameters();
        Platform.f14741a.getClass();
        Object[] r43 = Platform.Companion.a(r42).toArray(new String[0]);
        if (r43 == null) goto L8;
        r33.setApplicationProtocols((String[]) r43);
        r23.setParameters(r33);
        return;
    L8:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
    }
}
