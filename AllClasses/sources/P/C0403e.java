package P;

import S.C0488p;
import o5.C1514n;

/* renamed from: P.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0403e extends kotlin.jvm.internal.m implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a0.a f5082a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a0.a f5083b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l0.S f5084c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f5085d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f5086e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f5087f;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ long f5088l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ long f5089m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ a0.a f5090n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ a0.a f5091o;

    public C0403e(a0.a r12, a0.a r22, l0.S r32, long r42, float r6, long r7, long r9, long r11, a0.a r13, a0.a r14) {
        this.f5082a = r12;
        this.f5083b = r22;
        this.f5084c = r32;
        this.f5085d = r42;
        this.f5086e = r6;
        this.f5087f = r7;
        this.f5088l = r9;
        this.f5089m = r11;
        this.f5090n = r13;
        this.f5091o = r14;
        super(2);
    }

    @Override // B5.e
    public final Object invoke(Object r20, Object r21) {
        C0488p r15 = (C0488p) r20;
        if ((((Number) r21).intValue() & 3) == 2) goto L5;
    L8:
        a0.a r22 = this.f5091o;
        a0.a r12 = a0.f.b(1163543932, new C0401d(this.f5090n, r22, 1), r15);
        int r23 = R.b.f6037a;
        long r9 = I.d(26, r15);
        long r11 = this.f5087f;
        long r13 = this.f5088l;
        AbstractC0409h.a(r12, null, this.f5082a, this.f5083b, this.f5084c, this.f5085d, this.f5086e, r9, r11, r13, this.f5089m, r15, 6);
    L10:
        return C1514n.f14137a;
    L5:
        if (r15.z() == false) goto L8;
        r15.N();
        goto L10
    }
}
