package okhttp3.internal.platform.android;

import K5.a;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.l;
import okhttp3.internal.platform.AndroidPlatform;
import okhttp3.internal.platform.Platform;

/* loaded from: classes.dex */
public class AndroidSocketAdapter implements SocketAdapter {

    /* renamed from: f, reason: collision with root package name */
    public static final Companion f14752f = null;
    public static final AndroidSocketAdapter$Companion$factory$1 g = null;

    /* renamed from: a, reason: collision with root package name */
    public final Class f14753a;

    /* renamed from: b, reason: collision with root package name */
    public final Method f14754b;

    /* renamed from: c, reason: collision with root package name */
    public final Method f14755c;

    /* renamed from: d, reason: collision with root package name */
    public final Method f14756d;

    /* renamed from: e, reason: collision with root package name */
    public final Method f14757e;

    public static final class Companion {
        public /* synthetic */ Companion(int r12) {
            this();
        }

        private Companion() {
        }
    }

    static {
        f14752f = new Companion(0);
        g = new AndroidSocketAdapter$Companion$factory$1();
    }

    public AndroidSocketAdapter(Class r52) {
        this.f14753a = r52;
        Method r12 = r52.getDeclaredMethod("setUseSessionTickets", new Class[]{Boolean.TYPE});
        l.f(r12, "sslSocketClass.getDeclar…:class.javaPrimitiveType)");
        this.f14754b = r12;
        this.f14755c = r52.getMethod("setHostname", new Class[]{String.class});
        this.f14756d = r52.getMethod("getAlpnSelectedProtocol", new Class[0]);
        this.f14757e = r52.getMethod("setAlpnProtocols", new Class[]{byte[].class});
    }

    @Override // okhttp3.internal.platform.android.SocketAdapter
    public final boolean a(SSLSocket r22) {
        return this.f14753a.isInstance(r22);
    }

    @Override // okhttp3.internal.platform.android.SocketAdapter
    public final String b(SSLSocket r42) {
        if (this.f14753a.isInstance(r42) == true) goto L23;
        return null;
    L23:
        byte[] r43 = (byte[]) this.f14756d.invoke(r42, new Object[0]);     // Catch: InvocationTargetException -> L10 IllegalAccessException -> L12
        if (r43 == null) goto L18;
    L25:
        return new String(r43, a.f3495a);
    L18:
        return null;
    L12:
        e = move-exception;
        throw new AssertionError(e);
    L10:
        e = move-exception;
        Throwable r02 = e.getCause();
        if ((r02 instanceof NullPointerException) == false) goto L20;
        if (l.c(((NullPointerException) r02).getMessage(), "ssl == null") == false) goto L20;
        return null;
    L20:
        throw new AssertionError(e);
    }

    @Override // okhttp3.internal.platform.android.SocketAdapter
    public final boolean c() {
        AndroidPlatform.f14716f.getClass();
        return AndroidPlatform.g;
    }

    @Override // okhttp3.internal.platform.android.SocketAdapter
    public final void d(SSLSocket r6, String r7, List r8) {
        l.g(r8, "protocols");
        if (this.f14753a.isInstance(r6) == true) goto L18;
        return;
    L18:
        this.f14754b.invoke(r6, new Object[]{Boolean.TRUE});     // Catch: InvocationTargetException -> L7 IllegalAccessException -> L9
        if (r7 == null) goto L11;
        this.f14755c.invoke(r6, new Object[]{r7});     // Catch: InvocationTargetException -> L7 IllegalAccessException -> L9
    L11:
        Method r72 = this.f14757e;     // Catch: InvocationTargetException -> L7 IllegalAccessException -> L9
        Platform.f14741a.getClass();     // Catch: InvocationTargetException -> L7 IllegalAccessException -> L9
        r72.invoke(r6, new Object[]{Platform.Companion.b(r8)});     // Catch: InvocationTargetException -> L7 IllegalAccessException -> L9
    L20:
        return;
    L9:
        e = move-exception;
        throw new AssertionError(e);
    L7:
        e = move-exception;
        throw new AssertionError(e);
    }
}
