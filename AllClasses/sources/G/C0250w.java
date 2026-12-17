package G;

import o5.C1514n;

/* renamed from: G.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0250w extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ W f2652a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f2653b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ S0.C f2654c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ S0.B f2655d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ S0.m f2656e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ S0.v f2657f;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ K.O f2658l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ L5.D f2659m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ D.c f2660n;

    public C0250w(W r12, boolean r22, S0.C r32, S0.B r42, S0.m r52, S0.v r6, K.O r7, L5.D r8, D.c r9) {
        this.f2652a = r12;
        this.f2653b = r22;
        this.f2654c = r32;
        this.f2655d = r42;
        this.f2656e = r52;
        this.f2657f = r6;
        this.f2658l = r7;
        this.f2659m = r8;
        this.f2660n = r9;
        super(1);
    }

    @Override // B5.c
    public final Object invoke(Object r10) {
        j0.q r102 = (j0.q) r10;
        W r32 = this.f2652a;
        if (r32.b() == r102.a()) goto L20;
        Boolean r02 = Boolean.valueOf(r102.a());
        r32.f2386f.setValue(r02);
        boolean r03 = r32.b();
        S0.v r52 = this.f2657f;
        S0.B r22 = this.f2655d;
        if (r03 == true) goto L8;
    L10:
        T.g(r32);
    L12:
        if (r102.a() == false) goto L17;
        y0 r42 = r32.d();
        if (r42 == null) goto L17;
        C0249v r8 = new C0249v(this.f2660n, r22, r32, r42, r52, null);
        L5.F.x(this.f2659m, null, r8, 3);
    L17:
        if (r102.a() == true) goto L20;
        this.f2658l.e(null);
        goto L20
    L8:
        if (this.f2653b == false) goto L10;
        S0.m r04 = this.f2656e;
        T.j(this.f2654c, r32, r22, r04, r52);
    L20:
        return C1514n.f14137a;
    }
}
