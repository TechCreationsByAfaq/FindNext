package P;

import o5.C1514n;

/* renamed from: P.s0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0431s0 extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5404a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f5405b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ B0.O f5406c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ B0.O f5407d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ B0.O f5408e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ B0.O f5409f;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ B0.O f5410l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ B0.O f5411m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ B0.O f5412n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ B0.O f5413o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ B0.O f5414p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C0433t0 f5415q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ B0.H f5416r;

    public C0431s0(int r12, int r22, B0.O r32, B0.O r42, B0.O r52, B0.O r6, B0.O r7, B0.O r8, B0.O r9, B0.O r10, B0.O r11, C0433t0 r122, B0.H r13) {
        this.f5404a = r12;
        this.f5405b = r22;
        this.f5406c = r32;
        this.f5407d = r42;
        this.f5408e = r52;
        this.f5409f = r6;
        this.f5410l = r7;
        this.f5411m = r8;
        this.f5412n = r9;
        this.f5413o = r10;
        this.f5414p = r11;
        this.f5415q = r122;
        this.f5416r = r13;
        super(1);
    }

    @Override // B5.c
    public final Object invoke(Object r17) {
        B0.N r12 = (B0.N) r17;
        C0433t0 r22 = this.f5415q;
        float r32 = r22.f5429c;
        B0.H r42 = this.f5416r;
        float r52 = r42.b();
        Y0.k r43 = r42.getLayoutDirection();
        float r6 = AbstractC0428q0.f5369a;
        B0.N.e(r12, this.f5413o, 0);
        B0.O r62 = this.f5414p;
        int r8 = this.f5404a - Q.t.e(r62);
        A.h0 r7 = r22.f5430d;
        int r9 = D5.b.M(r7.f137b * r52);
        int r44 = D5.b.M(androidx.compose.foundation.layout.b.e(r7, r43) * r52);
        float r72 = Q.t.f5729c * r52;
        B0.O r10 = this.f5406c;
        if (r10 == null) goto L5;
        B0.N.f(r12, r10, 0, Math.round((1 + 0.0f) * ((r8 - r10.f424b) / 2.0f)));
    L5:
        boolean r23 = r22.f5428b;
        B0.O r14 = this.f5411m;
        if (r14 == null) goto L15;
        if (r23 == false) goto L9;
        int r53 = Math.round((1 + 0.0f) * ((r8 - r14.f424b) / 2.0f));
    L10:
        int r54 = D5.b.H(r32, r53, -(r14.f424b / 2));
        if (r10 != null) goto L13;
        float r73 = 0.0f;
    L14:
        B0.N.f(r12, r14, D5.b.M(r73) + r44, r54);
        goto L15
    L13:
        r73 = (1 - r32) * (Q.t.f(r10) - r72);
        goto L14
    L9:
        r53 = r9;
    L15:
        B0.O r33 = this.f5408e;
        if (r33 == null) goto L18;
        B0.N.f(r12, r33, Q.t.f(r10), AbstractC0428q0.e(r23, r8, r9, r14, r33));
    L18:
        int r34 = Q.t.f(r33) + Q.t.f(r10);
        B0.O r45 = this.f5410l;
        B0.N.f(r12, r45, r34, AbstractC0428q0.e(r23, r8, r9, r14, r45));
        B0.O r46 = this.f5412n;
        if (r46 == null) goto L21;
        B0.N.f(r12, r46, r34, AbstractC0428q0.e(r23, r8, r9, r14, r46));
    L21:
        int r35 = this.f5405b;
        B0.O r47 = this.f5407d;
        B0.O r55 = this.f5409f;
        if (r55 == null) goto L24;
        B0.N.f(r12, r55, (r35 - Q.t.f(r47)) - r55.f423a, AbstractC0428q0.e(r23, r8, r9, r14, r55));
    L24:
        if (r47 == null) goto L26;
        B0.N.f(r12, r47, r35 - r47.f423a, Math.round((1 + 0.0f) * ((r8 - r47.f424b) / 2.0f)));
    L26:
        if (r62 == null) goto L29;
        B0.N.f(r12, r62, 0, r8);
    L29:
        return C1514n.f14137a;
    }
}
