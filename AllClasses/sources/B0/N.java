package B0;

/* loaded from: classes.dex */
public abstract class N {

    /* renamed from: a, reason: collision with root package name */
    public boolean f422a;

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(N r12, O r22) {
        r12.getClass();
        if ((r22 instanceof D0.W) == false) goto L6;
        ((D0.W) r22).J(r12.f422a);
        return;
    }

    public static void d(N r22, O r32, int r42, int r52) {
        r22.getClass();
        long r43 = D5.b.a(r42, r52);
        a(r22, r32);
        r32.a0(Y0.h.c(r43, r32.f427e), 0.0f, null);
    }

    public static void e(N r22, O r32, long r42) {
        r22.getClass();
        a(r22, r32);
        r32.a0(Y0.h.c(r42, r32.f427e), 0.0f, null);
    }

    public static void f(N r6, O r7, int r8, int r9) {
        long r82 = D5.b.a(r8, r9);
        if (r6.b() != Y0.k.f7360a) goto L5;
    L8:
        a(r6, r7);
        r7.a0(Y0.h.c(r82, r7.f427e), 0.0f, null);
        return;
    L5:
        if (r6.c() == 0) goto L8;
        long r83 = D5.b.a((r6.c() - r7.f423a) - ((int) (r82 >> 32)), (int) (r82 & 4294967295L));
        a(r6, r7);
        r7.a0(Y0.h.c(r83, r7.f427e), 0.0f, null);
    }

    public static void g(N r6, O r7, int r8, int r9) {
        int r02 = Q.f432b;
        P r03 = P.f428b;
        long r82 = D5.b.a(r8, r9);
        if (r6.b() != Y0.k.f7360a) goto L5;
    L8:
        a(r6, r7);
        r7.a0(Y0.h.c(r82, r7.f427e), 0.0f, r03);
        return;
    L5:
        if (r6.c() == 0) goto L8;
        long r83 = D5.b.a((r6.c() - r7.f423a) - ((int) (r82 >> 32)), (int) (r82 & 4294967295L));
        a(r6, r7);
        r7.a0(Y0.h.c(r83, r7.f427e), 0.0f, r03);
    }

    public static void h(N r42, O r52, B5.c r6) {
        r42.getClass();
        long r02 = D5.b.a(0, 0);
        a(r42, r52);
        r52.a0(Y0.h.c(r02, r52.f427e), 0.0f, r6);
    }

    public abstract Y0.k b();

    public abstract int c();
}
