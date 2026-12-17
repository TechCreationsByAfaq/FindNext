package P;

import S.C0488p;
import o5.C1514n;

/* loaded from: classes.dex */
public final class D extends kotlin.jvm.internal.m implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ H0 f4797a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f4798b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f4799c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0.a f4800d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ M0.J f4801e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f4802f;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ A.h0 f4803l;

    public D(H0 r12, boolean r22, boolean r32, a0.a r42, M0.J r52, float r6, A.h0 r7) {
        this.f4797a = r12;
        this.f4798b = r22;
        this.f4799c = r32;
        this.f4800d = r42;
        this.f4801e = r52;
        this.f4802f = r6;
        this.f4803l = r7;
        super(2);
    }

    @Override // B5.e
    public final Object invoke(Object r13, Object r14) {
        C0488p r10 = (C0488p) r13;
        if ((((Number) r14).intValue() & 3) == 2) goto L5;
    L8:
        H0 r132 = this.f4797a;
        boolean r142 = this.f4798b;
        boolean r02 = this.f4799c;
        if (r142 == true) goto L12;
        long r12 = r132.f4889f;
    L11:
        long r22 = r12;
        if (r142 == true) goto L17;
        long r42 = r132.g;
    L20:
        if (r142 == true) goto L23;
        long r133 = r132.f4890h;
    L22:
        long r6 = r133;
        a0.a r03 = this.f4800d;
        A.h0 r9 = this.f4803l;
        F.c(r03, this.f4801e, r22, r42, r6, this.f4802f, r9, r10, 0);
    L28:
        return C1514n.f14137a;
    L23:
        if (r02 == true) goto L25;
        r133 = r132.f4887d;
        goto L22
    L25:
        r133 = r132.f4894m;
        goto L22
    L17:
        if (r02 == true) goto L19;
        r42 = r132.f4886c;
        goto L20
    L19:
        r42 = r132.f4893l;
        goto L20
    L12:
        if (r02 == true) goto L14;
        r12 = r132.f4885b;
        goto L11
    L14:
        r12 = r132.f4892k;
        goto L11
    L5:
        if (r10.z() == false) goto L8;
        r10.N();
        goto L28
    }
}
