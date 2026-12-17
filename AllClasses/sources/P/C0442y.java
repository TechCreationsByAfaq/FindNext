package P;

import o5.C1514n;

/* renamed from: P.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0442y extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ B0.O f5514a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f5515b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f5516c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ B0.O f5517d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f5518e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ B0.O f5519f;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f5520l;

    public C0442y(B0.O r12, int r22, int r32, B0.O r42, int r52, B0.O r6, int r7) {
        this.f5514a = r12;
        this.f5515b = r22;
        this.f5516c = r32;
        this.f5517d = r42;
        this.f5518e = r52;
        this.f5519f = r6;
        this.f5520l = r7;
        super(1);
    }

    @Override // B5.c
    public final Object invoke(Object r9) {
        B0.N r92 = (B0.N) r9;
        int r42 = this.f5516c;
        B0.O r52 = this.f5514a;
        if (r52 == null) goto L5;
        B0.N.f(r92, r52, 0, Math.round((1 + 0.0f) * ((r42 - this.f5515b) / 2.0f)));
    L5:
        B0.O r53 = this.f5517d;
        int r6 = this.f5518e;
        B0.N.f(r92, r53, r6, 0);
        B0.O r02 = this.f5519f;
        if (r02 == null) goto L9;
        B0.N.f(r92, r02, r6 + r53.f423a, Math.round((1 + 0.0f) * ((r42 - this.f5520l) / 2.0f)));
    L9:
        return C1514n.f14137a;
    }
}
