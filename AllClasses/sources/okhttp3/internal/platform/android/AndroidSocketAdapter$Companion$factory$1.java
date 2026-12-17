package okhttp3.internal.platform.android;

import K5.m;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.l;
import okhttp3.internal.platform.android.AndroidSocketAdapter;
import okhttp3.internal.platform.android.DeferredSocketAdapter;

/* loaded from: classes.dex */
public final class AndroidSocketAdapter$Companion$factory$1 implements DeferredSocketAdapter.Factory {
    @Override // okhttp3.internal.platform.android.DeferredSocketAdapter.Factory
    public final boolean a(SSLSocket r32) {
        return m.i0(r32.getClass().getName(), l.k(".", "com.google.android.gms.org.conscrypt"), false);
    }

    @Override // okhttp3.internal.platform.android.DeferredSocketAdapter.Factory
    public final SocketAdapter b(SSLSocket r42) {
        AndroidSocketAdapter.Companion r02 = AndroidSocketAdapter.f14752f;
        Class<?> r43 = r42.getClass();
        r02.getClass();
        Class<?> r03 = r43;
    L4:
        if (r03.getSimpleName().equals("OpenSSLSocketImpl") == true) goto L11;
        r03 = r03.getSuperclass();
        if (r03 != null) goto L4;
        throw new AssertionError(l.k(r43, "No OpenSSLSocketImpl superclass of socket of type "));
    L11:
        return new AndroidSocketAdapter(r03);
    }
}
