package A;

import o5.C1514n;

/* loaded from: classes.dex */
public final class B extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ B0.O f5b;

    public /* synthetic */ B(B0.O r12, int r22) {
        this.f4a = r22;
        this.f5b = r12;
        super(1);
    }

    @Override // B5.c
    public final Object invoke(Object r8) {
        switch(this.f4a) {
            case 0: goto L27;
            case 1: goto L18;
            case 2: goto L16;
            case 3: goto L14;
            case 4: goto L12;
            case 5: goto L10;
            case 6: goto L8;
            case 7: goto L6;
            default: goto L4;
        };
    L4:
        B0.N.f((B0.N) r8, this.f5b, 0, 0);
        return C1514n.f14137a;
    L6:
        B0.N.f((B0.N) r8, this.f5b, 0, 0);
        return C1514n.f14137a;
    L8:
        B0.N.d((B0.N) r8, this.f5b, 0, 0);
        return C1514n.f14137a;
    L10:
        B0.N.f((B0.N) r8, this.f5b, 0, 0);
        return C1514n.f14137a;
    L12:
        B0.N.g((B0.N) r8, this.f5b, 0, 0);
        return C1514n.f14137a;
    L14:
        B0.N.f((B0.N) r8, this.f5b, 0, 0);
        return C1514n.f14137a;
    L16:
        B0.N.f((B0.N) r8, this.f5b, 0, 0);
        return C1514n.f14137a;
    L18:
        B0.N r82 = (B0.N) r8;
        Y0.k r02 = r82.b();
        Y0.k r12 = Y0.k.f7360a;
        B0.O r22 = this.f5b;
        if (r02 != r12) goto L21;
    L24:
        B0.N.a(r82, r22);
        r22.a0(Y0.h.c(0, r22.f427e), 0.0f, null);
    L26:
        return C1514n.f14137a;
    L21:
        if (r82.c() == 0) goto L24;
        int r03 = r82.c() - r22.f423a;
        int r13 = (int) 0;
        long r04 = D5.b.a(r03 - r13, r13);
        B0.N.a(r82, r22);
        r22.a0(Y0.h.c(r04, r22.f427e), 0.0f, null);
        goto L26
    L27:
        B0.N.f((B0.N) r8, this.f5b, 0, 0);
        return C1514n.f14137a;
    }
}
