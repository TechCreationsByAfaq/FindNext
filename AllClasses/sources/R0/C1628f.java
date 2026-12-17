package r0;

import l0.C1292u;
import l0.M;

/* renamed from: r0.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1628f {

    /* renamed from: k, reason: collision with root package name */
    public static final Z3.a f15181k = null;

    /* renamed from: l, reason: collision with root package name */
    public static int f15182l;

    /* renamed from: a, reason: collision with root package name */
    public final String f15183a;

    /* renamed from: b, reason: collision with root package name */
    public final float f15184b;

    /* renamed from: c, reason: collision with root package name */
    public final float f15185c;

    /* renamed from: d, reason: collision with root package name */
    public final float f15186d;

    /* renamed from: e, reason: collision with root package name */
    public final float f15187e;

    /* renamed from: f, reason: collision with root package name */
    public final C1618F f15188f;
    public final long g;

    /* renamed from: h, reason: collision with root package name */
    public final int f15189h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f15190i;
    public final int j;

    static {
        f15181k = new Z3.a(14);
    }

    public C1628f(String r42, float r52, float r6, float r7, float r8, C1618F r9, long r10, int r12, boolean r13) {
        Z3.a r02 = f15181k;
        monitor-enter(r02);
        int r14 = f15182l;     // Catch: Throwable -> L8
        f15182l = r14 + 1;     // Catch: Throwable -> L8
        monitor-exit(r02);
        this.f15183a = r42;
        this.f15184b = r52;
        this.f15185c = r6;
        this.f15186d = r7;
        this.f15187e = r8;
        this.f15188f = r9;
        this.g = r10;
        this.f15189h = r12;
        this.f15190i = r13;
        this.j = r14;
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof C1628f) == true) goto L8;
        return false;
    L8:
        C1628f r82 = (C1628f) r8;
        String r12 = r82.f15183a;
        if (kotlin.jvm.internal.l.c(this.f15183a, r12) == true) goto L12;
        return false;
    L12:
        if (Y0.e.a(this.f15184b, r82.f15184b) == true) goto L15;
        return false;
    L15:
        if (Y0.e.a(this.f15185c, r82.f15185c) == true) goto L18;
        return false;
    L18:
        if (this.f15186d == r82.f15186d) goto L20;
    L34:
        return false;
    L20:
        if (this.f15187e != r82.f15187e) goto L34;
        if (this.f15188f.equals(r82.f15188f) == true) goto L25;
        return false;
    L25:
        if (C1292u.c(this.g, r82.g) == true) goto L28;
        return false;
    L28:
        if (M.p(this.f15189h, r82.f15189h) == true) goto L31;
        return false;
    L31:
        if (this.f15190i == r82.f15190i) goto L33;
        return false;
    L33:
        return true;
    }

    public final int hashCode() {
        int r02 = this.f15183a.hashCode() * 31;
        int r03 = f5.f.o(this.f15184b, r02, 31);
        int r04 = f5.f.o(this.f15185c, r03, 31);
        int r05 = f5.f.o(this.f15186d, r04, 31);
        int r06 = f5.f.o(this.f15187e, r05, 31);
        int r07 = (f5.f.p((this.f15188f.hashCode() + r06) * 31, this.g, 31) + this.f15189h) * 31;
        if (this.f15190i == false) goto L5;
        int r12 = 1231;
    L7:
        return r07 + r12;
    L5:
        r12 = 1237;
        goto L7
    }
}
