package f5;

import B.O;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;

/* loaded from: classes.dex */
public final class p extends q {

    /* renamed from: d, reason: collision with root package name */
    public static final O f12085d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final O f12086e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final O f12087f = null;
    public static final O g = null;

    /* renamed from: h, reason: collision with root package name */
    public static final O f12088h = null;

    /* renamed from: i, reason: collision with root package name */
    public static final O f12089i = null;
    public static final Method j = null;

    /* renamed from: k, reason: collision with root package name */
    public static final Method f12090k = null;

    /* renamed from: l, reason: collision with root package name */
    public static final Method f12091l = null;

    /* renamed from: m, reason: collision with root package name */
    public static final Method f12092m = null;

    /* renamed from: n, reason: collision with root package name */
    public static final Method f12093n = null;

    /* renamed from: o, reason: collision with root package name */
    public static final Method f12094o = null;

    /* renamed from: p, reason: collision with root package name */
    public static final Constructor f12095p = null;

    static {
        Logger r42 = q.f12096b;
        Class<?> r6 = Boolean.TYPE;
        Object r10 = null;
        int r12 = 24;
        f12085d = new O(r10, "setUseSessionTickets", new Class[]{r6}, r12);
        f12086e = new O(r10, "setHostname", new Class[]{String.class}, r12);
        Class<byte[]> r14 = byte[].class;
        f12087f = new O(r14, "getAlpnSelectedProtocol", new Class[0], r12);
        g = new O(r10, "setAlpnProtocols", new Class[]{byte[].class}, r12);
        f12088h = new O(r14, "getNpnSelectedProtocol", new Class[0], r12);
        f12089i = new O(r10, "setNpnProtocols", new Class[]{byte[].class}, r12);
        Method r52 = SSLParameters.class.getMethod("setApplicationProtocols", new Class[]{String[].class});     // Catch: NoSuchMethodException -> L28 ClassNotFoundException -> L30
    L62:
        Method r122 = SSLParameters.class.getMethod("getApplicationProtocols", new Class[0]);     // Catch: NoSuchMethodException -> L24 ClassNotFoundException -> L26
        Method r13 = SSLSocket.class.getMethod("getApplicationProtocol", new Class[0]);     // Catch: NoSuchMethodException -> L18 ClassNotFoundException -> L21
        Class<?> r142 = Class.forName("android.net.ssl.SSLSockets");     // Catch: NoSuchMethodException -> L14 ClassNotFoundException -> L16
        Method r102 = r142.getMethod("isSupportedSocket", new Class[]{SSLSocket.class});     // Catch: NoSuchMethodException -> L14 ClassNotFoundException -> L16
    L58:
        Method r02 = r142.getMethod("setUseSessionTickets", new Class[]{SSLSocket.class, r6});     // Catch: NoSuchMethodException -> L10 ClassNotFoundException -> L12
    L35:
        f12091l = r52;
        f12092m = r122;
        f12093n = r13;
        j = r102;
        f12090k = r02;
        Method r22 = SSLParameters.class.getMethod("setServerNames", new Class[]{List.class});     // Catch: NoSuchMethodException -> L43 ClassNotFoundException -> L45
        Constructor<?> r103 = Class.forName("javax.net.ssl.SNIHostName").getConstructor(new Class[]{String.class});     // Catch: NoSuchMethodException -> L39 ClassNotFoundException -> L41
    L50:
        f12094o = r22;
        f12095p = r103;
        return;
    L41:
        e = e;
    L49:
        r42.log(Level.FINER, "Failed to find Android 7.0+ APIs", e);
    L48:
        r103 = null;
    L39:
        e = e;
    L47:
        r42.log(Level.FINER, "Failed to find Android 7.0+ APIs", e);
        goto L48
    L45:
        e = e;
        r22 = null;
    L43:
        e = e;
        r22 = null;
        goto L47
    L12:
        e = e;
    L34:
        r42.log(Level.FINER, "Failed to find Android 10.0+ APIs", e);
    L33:
        r02 = null;
    L10:
        e = e;
    L32:
        r42.log(Level.FINER, "Failed to find Android 10.0+ APIs", e);
    L16:
        e = e;
        r102 = null;
    L14:
        e = e;
        r102 = null;
        goto L32
    L21:
        e = e;
        r102 = null;
    L23:
        r13 = null;
    L18:
        e = e;
        r102 = null;
    L20:
        r13 = null;
        goto L32
    L26:
        e = e;
    L27:
        r102 = null;
        r122 = null;
    L24:
        e = e;
    L25:
        r102 = null;
        r122 = null;
    L30:
        e = e;
        r52 = null;
    L28:
        e = e;
        r52 = null;
        goto L25
    }

    @Override // f5.q
    public final void a(SSLSocket r9, String r10, List r11) {
        ArrayList r22 = new ArrayList();
        Iterator r32 = r11.iterator();
    L4:
        if (r32.hasNext() == false) goto L6;
        r22.add(((g5.l) r32.next()).f12194a);
        goto L4
    L6:
        String[] r23 = (String[]) r22.toArray(new String[0]);
        SSLParameters r33 = r9.getSSLParameters();
        if (r10 != null) goto L62;
    L28:
        Method r102 = f12093n;     // Catch: InstantiationException -> L15 InvocationTargetException -> L17 IllegalAccessException -> L19
        if (r102 != null) goto L60;
    L37:
        boolean r103 = false;
    L38:
        r9.setSSLParameters(r33);     // Catch: InstantiationException -> L15 InvocationTargetException -> L17 IllegalAccessException -> L19
        if (r103 == false) goto L45;
        Method r104 = f12092m;     // Catch: InstantiationException -> L15 InvocationTargetException -> L17 IllegalAccessException -> L19
        if (r104 == null) goto L45;
        if (Arrays.equals(r23, (String[]) r104.invoke(r9.getSSLParameters(), new Object[0])) == false) goto L45;
        return;
    L45:
        Object[] r112 = {g5.k.b(r11)};
        g5.k r105 = this.f12098a;
        if (r105.e() != 1) goto L49;
        g.C(r9, r112);
    L49:
        if (r105.e() == 3) goto L53;
        f12089i.C(r9, r112);
        return;
    L53:
        throw new RuntimeException("We can not do TLS handshake on this Android version, please install the Google Play Services Dynamic Security Provider to use TLS");
    L60:
        r102.invoke(r9, new Object[0]);     // Catch: InstantiationException -> L15 IllegalAccessException -> L19 InvocationTargetException -> L32
        f12091l.invoke(r33, new Object[]{r23});     // Catch: InstantiationException -> L15 IllegalAccessException -> L19 InvocationTargetException -> L32
        r103 = true;
    L32:
        e = move-exception;
        if ((e.getTargetException() instanceof UnsupportedOperationException) == false) goto L36;
        q.f12096b.log(Level.FINER, "setApplicationProtocol unsupported, will try old methods");     // Catch: InstantiationException -> L15 InvocationTargetException -> L17 IllegalAccessException -> L19
        goto L37
    L36:
        throw e;     // Catch: InstantiationException -> L15 InvocationTargetException -> L17 IllegalAccessException -> L19
    L62:
    L17:
        e = move-exception;
        throw new RuntimeException(e);
    L19:
        e = move-exception;
        throw new RuntimeException(e);
    L15:
        e = move-exception;
        throw new RuntimeException(e);
    L9:
        if (q.c(r10) == false) goto L28;
        Method r42 = j;     // Catch: InstantiationException -> L15 InvocationTargetException -> L17 IllegalAccessException -> L19
        if (r42 != null) goto L13;
    L21:
        f12085d.B(r9, new Object[]{Boolean.TRUE});     // Catch: InstantiationException -> L15 InvocationTargetException -> L17 IllegalAccessException -> L19
    L22:
        Method r43 = f12094o;     // Catch: InstantiationException -> L15 InvocationTargetException -> L17 IllegalAccessException -> L19
        if (r43 == null) goto L27;
        Constructor r52 = f12095p;     // Catch: InstantiationException -> L15 InvocationTargetException -> L17 IllegalAccessException -> L19
        if (r52 == null) goto L27;
        r43.invoke(r33, new Object[]{Collections.singletonList(r52.newInstance(new Object[]{r10}))});     // Catch: InstantiationException -> L15 InvocationTargetException -> L17 IllegalAccessException -> L19
    L27:
        f12086e.B(r9, new Object[]{r10});     // Catch: InstantiationException -> L15 InvocationTargetException -> L17 IllegalAccessException -> L19
        goto L28
    L13:
        if (((Boolean) r42.invoke(null, new Object[]{r9})).booleanValue() == false) goto L21;
        f12090k.invoke(null, new Object[]{r9, Boolean.TRUE});     // Catch: InstantiationException -> L15 InvocationTargetException -> L17 IllegalAccessException -> L19
        goto L22
    }

    @Override // f5.q
    public final String b(SSLSocket r7) {
        Logger r02 = q.f12096b;
        Method r22 = f12093n;
        if (r22 != null) goto L39;
    L17:
        g5.k r23 = this.f12098a;
        if (r23.e() != 1) goto L26;
        byte[] r32 = (byte[]) f12087f.C(r7, new Object[0]);     // Catch: Exception -> L23
        if (r32 == null) goto L26;
        return new String(r32, g5.n.f12203b);
    L23:
        e = move-exception;
        r02.log(Level.FINE, "Failed calling getAlpnSelectedProtocol()", e);
    L26:
        if (r23.e() == 3) goto L41;
        byte[] r72 = (byte[]) f12088h.C(r7, new Object[0]);     // Catch: Exception -> L31
        if (r72 == null) goto L42;
        return new String(r72, g5.n.f12203b);
    L42:
        return null;
    L31:
        e = move-exception;
        r02.log(Level.FINE, "Failed calling getNpnSelectedProtocol()", e);
        return null;
    L41:
        return null;
    L39:
        return (String) r22.invoke(r7, new Object[0]);
    L8:
        e = move-exception;
        throw new RuntimeException(e);
    L6:
        e = move-exception;
        if ((e.getTargetException() instanceof UnsupportedOperationException) == false) goto L14;
        r02.log(Level.FINER, "Socket unsupported for getApplicationProtocol, will try old methods");
        goto L17
    L14:
        throw new RuntimeException(e);
    }

    @Override // f5.q
    public final String d(SSLSocket r22, String r32, List r42) {
        String r02 = b(r22);
        if (r02 == null) goto L5;
        return r02;
    L5:
        return super.d(r22, r32, r42);
    }
}
