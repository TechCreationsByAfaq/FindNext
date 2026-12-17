package D0;

import o5.C1514n;

/* loaded from: classes.dex */
public final class J extends kotlin.jvm.internal.m implements B5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ N f1094a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j0 f1095b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f1096c;

    public J(N r12, j0 r22, long r32) {
        this.f1094a = r12;
        this.f1095b = r22;
        this.f1096c = r32;
        super(0);
    }

    @Override // B5.a
    public final Object invoke() {
        N r02 = this.f1094a;
        B0.N r22 = null;
        if (AbstractC0124f.r(r02.f1146a) == false) goto L7;
        d0 r12 = r02.a().f1244s;
        if (r12 == null) goto L12;
        r22 = r12.f1174n;
    L12:
        if (r22 != null) goto L14;
        r22 = ((E0.B) this.f1095b).getPlacementScope();
    L14:
        S r03 = r02.a().B0();
        kotlin.jvm.internal.l.d(r03);
        B0.N.e(r22, r03, this.f1096c);
        return C1514n.f14137a;
    L7:
        d0 r13 = r02.a().f1244s;
        if (r13 == null) goto L12;
        S r14 = r13.B0();
        if (r14 == null) goto L12;
        r22 = r14.f1174n;
        goto L12
    }
}
