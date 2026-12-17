package P;

import S.C0467e0;
import k0.C1246f;
import n0.InterfaceC1389d;
import o5.C1514n;

/* renamed from: P.y0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0443y0 extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5521a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f5522b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ u.G f5523c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f5524d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u.G f5525e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f5526f;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ u.G f5527l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ u.G f5528m;

    public C0443y0(int r12, float r22, u.G r32, long r42, u.G r6, long r7, u.G r9, u.G r10) {
        this.f5521a = r12;
        this.f5522b = r22;
        this.f5523c = r32;
        this.f5524d = r42;
        this.f5525e = r6;
        this.f5526f = r7;
        this.f5527l = r9;
        this.f5528m = r10;
        super(1);
    }

    @Override // B5.c
    public final Object invoke(Object r14) {
        InterfaceC1389d r142 = (InterfaceC1389d) r14;
        float r7 = C1246f.b(r142.e());
        boolean r02 = l0.M.r(this.f5521a, 0);
        float r12 = this.f5522b;
        if (r02 == false) goto L5;
    L8:
        float r8 = r12 / r142.f0(C1246f.d(r142.e()));
        u.G r03 = this.f5523c;
        float r13 = ((Number) r03.f15612d.getValue()).floatValue();
        float r22 = 1.0f - r8;
        C0467e0 r10 = r03.f15612d;
        if (r13 < r22) goto L11;
    L15:
        float r04 = ((Number) r10.getValue()).floatValue();
        u.G r15 = this.f5525e;
        float r05 = r04 - ((Number) r15.f15612d.getValue()).floatValue();
        C0467e0 r122 = r15.f15612d;
        if (r05 <= 0.0f) goto L18;
        AbstractC0445z0.c(r142, ((Number) r10.getValue()).floatValue(), ((Number) r122.getValue()).floatValue(), this.f5526f, r7, this.f5521a);
    L18:
        float r06 = ((Number) r122.getValue()).floatValue();
        u.G r102 = this.f5527l;
        if (r06 > r8) goto L21;
    L29:
        float r07 = ((Number) r102.f15612d.getValue()).floatValue();
        u.G r16 = this.f5528m;
        float r08 = r07 - ((Number) r16.f15612d.getValue()).floatValue();
        C0467e0 r11 = r16.f15612d;
        if (r08 <= 0.0f) goto L33;
        AbstractC0445z0.c(r142, ((Number) r102.f15612d.getValue()).floatValue(), ((Number) r11.getValue()).floatValue(), this.f5526f, r7, this.f5521a);
    L33:
        if (((Number) r11.getValue()).floatValue() <= r8) goto L40;
        if (((Number) r11.getValue()).floatValue() >= 1.0f) goto L37;
        float r23 = ((Number) r11.getValue()).floatValue() - r8;
    L38:
        AbstractC0445z0.c(r142, 0.0f, r23, this.f5524d, r7, this.f5521a);
        goto L40
    L37:
        r23 = 1.0f;
    L40:
        return C1514n.f14137a;
    L21:
        if (((Number) r102.f15612d.getValue()).floatValue() <= 0.0f) goto L23;
        float r17 = ((Number) r102.f15612d.getValue()).floatValue() + r8;
    L25:
        if (((Number) r122.getValue()).floatValue() >= 1.0f) goto L27;
        float r24 = ((Number) r122.getValue()).floatValue() - r8;
    L28:
        AbstractC0445z0.c(r142, r17, r24, this.f5524d, r7, this.f5521a);
        goto L29
    L27:
        r24 = 1.0f;
        goto L28
    L23:
        r17 = 0.0f;
        goto L25
    L11:
        if (((Number) r10.getValue()).floatValue() <= 0.0f) goto L13;
        float r18 = ((Number) r10.getValue()).floatValue() + r8;
    L14:
        AbstractC0445z0.c(r142, r18, 1.0f, this.f5524d, r7, this.f5521a);
        goto L15
    L13:
        r18 = 0.0f;
        goto L14
    L5:
        if (C1246f.b(r142.e()) > C1246f.d(r142.e())) goto L8;
        r12 = r12 + r142.f0(r7);
        goto L8
    }
}
