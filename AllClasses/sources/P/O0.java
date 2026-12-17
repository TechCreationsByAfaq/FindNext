package P;

import o5.C1514n;

/* loaded from: classes.dex */
public final class O0 extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4932a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ T0 f4933b;

    public /* synthetic */ O0(T0 r12, int r22) {
        this.f4932a = r22;
        this.f4933b = r12;
        super(1);
    }

    @Override // B5.c
    public final Object invoke(Object r52) {
        T0 r02 = this.f4933b;
        switch(this.f4932a) {
            case 0: goto L6;
            default: goto L5;
        };
    L6:
        K0.j r53 = (K0.j) r52;
        I5.j[] r12 = K0.t.f3427a;
        K0.u r13 = K0.r.j;
        I5.j r22 = K0.t.f3427a[3];
        r13.a(r53, new K0.e());
        B.J r14 = new B.J(r02, 26);
        r53.k(K0.i.f3359t, new K0.a(null, r14));
        return C1514n.f14137a;
    L5:
        return Boolean.valueOf(kotlin.jvm.internal.l.c(((Q) r52).f4941a, r02));
    }
}
