package A;

import o5.C1514n;

/* renamed from: A.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0026u extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ B0.O[] f206a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0027v f207b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f208c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ B0.H f209d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int[] f210e;

    public C0026u(B0.O[] r12, C0027v r22, int r32, B0.H r42, int[] r52) {
        this.f206a = r12;
        this.f207b = r22;
        this.f208c = r32;
        this.f209d = r42;
        this.f210e = r52;
        super(1);
    }

    @Override // B5.c
    public final Object invoke(Object r12) {
        B0.N r122 = (B0.N) r12;
        B0.O[] r02 = this.f206a;
        int r13 = r02.length;
        int r32 = 0;
        int r42 = 0;
    L3:
        if (r32 >= r13) goto L17;
        B0.O r52 = r02[r32];
        int r6 = r42 + 1;
        kotlin.jvm.internal.l.d(r52);
        Object r7 = r52.j();
        AbstractC0005b r9 = null;
        if ((r7 instanceof k0) == false) goto L7;
        k0 r72 = (k0) r7;
    L8:
        Y0.k r8 = this.f209d.getLayoutDirection();
        C0027v r10 = this.f207b;
        r10.getClass();
        if (r72 == null) goto L11;
        r9 = r72.f153c;
    L11:
        int r73 = this.f208c;
        if (r9 == null) goto L14;
        int r74 = r9.c(r73 - r52.f423a, r8);
    L15:
        B0.N.d(r122, r52, r74, this.f210e[r42]);
        r32 = r32 + 1;
        r42 = r6;
        goto L3
    L14:
        r74 = r10.f213b.a(0, r73 - r52.f423a, r8);
        goto L15
    L7:
        r72 = null;
        goto L8
    L17:
        return C1514n.f14137a;
    }
}
