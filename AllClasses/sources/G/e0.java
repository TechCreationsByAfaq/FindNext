package G;

import M0.C0327f;
import java.util.List;
import p5.C1553s;

/* loaded from: classes.dex */
public final class e0 {

    /* renamed from: a, reason: collision with root package name */
    public final C0327f f2459a;

    /* renamed from: b, reason: collision with root package name */
    public final M0.J f2460b;

    /* renamed from: c, reason: collision with root package name */
    public final int f2461c;

    /* renamed from: d, reason: collision with root package name */
    public final int f2462d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f2463e;

    /* renamed from: f, reason: collision with root package name */
    public final int f2464f;
    public final Y0.b g;

    /* renamed from: h, reason: collision with root package name */
    public final R0.d f2465h;

    /* renamed from: i, reason: collision with root package name */
    public final List f2466i;
    public B3.G j;

    /* renamed from: k, reason: collision with root package name */
    public Y0.k f2467k;

    public e0(C0327f r12, M0.J r22, boolean r32, Y0.b r42, R0.d r52, int r6) {
        C1553s r62 = C1553s.f14914a;
        this.f2459a = r12;
        this.f2460b = r22;
        this.f2461c = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
        this.f2462d = 1;
        this.f2463e = r32;
        this.f2464f = 1;
        this.g = r42;
        this.f2465h = r52;
        this.f2466i = r62;
    }

    public final void a(Y0.k r8) {
        B3.G r02 = this.j;
        if (r02 != null) goto L5;
    L8:
        this.f2467k = r8;
        M0.J r32 = K2.h.N(this.f2460b, r8);
        r02 = new B3.G(this.f2459a, r32, this.f2466i, this.g, this.f2465h);
    L9:
        this.j = r02;
        return;
    L5:
        if (r8 != this.f2467k) goto L8;
        if (r02.c() == false) goto L9;
        goto L8
    }
}
