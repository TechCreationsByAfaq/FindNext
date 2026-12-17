package B3;

import c3.C0798j;
import c5.C0820h;
import c5.Z;
import java.util.BitSet;
import u.AbstractC1756i;
import u3.C1778a;
import y3.C1967f;

/* loaded from: classes.dex */
public final class A {
    public static final c5.U g = null;

    /* renamed from: h, reason: collision with root package name */
    public static final c5.U f508h = null;

    /* renamed from: i, reason: collision with root package name */
    public static final c5.U f509i = null;
    public static volatile String j;

    /* renamed from: a, reason: collision with root package name */
    public final C3.g f510a;

    /* renamed from: b, reason: collision with root package name */
    public final u3.d f511b;

    /* renamed from: c, reason: collision with root package name */
    public final C1778a f512c;

    /* renamed from: d, reason: collision with root package name */
    public final E f513d;

    /* renamed from: e, reason: collision with root package name */
    public final String f514e;

    /* renamed from: f, reason: collision with root package name */
    public final C0094t f515f;

    static {
        C0820h r02 = Z.f9917d;
        BitSet r12 = c5.W.f9911d;
        g = new c5.U("x-goog-api-client", r02);
        f508h = new c5.U("google-cloud-resource-prefix", r02);
        f509i = new c5.U("x-goog-request-params", r02);
        j = "gl-java/";
    }

    public A(C3.g r12, u3.d r22, C1778a r32, C1967f r42, C0094t r52, E r6) {
        this.f510a = r12;
        this.f515f = r52;
        this.f511b = r22;
        this.f512c = r32;
        this.f513d = r6;
        this.f514e = "projects/" + r42.f17067a + "/databases/" + r42.f17068b;
    }

    public final Z a() {
        Z r02 = new Z();
        r02.f(g, j + " fire/26.0.2 grpc/");
        r02.f(f508h, this.f514e);
        r02.f(f509i, this.f514e);
        C0094t r12 = this.f515f;
        if (r12 != null) goto L5;
    L31:
        return r02;
    L5:
        if (r12.f662a.get() == null) goto L31;
        if (r12.f663b.get() == null) goto L31;
        D3.e r22 = (D3.e) ((D3.h) r12.f662a.get());
        monitor-enter(r22);
        long r32 = System.currentTimeMillis();     // Catch: Throwable -> L16
        D3.n r52 = (D3.n) r22.f1574a.get();     // Catch: Throwable -> L16
        if (r52.i(r32) == false) goto L18;
        r52.g();     // Catch: Throwable -> L16
        monitor-exit(r22);
        int r23 = 3;
    L20:
        int r24 = AbstractC1756i.e(r23);
        if (r24 == 0) goto L23;
        r02.f(C0094t.f659d, Integer.toString(r24));
    L23:
        r02.f(C0094t.f660e, ((L3.b) r12.f663b.get()).a());
        C0798j r13 = r12.f664c;
        if (r13 == null) goto L31;
        String r14 = r13.f9851b;
        if (r14.length() == 0) goto L31;
        r02.f(C0094t.f661f, r14);
        goto L31
    L18:
        monitor-exit(r22);
        r23 = 1;
    L16:
        th = move-exception;
        throw th;
    }
}
