package f5;

import C.y;
import c5.AbstractC0816d;
import c5.AbstractC0831t;
import c5.s0;
import e5.AbstractC1033d0;
import e5.S0;
import e5.e2;
import e5.g2;
import g5.EnumC1132a;
import java.util.EnumSet;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import javax.net.ssl.SSLSocketFactory;
import m5.C1380c;

/* loaded from: classes.dex */
public final class h extends AbstractC0831t {

    /* renamed from: p, reason: collision with root package name */
    public static final g5.c f12004p = null;

    /* renamed from: q, reason: collision with root package name */
    public static final long f12005q = 0;

    /* renamed from: r, reason: collision with root package name */
    public static final C2.f f12006r = null;

    /* renamed from: d, reason: collision with root package name */
    public final S0 f12007d;

    /* renamed from: e, reason: collision with root package name */
    public final e2 f12008e;

    /* renamed from: f, reason: collision with root package name */
    public final C2.f f12009f;
    public final C2.f g;

    /* renamed from: h, reason: collision with root package name */
    public SSLSocketFactory f12010h;

    /* renamed from: i, reason: collision with root package name */
    public final g5.c f12011i;
    public final int j;

    /* renamed from: k, reason: collision with root package name */
    public long f12012k;

    /* renamed from: l, reason: collision with root package name */
    public final long f12013l;

    /* renamed from: m, reason: collision with root package name */
    public final int f12014m;

    /* renamed from: n, reason: collision with root package name */
    public final int f12015n;

    /* renamed from: o, reason: collision with root package name */
    public final int f12016o;

    static {
        Logger.getLogger(h.class.getName());
        g5.b r02 = new g5.b(g5.c.f12158e);
        r02.a(new EnumC1132a[]{EnumC1132a.f12143n, EnumC1132a.f12145p, EnumC1132a.f12144o, EnumC1132a.f12146q, EnumC1132a.f12148s, EnumC1132a.f12147r});
        r02.b(new g5.m[]{g5.m.f12196c});
        if (r02.f12154a == false) goto L7;
        r02.f12155b = true;
        f12004p = new g5.c(r02);
        f12005q = TimeUnit.DAYS.toNanos(1000);
        f12006r = new C2.f(new C1380c(), 12);
        EnumSet.of(s0.f10049a, s0.f10050b);
        return;
    L7:
        throw new IllegalStateException("no TLS extensions for cleartext connections");
    }

    public h() {
        this.f12008e = g2.f11678d;
        this.f12009f = f12006r;
        this.g = new C2.f(AbstractC1033d0.f11641q, 12);
        this.f12011i = f12004p;
        this.j = 1;
        this.f12012k = Long.MAX_VALUE;
        this.f12013l = AbstractC1033d0.f11636l;
        this.f12014m = 65535;
        this.f12015n = 4194304;
        this.f12016o = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
        this.f12007d = new S0(new y(this, 14), new L3.c(this, 17));
    }

    @Override // c5.AbstractC0831t
    public final AbstractC0816d u() {
        return this.f12007d;
    }
}
