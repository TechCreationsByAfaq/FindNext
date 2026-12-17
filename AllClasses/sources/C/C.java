package C;

import B0.a0;
import a.AbstractC0552a;
import p5.C1554t;

/* loaded from: classes.dex */
public final class C extends kotlin.jvm.internal.m implements B5.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ B.u f693a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f694b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f695c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f696d;

    public C(B.u r12, long r22, int r42, int r52) {
        this.f693a = r12;
        this.f694b = r22;
        this.f695c = r42;
        this.f696d = r52;
        super(3);
    }

    @Override // B5.f
    public final Object invoke(Object r42, Object r52, Object r6) {
        int r43 = ((Number) r42).intValue();
        int r53 = ((Number) r52).intValue();
        int r44 = r43 + this.f695c;
        long r02 = this.f694b;
        int r45 = AbstractC0552a.C(r44, r02);
        int r54 = AbstractC0552a.B(r53 + this.f696d, r02);
        C1554t r03 = C1554t.f14915a;
        a0 r12 = this.f693a.f380b;
        return r12.i(r45, r54, r03, (B5.c) r6);
    }
}
