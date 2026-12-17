package g5;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.security.Provider;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import javax.net.ssl.SSLSocket;

/* loaded from: classes.dex */
public final class i extends k {

    /* renamed from: e, reason: collision with root package name */
    public final Method f12178e;

    /* renamed from: f, reason: collision with root package name */
    public final Method f12179f;
    public final Method g;

    /* renamed from: h, reason: collision with root package name */
    public final Class f12180h;

    /* renamed from: i, reason: collision with root package name */
    public final Class f12181i;

    public i(Method r12, Method r22, Method r32, Class r42, Class r52, Provider r6) {
        super(r6);
        this.f12178e = r12;
        this.f12179f = r22;
        this.g = r32;
        this.f12180h = r42;
        this.f12181i = r52;
    }

    @Override // g5.k
    public final void a(SSLSocket r42) {
        this.g.invoke(null, new Object[]{r42});     // Catch: InvocationTargetException -> L4 IllegalAccessException -> L7
        goto L8
    L11:
        return;
    L4:
        e = move-exception;
        k.f12185b.log(Level.FINE, "Failed to remove SSLSocket from Jetty ALPN", e);
        return;
    L8:
        throw new AssertionError();
    }

    @Override // g5.k
    public final void c(SSLSocket r8, String r9, List r10) {
        ArrayList r12 = new ArrayList(r10.size());
        int r22 = r10.size();
        int r42 = 0;
    L3:
        if (r42 >= r22) goto L19;
        l r52 = (l) r10.get(r42);
        if (r52 == l.f12189b) goto L8;
        r12.add(r52.f12194a);
    L8:
        r42 = r42 + 1;
        goto L3
    L19:
        this.f12178e.invoke(null, new Object[]{r8, Proxy.newProxyInstance(k.class.getClassLoader(), new Class[]{this.f12180h, this.f12181i}, new j(r12))});     // Catch: IllegalAccessException -> L11 InvocationTargetException -> L13
        return;
    L11:
        e = move-exception;
        throw new AssertionError(e);
    L13:
        e = move-exception;
        throw new AssertionError(e);
    }

    @Override // g5.k
    public final String d(SSLSocket r42) {
        j r02 = (j) Proxy.getInvocationHandler(this.f12179f.invoke(null, new Object[]{r42}));     // Catch: IllegalAccessException -> L12 InvocationTargetException -> L14
        boolean r12 = r02.f12183b;     // Catch: IllegalAccessException -> L12 InvocationTargetException -> L14
        if (r12 == false) goto L5;
    L8:
        if (r12 == false) goto L11;
        return null;
    L11:
        return r02.f12184c;
    L5:
        if (r02.f12184c != null) goto L8;
        k.f12185b.log(Level.INFO, "ALPN callback dropped: SPDY and HTTP/2 are disabled. Is alpn-boot on the boot class path?");     // Catch: IllegalAccessException -> L12 InvocationTargetException -> L14
        return null;
    L13:
        throw new AssertionError();
    L15:
        throw new AssertionError();
    }

    @Override // g5.k
    public final int e() {
        return 1;
    }
}
