package P;

import S.C0464d;
import S.C0488p;
import e0.C1003n;
import o5.C1514n;

/* renamed from: P.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0411i extends kotlin.jvm.internal.m implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5158a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1003n f5159b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ u.N f5160c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ S.X f5161d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v.w0 f5162e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l0.S f5163f;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ long f5164l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ float f5165m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ float f5166n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ a0.a f5167o;

    public C0411i(C1003n r22, u.N r32, S.X r42, v.w0 r52, l0.S r6, long r7, float r9, float r10, a0.a r11) {
        this.f5158a = 0;
        this.f5159b = r22;
        this.f5160c = r32;
        this.f5161d = r42;
        this.f5162e = r52;
        this.f5163f = r6;
        this.f5164l = r7;
        this.f5165m = r9;
        this.f5166n = r10;
        this.f5167o = r11;
        super(2);
    }

    @Override // B5.e
    public final Object invoke(Object r14, Object r15) {
        switch(this.f5158a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        ((Number) r15).intValue();
        int r12 = C0464d.W(385);
        a0.a r10 = this.f5167o;
        u.N r22 = this.f5160c;
        float r8 = this.f5165m;
        float r9 = this.f5166n;
        C1003n r13 = this.f5159b;
        S.X r32 = this.f5161d;
        v.w0 r42 = this.f5162e;
        l0.S r52 = this.f5163f;
        long r6 = this.f5164l;
        AbstractC0406f0.a(r13, r22, r32, r42, r52, r6, r8, r9, r10, (C0488p) r14, r12);
        return C1514n.f14137a;
    L6:
        C0488p r102 = (C0488p) r14;
        if ((((Number) r15).intValue() & 3) == 2) goto L9;
    L12:
        u.N r16 = this.f5160c;
        a0.a r92 = this.f5167o;
        AbstractC0406f0.a(this.f5159b, r16, this.f5161d, this.f5162e, this.f5163f, this.f5164l, this.f5165m, this.f5166n, r92, r102, 384);
    L14:
        return C1514n.f14137a;
    L9:
        if (r102.z() == false) goto L12;
        r102.N();
        goto L14
    }

    public C0411i(C1003n r12, u.N r22, S.X r32, v.w0 r42, l0.S r52, long r6, float r8, float r9, a0.a r10, int r11) {
        this.f5158a = 1;
        this.f5159b = r12;
        this.f5160c = r22;
        this.f5161d = r32;
        this.f5162e = r42;
        this.f5163f = r52;
        this.f5164l = r6;
        this.f5165m = r8;
        this.f5166n = r9;
        this.f5167o = r10;
        super(2);
    }
}
