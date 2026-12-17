package P;

import n0.C1393h;
import n0.InterfaceC1389d;
import o5.C1514n;

/* renamed from: P.v0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0437v0 extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f5457a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1393h f5458b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ u.G f5459c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u.G f5460d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u.G f5461e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u.G f5462f;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ float f5463l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ long f5464m;

    public C0437v0(long r12, C1393h r32, u.G r42, u.G r52, u.G r6, u.G r7, float r8, long r9) {
        this.f5457a = r12;
        this.f5458b = r32;
        this.f5459c = r42;
        this.f5460d = r52;
        this.f5461e = r6;
        this.f5462f = r7;
        this.f5463l = r8;
        this.f5464m = r9;
        super(1);
    }

    @Override // B5.c
    public final Object invoke(Object r8) {
        InterfaceC1389d r82 = (InterfaceC1389d) r8;
        C1393h r6 = this.f5458b;
        AbstractC0445z0.d(r82, 0.0f, 360.0f, this.f5457a, r6);
        float r02 = (((Number) this.f5459c.f15612d.getValue()).floatValue() * 216.0f) % 360.0f;
        float r12 = ((Number) this.f5460d.f15612d.getValue()).floatValue();
        u.G r22 = this.f5461e;
        float r13 = Math.abs(r12 - ((Number) r22.f15612d.getValue()).floatValue());
        float r03 = ((Number) r22.f15612d.getValue()).floatValue() + (((Number) this.f5462f.f15612d.getValue()).floatValue() + (r02 - 90.0f));
        if (l0.M.r(r6.f13605c, 0) == false) goto L5;
        float r23 = 0.0f;
    L6:
        AbstractC0445z0.d(r82, r23 + r03, Math.max(r13, 0.1f), this.f5464m, r6);
        return C1514n.f14137a;
    L5:
        r23 = ((this.f5463l / (AbstractC0445z0.f5535e / 2)) * 57.29578f) / 2.0f;
        goto L6
    }
}
