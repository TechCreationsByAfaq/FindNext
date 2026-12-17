package okhttp3;

import java.net.InetSocketAddress;
import java.net.Proxy;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class Route {

    /* renamed from: a, reason: collision with root package name */
    public final Address f14368a;

    /* renamed from: b, reason: collision with root package name */
    public final Proxy f14369b;

    /* renamed from: c, reason: collision with root package name */
    public final InetSocketAddress f14370c;

    public Route(Address r22, Proxy r32, InetSocketAddress r42) {
        l.g(r42, "socketAddress");
        this.f14368a = r22;
        this.f14369b = r32;
        this.f14370c = r42;
    }

    public final boolean equals(Object r32) {
        if ((r32 instanceof Route) == false) goto L11;
        Route r33 = (Route) r32;
        if (l.c(r33.f14368a, this.f14368a) == false) goto L11;
        if (l.c(r33.f14369b, this.f14369b) == false) goto L11;
        if (l.c(r33.f14370c, this.f14370c) == false) goto L11;
        return true;
    L11:
        return false;
    }

    public final int hashCode() {
        int r02 = (this.f14368a.hashCode() + 527) * 31;
        int r12 = (this.f14369b.hashCode() + r02) * 31;
        return this.f14370c.hashCode() + r12;
    }

    public final String toString() {
        return "Route{" + this.f14370c + '}';
    }
}
