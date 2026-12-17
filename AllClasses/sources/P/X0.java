package P;

import o5.C1514n;

/* loaded from: classes.dex */
public final class X0 extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ B0.O f4994a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f4995b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ B0.O f4996c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4997d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f4998e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ B0.O f4999f;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f5000l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f5001m;

    public X0(B0.O r12, int r22, B0.O r32, int r42, int r52, B0.O r6, int r7, int r8) {
        this.f4994a = r12;
        this.f4995b = r22;
        this.f4996c = r32;
        this.f4997d = r42;
        this.f4998e = r52;
        this.f4999f = r6;
        this.f5000l = r7;
        this.f5001m = r8;
        super(1);
    }

    @Override // B5.c
    public final Object invoke(Object r42) {
        B0.N r43 = (B0.N) r42;
        B0.N.f(r43, this.f4994a, 0, this.f4995b);
        B0.O r02 = this.f4996c;
        if (r02 == null) goto L5;
        int r12 = this.f4998e;
        B0.N.f(r43, r02, this.f4997d, r12);
    L5:
        B0.O r03 = this.f4999f;
        if (r03 == null) goto L9;
        int r13 = this.f5001m;
        B0.N.f(r43, r03, this.f5000l, r13);
    L9:
        return C1514n.f14137a;
    }
}
