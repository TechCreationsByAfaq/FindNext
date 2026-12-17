package A;

import o5.C1514n;

/* loaded from: classes.dex */
public final class C0 extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ D0 f9a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f10b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ B0.O f11c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f12d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ B0.H f13e;

    public C0(D0 r12, int r22, B0.O r32, int r42, B0.H r52) {
        this.f9a = r12;
        this.f10b = r22;
        this.f11c = r32;
        this.f12d = r42;
        this.f13e = r52;
        super(1);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [B5.e, kotlin.jvm.internal.m] */
    @Override // B5.c
    public final Object invoke(Object r6) {
        ?? r02 = this.f9a.f15t;
        B0.O r12 = this.f11c;
        int r22 = r12.f423a;
        int r32 = this.f10b - r22;
        int r23 = r12.f424b;
        B0.N.e((B0.N) r6, r12, ((Y0.h) r02.invoke(new Y0.j(I2.b.g(r32, this.f12d - r23)), this.f13e.getLayoutDirection())).f7353a);
        return C1514n.f14137a;
    }
}
