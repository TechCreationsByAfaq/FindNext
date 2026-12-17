package m0;

import d4.AbstractC0984a;

/* renamed from: m0.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1346m implements InterfaceC1342i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13365a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1350q f13366b;

    public /* synthetic */ C1346m(C1350q r12, int r22) {
        this.f13365a = r22;
        this.f13366b = r12;
    }

    @Override // m0.InterfaceC1342i
    public final double c(double r10) {
        switch(this.f13365a) {
            case 0: goto L7;
            default: goto L5;
        };
    L5:
        return this.f13366b.f13382n.c(AbstractC0984a.u(r10, r0.f13375e, r0.f13376f));
    L7:
        return AbstractC0984a.u(this.f13366b.f13379k.c(r10), r0.f13375e, r0.f13376f);
    }
}
