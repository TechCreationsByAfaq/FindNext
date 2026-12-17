package okhttp3.internal.authenticator;

import Y5.g;
import Y5.j;
import java.io.EOFException;
import java.net.Authenticator;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.PasswordAuthentication;
import java.net.Proxy;
import java.net.SocketAddress;
import java.net.URL;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.l;
import okhttp3.Authenticator;
import okhttp3.Challenge;
import okhttp3.Credentials;
import okhttp3.Dns;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.Route;
import okhttp3.internal.http.HttpHeaders;
import okhttp3.internal.platform.Platform;
import p5.AbstractC1545k;
import p5.C1553s;

/* loaded from: classes.dex */
public final class JavaNetAuthenticator implements Authenticator {

    /* renamed from: b, reason: collision with root package name */
    public final Dns f14385b;

    public /* synthetic */ class WhenMappings {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f14386a = null;

        static {
            int[] r02 = new int[Proxy.Type.values().length];
            r02[Proxy.Type.DIRECT.ordinal()] = 1;
            f14386a = r02;
        }
    }

    public JavaNetAuthenticator() {
        this(0);
    }

    public static InetAddress b(Proxy r22, HttpUrl r32, Dns r42) {
        Proxy.Type r02 = r22.type();
        if (r02 != null) goto L5;
        int r03 = -1;
    L7:
        if (r03 == 1) goto L15;
        SocketAddress r23 = r22.address();
        if (r23 == null) goto L14;
        InetAddress r24 = ((InetSocketAddress) r23).getAddress();
        l.f(r24, "address() as InetSocketAddress).address");
        return r24;
    L14:
        throw new NullPointerException("null cannot be cast to non-null type java.net.InetSocketAddress");
    L15:
        return (InetAddress) AbstractC1545k.u0(r42.a(r32.f14239d));
    L5:
        r03 = WhenMappings.f14386a[r02.ordinal()];
        goto L7
    }

    @Override // okhttp3.Authenticator
    public final Request a(Route r21, Response r22) {
        boolean r32 = true;
        l.g(r22, "response");
        Headers r42 = r22.f14346f;
        int r02 = r22.f14344d;
        if (r02 == 401) goto L8;
        if (r02 == 407) goto L6;
        List r03 = C1553s.f14914a;
    L20:
        Request r43 = r22.f14341a;
        HttpUrl r52 = r43.f14322a;
        if (r22.f14344d == 407) goto L24;
        r32 = false;
    L24:
        if (r21 != null) goto L26;
        Proxy r6 = null;
    L27:
        if (r6 != null) goto L29;
        r6 = Proxy.NO_PROXY;
    L29:
        Iterator r04 = r03.iterator();
    L31:
        if (r04.hasNext() == false) goto L71;
        Challenge r7 = (Challenge) r04.next();
        if ("Basic".equalsIgnoreCase(r7.f14171a) == false) goto L31;
        if (r21 != null) goto L37;
        Dns r8 = null;
    L39:
        if (r8 != null) goto L42;
        r8 = this.f14385b;
    L42:
        if (r32 == false) goto L53;
        SocketAddress r11 = r6.address();
        if (r11 == null) goto L52;
        InetSocketAddress r112 = (InetSocketAddress) r11;
        PasswordAuthentication r82 = java.net.Authenticator.requestPasswordAuthentication(r112.getHostName(), b(r6, r52, r8), r112.getPort(), r52.f14236a, (String) r7.f14172b.get("realm"), r7.f14171a, new URL(r52.f14242h), Authenticator.RequestorType.PROXY);
    L56:
        if (r82 == null) goto L31;
        if (r32 == false) goto L59;
        String r05 = "Proxy-Authorization";
    L60:
        String r12 = r82.getUserName();
        l.f(r12, "auth.userName");
        char[] r33 = r82.getPassword();
        l.f(r33, "auth.password");
        String r23 = new String(r33);
        String r34 = (String) r7.f14172b.get("charset");
        if (r34 != null) goto L77;
    L64:
        Charset r35 = StandardCharsets.ISO_8859_1;
        l.f(r35, "ISO_8859_1");
    L65:
        int r53 = Credentials.f14216a;
        String r13 = r12 + ':' + r23;
        j r24 = j.f7556d;
        l.g(r13, "<this>");
        byte[] r14 = r13.getBytes(r35);
        l.f(r14, "this as java.lang.String).getBytes(charset)");
        String r15 = l.k(new j(r14).a(), "Basic ");
        Request.Builder r25 = r43.a();
        r25.b(r05, r15);
        return r25.a();
    L77:
        r35 = Charset.forName(r34);     // Catch: Exception -> L72
        l.f(r35, "forName(charset)");     // Catch: Exception -> L72
    L59:
        r05 = "Authorization";
    L48:
        e = move-exception;
        throw new RuntimeException(e);
    L52:
        throw new NullPointerException("null cannot be cast to non-null type java.net.InetSocketAddress");
    L53:
        String r113 = r52.f14239d;
        l.f(r6, "proxy");
        r82 = java.net.Authenticator.requestPasswordAuthentication(r113, b(r6, r52, r8), r52.f14240e, r52.f14236a, (String) r7.f14172b.get("realm"), r7.f14171a, new URL(r52.f14242h), Authenticator.RequestorType.SERVER);
    L67:
        e = move-exception;
        throw new RuntimeException(e);
    L37:
        r8 = r21.f14368a.f14140a;
        goto L39
    L71:
        return null;
    L26:
        r6 = r21.f14369b;
        goto L27
    L6:
        String r06 = "Proxy-Authenticate";
    L7:
        String r54 = r06;
        j r07 = HttpHeaders.f14509a;
        ArrayList r83 = new ArrayList();
        int r9 = r42.size();
        int r08 = 0;
    L10:
        if (r08 >= r9) goto L19;
        int r10 = r08 + 1;
        if (r54.equalsIgnoreCase(r42.e(r08)) == false) goto L18;
        g r114 = new g();
        r114.M(r42.l(r08));
        HttpHeaders.b(r114, r83);     // Catch: EOFException -> L16
    L16:
        e = move-exception;
        Platform.f14741a.getClass();
        Platform.f14742b.getClass();
        Platform.i("Unable to parse challenge", 5, e);
    L18:
        r08 = r10;
        goto L10
    L19:
        r03 = r83;
        goto L20
    L8:
        r06 = "WWW-Authenticate";
        goto L7
    }

    public JavaNetAuthenticator(int r22) {
        Dns r23 = Dns.f14222a;
        l.g(r23, "defaultDns");
        this.f14385b = r23;
    }
}
