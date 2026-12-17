package Q;

import M0.J;
import S.C0464d;
import S.C0488p;
import o5.C1514n;

/* loaded from: classes.dex */
public final class i extends kotlin.jvm.internal.m implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5680a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f5681b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ J f5682c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ B5.e f5683d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f5684e;

    public /* synthetic */ i(long r12, J r32, B5.e r42, int r52, int r6) {
        this.f5680a = r6;
        this.f5681b = r12;
        this.f5682c = r32;
        this.f5683d = r42;
        this.f5684e = r52;
        super(2);
    }

    @Override // B5.e
    public final Object invoke(Object r8, Object r9) {
        switch(this.f5680a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        C0488p r52 = (C0488p) r8;
        ((Number) r9).intValue();
        int r6 = C0464d.W(this.f5684e | 1);
        J r32 = this.f5682c;
        B5.e r42 = this.f5683d;
        t.b(this.f5681b, r32, r42, r52, r6);
        return C1514n.f14137a;
    L6:
        C0488p r43 = (C0488p) r8;
        ((Number) r9).intValue();
        int r53 = C0464d.W(this.f5684e | 1);
        J r22 = this.f5682c;
        B5.e r33 = this.f5683d;
        c.a(this.f5681b, r22, r33, r43, r53);
        return C1514n.f14137a;
    }
}
