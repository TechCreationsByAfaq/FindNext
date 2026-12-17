package m0;

import d4.AbstractC0984a;

/* renamed from: m0.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1349p extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13371a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1350q f13372b;

    public /* synthetic */ C1349p(C1350q r12, int r22) {
        this.f13371a = r22;
        this.f13372b = r12;
        super(1);
    }

    @Override // B5.c
    public final Object invoke(Object r10) {
        switch(this.f13371a) {
            case 0: goto L6;
            default: goto L5;
        };
    L6:
        double r02 = ((Number) r10).doubleValue();
        return Double.valueOf(this.f13372b.f13382n.c(AbstractC0984a.u(r02, r10.f13375e, r10.f13376f)));
    L5:
        return Double.valueOf(AbstractC0984a.u(this.f13372b.f13379k.c(((Number) r10).doubleValue()), r10.f13375e, r10.f13376f));
    }
}
