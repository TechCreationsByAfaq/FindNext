package f5;

import C.G;
import O5.K;
import c5.C0814b;
import c5.C0815c;
import c5.Z;
import e5.AbstractC1029c;
import e5.c2;
import e5.g2;

/* loaded from: classes.dex */
public final class k extends AbstractC1029c {

    /* renamed from: r, reason: collision with root package name */
    public static final Y5.g f12033r = null;
    public final G j;

    /* renamed from: k, reason: collision with root package name */
    public final String f12034k;

    /* renamed from: l, reason: collision with root package name */
    public final c2 f12035l;

    /* renamed from: m, reason: collision with root package name */
    public final String f12036m;

    /* renamed from: n, reason: collision with root package name */
    public final j f12037n;

    /* renamed from: o, reason: collision with root package name */
    public final C2.f f12038o;

    /* renamed from: p, reason: collision with root package name */
    public final C0814b f12039p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f12040q;

    static {
        f12033r = new Y5.g();
    }

    public k(G r12, Z r13, C1117d r14, n r15, K r16, Object r17, int r18, int r19, String r20, String r21, c2 r22, g2 r23, C0815c r24) {
        super(new D3.f(12), r22, r23, r13, r24, false);
        this.f12038o = new C2.f(this, 13);
        this.f12040q = false;
        this.f12035l = r22;
        this.j = r12;
        this.f12036m = r20;
        this.f12034k = r21;
        this.f12039p = r15.f12077u;
        Object r02 = r12.f724d;
        this.f12037n = new j(this, r18, r22, r17, r14, r16, r15, r19);
    }

    public static void w(k r22, int r32) {
        r22.getClass();
        j r23 = r22.f12037n;
        Object r02 = r23.f11576b;
        monitor-enter(r02);
        r23.f11579e += r32;
        monitor-exit(r02);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
