package q0;

import C.y;
import D0.H;
import O5.K;
import Y0.k;
import k0.C1246f;
import kotlin.jvm.internal.l;
import l0.C1284l;
import n0.C1387b;

/* renamed from: q0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1568b {

    /* renamed from: a, reason: collision with root package name */
    public K f14942a;

    /* renamed from: b, reason: collision with root package name */
    public C1284l f14943b;

    /* renamed from: c, reason: collision with root package name */
    public float f14944c;

    /* renamed from: d, reason: collision with root package name */
    public k f14945d;

    public AbstractC1568b() {
        this.f14944c = 1.0f;
        this.f14945d = k.f7360a;
    }

    public abstract void a(float r12);

    public abstract void b(C1284l r12);

    public final void c(H r52, long r6, float r8, C1284l r9) {
        if (this.f14944c == r8) goto L7;
        a(r8);
        this.f14944c = r8;
    L7:
        if (l.c(this.f14943b, r9) == true) goto L9;
        b(r9);
        this.f14943b = r9;
    L9:
        k r92 = r52.getLayoutDirection();
        if (this.f14945d == r92) goto L12;
        this.f14945d = r92;
    L12:
        float r93 = C1246f.d(r52.e()) - C1246f.d(r6);
        float r02 = C1246f.b(r52.e()) - C1246f.b(r6);
        C1387b r12 = r52.f1091a;
        ((y) r12.f13598b.f13045a).u(0.0f, 0.0f, r93, r02);
        if (r8 > 0.0f) goto L25;
    L23:
        ((y) r12.f13598b.f13045a).u(-0.0f, -0.0f, -r93, -r02);
        return;
    L25:
    L20:
        th = move-exception;
        ((y) r12.f13598b.f13045a).u(-0.0f, -0.0f, -r93, -r02);
        throw th;
    L15:
        if (C1246f.d(r6) <= 0.0f) goto L23;
        if (C1246f.b(r6) <= 0.0f) goto L23;
        e(r52);     // Catch: Throwable -> L20
        goto L23
    }

    public abstract long d();

    public abstract void e(H r12);
}
