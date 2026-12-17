package g5;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.Provider;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;

/* loaded from: classes.dex */
public final class h extends k {

    /* renamed from: e, reason: collision with root package name */
    public final Method f12176e;

    /* renamed from: f, reason: collision with root package name */
    public final Method f12177f;

    public h(Provider r12, Method r22, Method r32) {
        super(r12);
        this.f12176e = r22;
        this.f12177f = r32;
    }

    @Override // g5.k
    public final void c(SSLSocket r42, String r52, List r6) {
        SSLParameters r53 = r42.getSSLParameters();
        ArrayList r02 = new ArrayList(r6.size());
        Iterator r62 = r6.iterator();
    L4:
        if (r62.hasNext() == false) goto L20;
        l r12 = (l) r62.next();
        if (r12 == l.f12189b) goto L4;
        r02.add(r12.f12194a);
        goto L4
    L20:
        this.f12176e.invoke(r53, new Object[]{r02.toArray(new String[r02.size()])});     // Catch: InvocationTargetException -> L12 IllegalAccessException -> L14
        r42.setSSLParameters(r53);
        return;
    L14:
        e = move-exception;
        throw new RuntimeException(e);
    L12:
        e = move-exception;
        throw new RuntimeException(e);
    }

    @Override // g5.k
    public final String d(SSLSocket r32) {
        return (String) this.f12177f.invoke(r32, new Object[0]);
    L6:
        e = move-exception;
        throw new RuntimeException(e);
    L4:
        e = move-exception;
        throw new RuntimeException(e);
    }

    @Override // g5.k
    public final int e() {
        return 1;
    }
}
