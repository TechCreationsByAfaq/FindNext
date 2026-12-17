package c5;

import d4.AbstractC0984a;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.Arrays;
import s5.AbstractC1693g;

/* renamed from: c5.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0835x extends SocketAddress {

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f10052e = 0;

    /* renamed from: a, reason: collision with root package name */
    public final InetSocketAddress f10053a;

    /* renamed from: b, reason: collision with root package name */
    public final InetSocketAddress f10054b;

    /* renamed from: c, reason: collision with root package name */
    public final String f10055c;

    /* renamed from: d, reason: collision with root package name */
    public final String f10056d;

    public C0835x(InetSocketAddress r32, InetSocketAddress r42, String r52, String r6) {
        v0.c.t(r32, "proxyAddress");
        v0.c.t(r42, "targetAddress");
        v0.c.y(r32, "The proxy address %s is not resolved", !r32.isUnresolved());
        this.f10053a = r32;
        this.f10054b = r42;
        this.f10055c = r52;
        this.f10056d = r6;
    }

    public final boolean equals(Object r42) {
        if ((r42 instanceof C0835x) == true) goto L5;
        return false;
    L5:
        C0835x r43 = (C0835x) r42;
        InetSocketAddress r02 = r43.f10053a;
        if (AbstractC1693g.x(this.f10053a, r02) == true) goto L8;
        return false;
    L8:
        if (AbstractC1693g.x(this.f10054b, r43.f10054b) == true) goto L10;
        return false;
    L10:
        if (AbstractC1693g.x(this.f10055c, r43.f10055c) == true) goto L12;
        return false;
    L12:
        if (AbstractC1693g.x(this.f10056d, r43.f10056d) == false) goto L18;
        return true;
    L18:
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f10053a, this.f10054b, this.f10055c, this.f10056d});
    }

    public final String toString() {
        S.N r02 = AbstractC0984a.W(this);
        r02.a(this.f10053a, "proxyAddr");
        r02.a(this.f10054b, "targetAddr");
        r02.a(this.f10055c, "username");
        if (this.f10056d == null) goto L5;
        boolean r12 = true;
    L6:
        r02.c("hasPassword", r12);
        return r02.toString();
    L5:
        r12 = false;
        goto L6
    }
}
