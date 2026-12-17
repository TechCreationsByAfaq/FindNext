package G;

import A.C0023q;
import K.InterfaceC0271l;
import P.w1;
import P.x1;
import S.C0464d;
import S.C0488p;
import e0.InterfaceC1006q;
import o5.C1514n;

/* renamed from: G.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0229b extends kotlin.jvm.internal.m implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2418a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f2419b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2420c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f2421d;

    public C0229b(long r22, A.h0 r42, a0.a r52) {
        this.f2418a = 1;
        this.f2419b = r22;
        this.f2420c = r42;
        this.f2421d = r52;
        super(2);
    }

    @Override // B5.e
    public final Object invoke(Object r8, Object r9) {
        switch(this.f2418a) {
            case 0: goto L13;
            default: goto L4;
        };
    L4:
        C0488p r52 = (C0488p) r8;
        if ((((Number) r9).intValue() & 3) == 2) goto L7;
    L10:
        M0.J r32 = ((w1) r52.k(x1.f5513a)).f5498m;
        a0.a r92 = (a0.a) this.f2421d;
        a0.a r42 = a0.f.b(1327513942, new C0023q((A.h0) this.f2420c, r92, 10), r52);
        Q.c.a(this.f2419b, r32, r42, r52, 384);
    L12:
        return C1514n.f14137a;
    L7:
        if (r52.z() == false) goto L10;
        r52.N();
        goto L12
    L13:
        C0488p r43 = (C0488p) r8;
        ((Number) r9).intValue();
        int r53 = C0464d.W(1);
        long r22 = this.f2419b;
        AbstractC0235g.a((InterfaceC0271l) this.f2420c, (InterfaceC1006q) this.f2421d, r22, r43, r53);
        return C1514n.f14137a;
    }

    public C0229b(InterfaceC0271l r12, InterfaceC1006q r22, long r32, int r52) {
        this.f2418a = 0;
        this.f2420c = r12;
        this.f2421d = r22;
        this.f2419b = r32;
        super(2);
    }
}
