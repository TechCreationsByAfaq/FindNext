package A;

import o5.C1514n;

/* loaded from: classes.dex */
public final class P extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int[] f53a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f54b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f55c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f56d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ B0.O[] f57e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ S f58f;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f59l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ B0.H f60m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int[] f61n;

    public P(int[] r12, int r22, int r32, int r42, B0.O[] r52, S r6, int r7, B0.H r8, int[] r9) {
        this.f53a = r12;
        this.f54b = r22;
        this.f55c = r32;
        this.f56d = r42;
        this.f57e = r52;
        this.f58f = r6;
        this.f59l = r7;
        this.f60m = r8;
        this.f61n = r9;
        super(1);
    }

    @Override // B5.c
    public final Object invoke(Object r9) {
        B0.N r92 = (B0.N) r9;
        int[] r02 = this.f53a;
        if (r02 == null) goto L5;
        int r03 = r02[this.f54b];
    L6:
        int r12 = this.f55c;
        int r22 = r12;
    L8:
        if (r22 >= this.f56d) goto L20;
        B0.O r32 = this.f57e[r22];
        kotlin.jvm.internal.l.d(r32);
        Object r42 = r32.j();
        if ((r42 instanceof k0) == false) goto L12;
        k0 r43 = (k0) r42;
    L13:
        this.f60m.getLayoutDirection();
        S r52 = this.f58f;
        if (r43 == null) goto L17;
        r52.getClass();
        AbstractC0005b r44 = r43.f153c;
        if (r44 == null) goto L17;
    L18:
        int r6 = r32.X();
        int r45 = r44.c(this.f59l - r6, Y0.k.f7360a) + r03;
        r52.getClass();
        B0.N.d(r92, r32, this.f61n[r22 - r12], r45);
        r22 = r22 + 1;
    L17:
        r44 = r52.f69d;
        goto L18
    L12:
        r43 = null;
        goto L13
    L20:
        return C1514n.f14137a;
    L5:
        r03 = 0;
        goto L6
    }
}
