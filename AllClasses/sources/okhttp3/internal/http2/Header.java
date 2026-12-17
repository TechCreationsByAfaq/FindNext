package okhttp3.internal.http2;

import W3.a;
import Y5.j;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class Header {

    /* renamed from: d, reason: collision with root package name */
    public static final j f14562d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final j f14563e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final j f14564f = null;
    public static final j g = null;

    /* renamed from: h, reason: collision with root package name */
    public static final j f14565h = null;

    /* renamed from: i, reason: collision with root package name */
    public static final j f14566i = null;

    /* renamed from: a, reason: collision with root package name */
    public final j f14567a;

    /* renamed from: b, reason: collision with root package name */
    public final j f14568b;

    /* renamed from: c, reason: collision with root package name */
    public final int f14569c;

    public static final class Companion {
        public /* synthetic */ Companion(int r12) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
        j r02 = j.f7556d;
        f14562d = a.g(":");
        f14563e = a.g(":status");
        f14564f = a.g(":method");
        g = a.g(":path");
        f14565h = a.g(":scheme");
        f14566i = a.g(":authority");
    }

    public Header(j r22, j r32) {
        l.g(r22, "name");
        l.g(r32, "value");
        this.f14567a = r22;
        this.f14568b = r32;
        int r23 = r22.c() + 32;
        this.f14569c = r32.c() + r23;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof Header) == true) goto L8;
        return false;
    L8:
        Header r53 = (Header) r52;
        j r12 = r53.f14567a;
        if (l.c(this.f14567a, r12) == true) goto L12;
        return false;
    L12:
        if (l.c(this.f14568b, r53.f14568b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        int r02 = this.f14567a.hashCode() * 31;
        return this.f14568b.hashCode() + r02;
    }

    public final String toString() {
        return this.f14567a.l() + ": " + this.f14568b.l();
    }

    public Header(String r22, String r32) {
        l.g(r22, "name");
        l.g(r32, "value");
        j r02 = j.f7556d;
        this(a.g(r22), a.g(r32));
    }

    public Header(j r22, String r32) {
        l.g(r22, "name");
        l.g(r32, "value");
        j r02 = j.f7556d;
        this(r22, a.g(r32));
    }
}
