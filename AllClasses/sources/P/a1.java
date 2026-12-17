package P;

import S.C0464d;
import S.C0479k0;
import S.C0488p;
import o5.C1514n;

/* loaded from: classes.dex */
public final class a1 extends kotlin.jvm.internal.m implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a0.a f5023a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a0.a f5024b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a0.a f5025c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f5026d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f5027e;

    public a1(a0.a r12, a0.a r22, a0.a r32, long r42, long r6) {
        this.f5023a = r12;
        this.f5024b = r22;
        this.f5025c = r32;
        this.f5026d = r42;
        this.f5027e = r6;
        super(2);
    }

    @Override // B5.e
    public final Object invoke(Object r11, Object r12) {
        C0488p r112 = (C0488p) r11;
        if ((((Number) r12).intValue() & 3) == 2) goto L5;
    L8:
        M0.J r122 = x1.a(R.p.f6140e, r112);
        M0.J r52 = x1.a(10, r112);
        C0479k0 r123 = r1.f5398a.a(r122);
        a0.a r32 = this.f5024b;
        long r6 = this.f5026d;
        long r8 = this.f5027e;
        C0464d.a(r123, a0.f.b(835891690, new Z0(this.f5023a, r32, this.f5025c, r52, r6, r8), r112), r112, 56);
    L10:
        return C1514n.f14137a;
    L5:
        if (r112.z() == false) goto L8;
        r112.N();
        goto L10
    }
}
