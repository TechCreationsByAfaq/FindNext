package okhttp3.internal.platform.android;

import java.util.List;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.l;
import okhttp3.internal.platform.ConscryptPlatform;
import okhttp3.internal.platform.Platform;
import org.conscrypt.Conscrypt;

/* loaded from: classes.dex */
public final class ConscryptSocketAdapter implements SocketAdapter {

    /* renamed from: a, reason: collision with root package name */
    public static final Companion f14764a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final ConscryptSocketAdapter$Companion$factory$1 f14765b = null;

    public static final class Companion {
        public /* synthetic */ Companion(int r12) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [okhttp3.internal.platform.android.ConscryptSocketAdapter$Companion$factory$1] */
    static {
        f14764a = new Companion(0);
        f14765b = new ConscryptSocketAdapter$Companion$factory$1();
    }

    public ConscryptSocketAdapter() {
    }

    @Override // okhttp3.internal.platform.android.SocketAdapter
    public final boolean a(SSLSocket r12) {
        return Conscrypt.isConscrypt(r12);
    }

    @Override // okhttp3.internal.platform.android.SocketAdapter
    public final String b(SSLSocket r22) {
        if (a(r22) == true) goto L7;
        return null;
    L7:
        return Conscrypt.getApplicationProtocol(r22);
    }

    @Override // okhttp3.internal.platform.android.SocketAdapter
    public final boolean c() {
        ConscryptPlatform.f14724e.getClass();
        return ConscryptPlatform.f14725f;
    }

    @Override // okhttp3.internal.platform.android.SocketAdapter
    public final void d(SSLSocket r12, String r22, List r32) {
        l.g(r32, "protocols");
        if (a(r12) == false) goto L9;
        Conscrypt.setUseSessionTickets(r12, true);
        Platform.f14741a.getClass();
        Object[] r23 = Platform.Companion.a(r32).toArray(new String[0]);
        if (r23 == null) goto L8;
        Conscrypt.setApplicationProtocols(r12, (String[]) r23);
        return;
    L8:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
    }
}
