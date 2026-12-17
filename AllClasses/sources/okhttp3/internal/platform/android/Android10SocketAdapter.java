package okhttp3.internal.platform.android;

import X5.a;
import android.os.Build;
import java.io.IOException;
import java.util.List;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.l;
import o0.f;
import okhttp3.internal.platform.Platform;

/* loaded from: classes.dex */
public final class Android10SocketAdapter implements SocketAdapter {

    /* renamed from: a, reason: collision with root package name */
    public static final Companion f14744a = null;

    public static final class Companion {
        public /* synthetic */ Companion(int r12) {
            this();
        }

        private Companion() {
        }
    }

    static {
        f14744a = new Companion(0);
    }

    public Android10SocketAdapter() {
    }

    @Override // okhttp3.internal.platform.android.SocketAdapter
    public final boolean a(SSLSocket r12) {
        return a.j(r12);
    }

    @Override // okhttp3.internal.platform.android.SocketAdapter
    public final String b(SSLSocket r22) {
        String r23 = f.d(r22);
        if (r23 != null) goto L5;
        boolean r02 = true;
    L6:
        if (r02 == false) goto L9;
        return null;
    L9:
        return r23;
    L5:
        r02 = r23.equals("");
        goto L6
    }

    @Override // okhttp3.internal.platform.android.SocketAdapter
    public final boolean c() {
        f14744a.getClass();
        Platform.f14741a.getClass();
        if ("Dalvik".equals(System.getProperty("java.vm.name")) == true) goto L5;
    L7:
        return false;
    L5:
        if (Build.VERSION.SDK_INT < 29) goto L7;
        return true;
    }

    @Override // okhttp3.internal.platform.android.SocketAdapter
    public final void d(SSLSocket r22, String r32, List r42) {
        l.g(r42, "protocols");
        a.h(r22);     // Catch: IllegalArgumentException -> L7
        SSLParameters r33 = r22.getSSLParameters();     // Catch: IllegalArgumentException -> L7
        Platform.f14741a.getClass();     // Catch: IllegalArgumentException -> L7
        Object[] r43 = Platform.Companion.a(r42).toArray(new String[0]);     // Catch: IllegalArgumentException -> L7
        if (r43 == null) goto L10;
        f.l(r33, (String[]) r43);     // Catch: IllegalArgumentException -> L7
        r22.setSSLParameters(r33);     // Catch: IllegalArgumentException -> L7
        return;
    L10:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");     // Catch: IllegalArgumentException -> L7
    L7:
        e = move-exception;
        throw new IOException("Android internal error", e);
    }
}
