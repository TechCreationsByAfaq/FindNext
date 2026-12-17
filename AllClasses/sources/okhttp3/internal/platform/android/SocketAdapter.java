package okhttp3.internal.platform.android;

import java.util.List;
import javax.net.ssl.SSLSocket;

/* loaded from: classes.dex */
public interface SocketAdapter {

    public static final class DefaultImpls {
    }

    boolean a(SSLSocket r12);

    String b(SSLSocket r12);

    boolean c();

    void d(SSLSocket r12, String r22, List r32);
}
