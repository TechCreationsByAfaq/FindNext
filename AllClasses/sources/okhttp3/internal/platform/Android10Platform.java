package okhttp3.internal.platform;

import android.net.http.X509TrustManagerExtensions;
import android.os.Build;
import android.security.NetworkSecurityPolicy;
import i.AbstractC1162k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.l;
import okhttp3.internal.platform.android.Android10SocketAdapter;
import okhttp3.internal.platform.android.AndroidCertificateChainCleaner;
import okhttp3.internal.platform.android.AndroidSocketAdapter;
import okhttp3.internal.platform.android.BouncyCastleSocketAdapter;
import okhttp3.internal.platform.android.ConscryptSocketAdapter;
import okhttp3.internal.platform.android.DeferredSocketAdapter;
import okhttp3.internal.platform.android.SocketAdapter;
import okhttp3.internal.tls.BasicCertificateChainCleaner;
import okhttp3.internal.tls.CertificateChainCleaner;
import p5.AbstractC1544j;

/* loaded from: classes.dex */
public final class Android10Platform extends Platform {

    /* renamed from: e, reason: collision with root package name */
    public static final Companion f14713e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final boolean f14714f = false;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f14715d;

    public static final class Companion {
        public /* synthetic */ Companion(int r12) {
            this();
        }

        private Companion() {
        }
    }

    static {
        boolean r12 = false;
        r12 = false;
        f14713e = new Companion(r12 ? 1 : 0);
        Platform.f14741a.getClass();
        if ("Dalvik".equals(System.getProperty("java.vm.name")) == true) goto L5;
    L7:
        f14714f = r12;
        return;
    L5:
        if (Build.VERSION.SDK_INT < 29) goto L7;
        r12 = true;
        goto L7
    }

    public Android10Platform() {
        Android10SocketAdapter.f14744a.getClass();
        Platform.f14741a.getClass();
        if ("Dalvik".equals(System.getProperty("java.vm.name")) == true) goto L5;
    L7:
        Android10SocketAdapter r02 = null;
    L8:
        AndroidSocketAdapter.f14752f.getClass();
        DeferredSocketAdapter r12 = new DeferredSocketAdapter(AndroidSocketAdapter.g);
        ConscryptSocketAdapter.f14764a.getClass();
        DeferredSocketAdapter r22 = new DeferredSocketAdapter(ConscryptSocketAdapter.f14765b);
        BouncyCastleSocketAdapter.f14758a.getClass();
        ArrayList r03 = AbstractC1544j.f0(new SocketAdapter[]{r02, r12, r22, new DeferredSocketAdapter(BouncyCastleSocketAdapter.f14759b)});
        ArrayList r13 = new ArrayList();
        Iterator r04 = r03.iterator();
    L10:
        if (r04.hasNext() == false) goto L14;
        Object r23 = r04.next();
        if (((SocketAdapter) r23).c() == false) goto L10;
        r13.add(r23);
        goto L10
    L14:
        this.f14715d = r13;
        return;
    L5:
        if (Build.VERSION.SDK_INT < 29) goto L7;
        r02 = new Android10SocketAdapter();
        goto L8
    }

    @Override // okhttp3.internal.platform.Platform
    public final CertificateChainCleaner b(X509TrustManager r32) {
        AndroidCertificateChainCleaner.f14745d.getClass();
        AndroidCertificateChainCleaner r02 = null;
        X509TrustManagerExtensions r12 = new X509TrustManagerExtensions(r32);     // Catch: IllegalArgumentException -> L5
    L6:
        if (r12 == null) goto L8;
        r02 = new AndroidCertificateChainCleaner(r32, r12);
    L8:
        if (r02 == null) goto L10;
        return r02;
    L10:
        return new BasicCertificateChainCleaner(c(r32));
    L5:
        r12 = null;
        goto L6
    }

    @Override // okhttp3.internal.platform.Platform
    public final void d(SSLSocket r42, String r52, List r6) {
        l.g(r6, "protocols");
        Iterator r02 = this.f14715d.iterator();
    L4:
        if (r02.hasNext() == false) goto L8;
        Object r12 = r02.next();
        if (((SocketAdapter) r12).a(r42) == false) goto L4;
    L9:
        SocketAdapter r13 = (SocketAdapter) r12;
        if (r13 == null) goto L17;
        r13.d(r42, r52, r6);
        return;
    L17:
        return;
    L8:
        r12 = null;
        goto L9
    }

    @Override // okhttp3.internal.platform.Platform
    public final String f(SSLSocket r52) {
        Iterator r02 = this.f14715d.iterator();
    L4:
        if (r02.hasNext() == false) goto L8;
        Object r12 = r02.next();
        if (((SocketAdapter) r12).a(r52) == false) goto L4;
    L9:
        SocketAdapter r13 = (SocketAdapter) r12;
        if (r13 != null) goto L13;
        return null;
    L13:
        return r13.b(r52);
    L8:
        r12 = null;
        goto L9
    }

    @Override // okhttp3.internal.platform.Platform
    public final boolean h(String r22) {
        l.g(r22, "hostname");
        return AbstractC1162k.o(NetworkSecurityPolicy.getInstance(), r22);
    }
}
