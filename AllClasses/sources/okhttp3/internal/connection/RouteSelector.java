package okhttp3.internal.connection;

import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.URI;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.l;
import okhttp3.Address;
import okhttp3.Call;
import okhttp3.EventListener;
import okhttp3.HttpUrl;
import okhttp3.Route;
import okhttp3.internal.Util;
import p5.AbstractC1551q;
import p5.C1553s;

/* loaded from: classes.dex */
public final class RouteSelector {

    /* renamed from: i, reason: collision with root package name */
    public static final Companion f14496i = null;

    /* renamed from: a, reason: collision with root package name */
    public final Address f14497a;

    /* renamed from: b, reason: collision with root package name */
    public final RouteDatabase f14498b;

    /* renamed from: c, reason: collision with root package name */
    public final Call f14499c;

    /* renamed from: d, reason: collision with root package name */
    public final EventListener f14500d;

    /* renamed from: e, reason: collision with root package name */
    public final List f14501e;

    /* renamed from: f, reason: collision with root package name */
    public int f14502f;
    public Object g;

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList f14503h;

    public static final class Companion {
        public /* synthetic */ Companion(int r12) {
            this();
        }

        private Companion() {
        }
    }

    public static final class Selection {

        /* renamed from: a, reason: collision with root package name */
        public final ArrayList f14504a;

        /* renamed from: b, reason: collision with root package name */
        public int f14505b;

        public Selection(ArrayList r12) {
            this.f14504a = r12;
        }

        public final boolean a() {
            if (this.f14505b >= this.f14504a.size()) goto L5;
            return true;
        L5:
            return false;
        }
    }

    static {
        f14496i = new Companion(0);
    }

    public RouteSelector(Address r52, RouteDatabase r6, Call r7, EventListener r8) {
        l.g(r6, "routeDatabase");
        l.g(r7, "call");
        l.g(r8, "eventListener");
        this.f14497a = r52;
        this.f14498b = r6;
        this.f14499c = r7;
        this.f14500d = r8;
        C1553s r62 = C1553s.f14914a;
        this.f14501e = r62;
        this.g = r62;
        this.f14503h = new ArrayList();
        HttpUrl r63 = r52.f14146h;
        r8.proxySelectStart(r7, r63);
        URI r22 = r63.g();
        if (r22.getHost() != null) goto L5;
        List<Proxy> r53 = Util.l(new Proxy[]{Proxy.NO_PROXY});
    L12:
        this.f14501e = r53;
        this.f14502f = 0;
        r8.proxySelectEnd(r7, r63, r53);
        return;
    L5:
        List<Proxy> r54 = r52.g.select(r22);
        if (r54 != null) goto L8;
    L11:
        r53 = Util.l(new Proxy[]{Proxy.NO_PROXY});
        goto L12
    L8:
        if (r54.isEmpty() == true) goto L11;
        r53 = Util.x(r54);
        goto L12
    }

    public final boolean a() {
        if (this.f14502f >= this.f14501e.size()) goto L6;
    L7:
        return true;
    L6:
        if (this.f14503h.isEmpty() == false) goto L7;
        return false;
    }

    /* JADX WARN: Type inference failed for: r2v14, types: [java.lang.Object, java.util.List] */
    public final Selection b() {
        if (a() == false) goto L68;
        ArrayList r02 = new ArrayList();
    L6:
        if (this.f14502f >= this.f14501e.size()) goto L63;
        if (this.f14502f >= this.f14501e.size()) goto L10;
        boolean r12 = true;
    L11:
        Address r22 = this.f14497a;
        if (r12 == false) goto L61;
        List r13 = this.f14501e;
        int r52 = this.f14502f;
        this.f14502f = r52 + 1;
        Proxy r14 = (Proxy) r13.get(r52);
        ArrayList r53 = new ArrayList();
        this.g = r53;
        if (r14.type() != Proxy.Type.DIRECT) goto L16;
    L27:
        HttpUrl r6 = r22.f14146h;
        String r7 = r6.f14239d;
        int r62 = r6.f14240e;
    L28:
        if (1 > r62) goto L59;
        if (r62 >= 65536) goto L59;
        if (r14.type() != Proxy.Type.SOCKS) goto L34;
        r53.add(InetSocketAddress.createUnresolved(r7, r62));
    L40:
        Iterator r23 = this.g.iterator();
    L42:
        if (r23.hasNext() == false) goto L54;
        Route r42 = new Route(this.f14497a, r14, (InetSocketAddress) r23.next());
        RouteDatabase r32 = this.f14498b;
        monitor-enter(r32);
        boolean r54 = r32.f14493a.contains(r42);     // Catch: Throwable -> L50
        monitor-exit(r32);
        if (r54 == true) goto L48;
        r02.add(r42);
        goto L42
    L48:
        this.f14503h.add(r42);
    L50:
        th = move-exception;
        throw th;
    L54:
        if (r02.isEmpty() == true) goto L6;
    L34:
        EventListener r33 = this.f14500d;
        Call r43 = this.f14499c;
        r33.dnsStart(r43, r7);
        List r8 = r22.f14140a.a(r7);
        if (r8.isEmpty() == true) goto L57;
        r33.dnsEnd(r43, r7, r8);
        Iterator<InetAddress> r24 = r8.iterator();
    L38:
        if (r24.hasNext() == false) goto L40;
        r53.add(new InetSocketAddress(r24.next(), r62));
        goto L38
    L57:
        throw new UnknownHostException(r22.f14140a + " returned no addresses for " + r7);
    L59:
        throw new SocketException("No route to " + r7 + ':' + r62 + "; port is out of range");
    L16:
        if (r14.type() == Proxy.Type.SOCKS) goto L27;
        SocketAddress r63 = r14.address();
        if ((r63 instanceof InetSocketAddress) == false) goto L26;
        l.f(r63, "proxyAddress");
        InetSocketAddress r64 = (InetSocketAddress) r63;
        f14496i.getClass();
        l.g(r64, "<this>");
        InetAddress r72 = r64.getAddress();
        if (r72 != null) goto L23;
        r7 = r64.getHostName();
        l.f(r7, "hostName");
    L24:
        r62 = r64.getPort();
        goto L28
    L23:
        r7 = r72.getHostAddress();
        l.f(r7, "address.hostAddress");
        goto L24
    L26:
        throw new IllegalArgumentException(l.k(r63.getClass(), "Proxy.address() is not an InetSocketAddress: ").toString());
    L61:
        throw new SocketException("No route to " + r22.f14146h.f14239d + "; exhausted proxy configurations: " + this.f14501e);
    L10:
        r12 = false;
    L63:
        if (r02.isEmpty() == false) goto L66;
        AbstractC1551q.k0(this.f14503h, r02);
        this.f14503h.clear();
    L66:
        return new Selection(r02);
    L68:
        throw new NoSuchElementException();
    }
}
