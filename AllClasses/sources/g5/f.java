package g5;

import java.security.PrivilegedExceptionAction;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;

/* loaded from: classes.dex */
public final class f implements PrivilegedExceptionAction {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12171a;

    public /* synthetic */ f(int r12) {
        this.f12171a = r12;
    }

    @Override // java.security.PrivilegedExceptionAction
    public final Object run() {
        switch(this.f12171a) {
            case 0: goto L9;
            case 1: goto L7;
            default: goto L5;
        };
    L5:
        return SSLSocket.class.getMethod("getApplicationProtocol", new Class[0]);
    L7:
        return SSLParameters.class.getMethod("setApplicationProtocols", new Class[]{String[].class});
    L9:
        return SSLEngine.class.getMethod("getApplicationProtocol", new Class[0]);
    }
}
