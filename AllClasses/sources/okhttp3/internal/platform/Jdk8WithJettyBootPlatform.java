package okhttp3.internal.platform;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.l;
import okhttp3.internal.platform.Platform;

/* loaded from: classes.dex */
public final class Jdk8WithJettyBootPlatform extends Platform {

    /* renamed from: i, reason: collision with root package name */
    public static final Companion f14728i = null;

    /* renamed from: d, reason: collision with root package name */
    public final Method f14729d;

    /* renamed from: e, reason: collision with root package name */
    public final Method f14730e;

    /* renamed from: f, reason: collision with root package name */
    public final Method f14731f;
    public final Class g;

    /* renamed from: h, reason: collision with root package name */
    public final Class f14732h;

    public static final class AlpnProvider implements InvocationHandler {

        /* renamed from: a, reason: collision with root package name */
        public final ArrayList f14733a;

        /* renamed from: b, reason: collision with root package name */
        public boolean f14734b;

        /* renamed from: c, reason: collision with root package name */
        public String f14735c;

        public AlpnProvider(ArrayList r12) {
            this.f14733a = r12;
        }

        @Override // java.lang.reflect.InvocationHandler
        public final Object invoke(Object r8, Method r9, Object[] r10) {
            l.g(r8, "proxy");
            l.g(r9, "method");
            if (r10 != null) goto L5;
            r10 = new Object[0];
        L5:
            String r02 = r9.getName();
            Class<?> r12 = r9.getReturnType();
            if (l.c(r02, "supports") == false) goto L12;
            if (l.c(Boolean.TYPE, r12) == false) goto L12;
            return Boolean.TRUE;
        L12:
            if (l.c(r02, "unsupported") == true) goto L14;
        L17:
            boolean r22 = l.c(r02, "protocols");
            ArrayList r52 = this.f14733a;
            if (r22 == false) goto L23;
            if (r10.length != 0) goto L23;
            return r52;
        L23:
            if (l.c(r02, "selectProtocol") == true) goto L27;
            if (l.c(r02, "select") == true) goto L27;
        L52:
            if (l.c(r02, "protocolSelected") == true) goto L56;
            if (l.c(r02, "selected") == true) goto L56;
        L64:
            return r9.invoke(this, Arrays.copyOf(r10, r10.length));
        L56:
            if (r10.length != 1) goto L64;
            Object r82 = r10[0];
            if (r82 == null) goto L62;
            this.f14735c = (String) r82;
            return null;
        L62:
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        L27:
            if (String.class.equals(r12) == false) goto L52;
            if (r10.length != 1) goto L52;
            Object r13 = r10[0];
            if ((r13 instanceof List) == false) goto L52;
            if (r13 == null) goto L50;
            List r14 = (List) r13;
            int r92 = r14.size();
            if (r92 < 0) goto L47;
            int r102 = 0;
        L36:
            int r03 = r102 + 1;
            Object r23 = r14.get(r102);
            if (r23 == null) goto L46;
            String r24 = (String) r23;
            if (r52.contains(r24) == true) goto L40;
            if (r102 == r92) goto L47;
            r102 = r03;
            goto L36
        L40:
            this.f14735c = r24;
            return r24;
        L46:
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        L47:
            String r83 = (String) r52.get(0);
            this.f14735c = r83;
            return r83;
        L50:
            throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<*>");
        L14:
            if (l.c(Void.TYPE, r12) == false) goto L17;
            this.f14734b = true;
            return null;
        }
    }

    public static final class Companion {
        public /* synthetic */ Companion(int r12) {
            this();
        }

        private Companion() {
        }
    }

    static {
        f14728i = new Companion(0);
    }

    public Jdk8WithJettyBootPlatform(Method r12, Method r22, Method r32, Class r42, Class r52) {
        this.f14729d = r12;
        this.f14730e = r22;
        this.f14731f = r32;
        this.g = r42;
        this.f14732h = r52;
    }

    @Override // okhttp3.internal.platform.Platform
    public final void a(SSLSocket r52) {
        this.f14731f.invoke(null, new Object[]{r52});     // Catch: InvocationTargetException -> L5 IllegalAccessException -> L7
        return;
    L7:
        e = move-exception;
        throw new AssertionError("failed to remove ALPN", e);
    L5:
        e = move-exception;
        throw new AssertionError("failed to remove ALPN", e);
    }

    @Override // okhttp3.internal.platform.Platform
    public final void d(SSLSocket r8, String r9, List r10) {
        l.g(r10, "protocols");
        Platform.f14741a.getClass();
        ArrayList r102 = Platform.Companion.a(r10);
        Object r103 = Proxy.newProxyInstance(Platform.class.getClassLoader(), new Class[]{this.g, this.f14732h}, new AlpnProvider(r102));     // Catch: IllegalAccessException -> L5 InvocationTargetException -> L7
        this.f14729d.invoke(null, new Object[]{r8, r103});     // Catch: IllegalAccessException -> L5 InvocationTargetException -> L7
        return;
    L5:
        e = move-exception;
        throw new AssertionError("failed to set ALPN", e);
    L7:
        e = move-exception;
        throw new AssertionError("failed to set ALPN", e);
    }

    @Override // okhttp3.internal.platform.Platform
    public final String f(SSLSocket r52) {
        InvocationHandler r12 = Proxy.getInvocationHandler(this.f14730e.invoke(null, new Object[]{r52}));     // Catch: IllegalAccessException -> L11 InvocationTargetException -> L13
        if (r12 == null) goto L20;
        AlpnProvider r13 = (AlpnProvider) r12;     // Catch: IllegalAccessException -> L11 InvocationTargetException -> L13
        boolean r22 = r13.f14734b;     // Catch: IllegalAccessException -> L11 InvocationTargetException -> L13
        if (r22 == false) goto L8;
    L15:
        if (r22 == false) goto L18;
        return null;
    L18:
        return r13.f14735c;
    L8:
        if (r13.f14735c != null) goto L15;
        Platform.i("ALPN callback dropped: HTTP/2 is disabled. Is alpn-boot on the boot class path?", 4, null);     // Catch: IllegalAccessException -> L11 InvocationTargetException -> L13
        return null;
    L20:
        throw new NullPointerException("null cannot be cast to non-null type okhttp3.internal.platform.Jdk8WithJettyBootPlatform.AlpnProvider");     // Catch: IllegalAccessException -> L11 InvocationTargetException -> L13
    L11:
        e = move-exception;
        throw new AssertionError("failed to get ALPN selected protocol", e);
    L13:
        e = move-exception;
        throw new AssertionError("failed to get ALPN selected protocol", e);
    }
}
