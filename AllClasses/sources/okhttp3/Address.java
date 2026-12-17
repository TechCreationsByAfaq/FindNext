package okhttp3;

import A.AbstractC0028w;
import java.net.ProxySelector;
import java.util.List;
import java.util.Objects;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import kotlin.jvm.internal.l;
import okhttp3.HttpUrl;
import okhttp3.internal.HostnamesKt;
import okhttp3.internal.Util;

/* loaded from: classes.dex */
public final class Address {

    /* renamed from: a, reason: collision with root package name */
    public final Dns f14140a;

    /* renamed from: b, reason: collision with root package name */
    public final SocketFactory f14141b;

    /* renamed from: c, reason: collision with root package name */
    public final SSLSocketFactory f14142c;

    /* renamed from: d, reason: collision with root package name */
    public final HostnameVerifier f14143d;

    /* renamed from: e, reason: collision with root package name */
    public final CertificatePinner f14144e;

    /* renamed from: f, reason: collision with root package name */
    public final Authenticator f14145f;
    public final ProxySelector g;

    /* renamed from: h, reason: collision with root package name */
    public final HttpUrl f14146h;

    /* renamed from: i, reason: collision with root package name */
    public final List f14147i;
    public final List j;

    public Address(String r22, int r32, Dns r42, SocketFactory r52, SSLSocketFactory r6, HostnameVerifier r7, CertificatePinner r8, Authenticator r9, List r10, List r11, ProxySelector r12) {
        l.g(r22, "uriHost");
        l.g(r42, "dns");
        l.g(r52, "socketFactory");
        l.g(r9, "proxyAuthenticator");
        l.g(r10, "protocols");
        l.g(r11, "connectionSpecs");
        l.g(r12, "proxySelector");
        this.f14140a = r42;
        this.f14141b = r52;
        this.f14142c = r6;
        this.f14143d = r7;
        this.f14144e = r8;
        this.f14145f = r9;
        this.g = r12;
        HttpUrl.Builder r43 = new HttpUrl.Builder();
        if (r6 == null) goto L5;
        String r62 = "https";
    L7:
        if (r62.equalsIgnoreCase("http") == false) goto L10;
        r43.f14245a = "http";
    L12:
        String r53 = HostnamesKt.b(HttpUrl.Companion.d(HttpUrl.j, r22, 0, 0, 7));
        if (r53 == null) goto L23;
        r43.f14248d = r53;
        if (1 > r32) goto L21;
        if (r32 >= 65536) goto L21;
        r43.f14249e = r32;
        this.f14146h = r43.a();
        this.f14147i = Util.x(r10);
        this.j = Util.x(r11);
        return;
    L21:
        throw new IllegalArgumentException(l.k(Integer.valueOf(r32), "unexpected port: ").toString());
    L23:
        throw new IllegalArgumentException(l.k(r22, "unexpected host: "));
    L10:
        if (r62.equalsIgnoreCase("https") == false) goto L25;
        r43.f14245a = "https";
        goto L12
    L25:
        throw new IllegalArgumentException(l.k(r62, "unexpected scheme: "));
    L5:
        r62 = "http";
        goto L7
    }

    public final boolean a(Address r32) {
        l.g(r32, "that");
        if (l.c(this.f14140a, r32.f14140a) == true) goto L5;
    L23:
        return false;
    L5:
        if (l.c(this.f14145f, r32.f14145f) == false) goto L23;
        if (l.c(this.f14147i, r32.f14147i) == false) goto L23;
        if (l.c(this.j, r32.j) == false) goto L23;
        if (l.c(this.g, r32.g) == false) goto L23;
        if (l.c(null, null) == false) goto L23;
        if (l.c(this.f14142c, r32.f14142c) == false) goto L23;
        if (l.c(this.f14143d, r32.f14143d) == false) goto L23;
        if (l.c(this.f14144e, r32.f14144e) == false) goto L23;
        if (this.f14146h.f14240e != r32.f14146h.f14240e) goto L23;
        return true;
    }

    public final boolean equals(Object r32) {
        if ((r32 instanceof Address) == false) goto L9;
        Address r33 = (Address) r32;
        HttpUrl r02 = r33.f14146h;
        if (l.c(this.f14146h, r02) == false) goto L9;
        if (a(r33) == false) goto L9;
        return true;
    L9:
        return false;
    }

    public final int hashCode() {
        int r02 = AbstractC0028w.m(527, 31, this.f14146h.f14242h);
        int r12 = (this.f14140a.hashCode() + r02) * 31;
        int r03 = (this.f14145f.hashCode() + r12) * 31;
        int r13 = (this.f14147i.hashCode() + r03) * 31;
        int r04 = (this.j.hashCode() + r13) * 31;
        int r14 = (this.g.hashCode() + r04) * 961;
        int r05 = (Objects.hashCode(this.f14142c) + r14) * 31;
        int r15 = (Objects.hashCode(this.f14143d) + r05) * 31;
        return Objects.hashCode(this.f14144e) + r15;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("Address{");
        HttpUrl r12 = this.f14146h;
        r02.append(r12.f14239d);
        r02.append(':');
        r02.append(r12.f14240e);
        r02.append(", ");
        r02.append(l.k(this.g, "proxySelector="));
        r02.append('}');
        return r02.toString();
    }
}
