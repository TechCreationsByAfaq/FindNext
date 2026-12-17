package P;

import S.C0464d;
import S.C0488p;
import S.C0501x;
import l0.C1292u;
import o5.C1514n;

/* renamed from: P.e0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0404e0 extends kotlin.jvm.internal.m implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0402d0 f5092a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f5093b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a0.a f5094c;

    public C0404e0(C0402d0 r12, boolean r22, a0.a r32) {
        this.f5092a = r12;
        this.f5093b = r22;
        this.f5094c = r32;
        super(2);
    }

    @Override // B5.e
    public final Object invoke(Object r52, Object r6) {
        C0488p r53 = (C0488p) r52;
        if ((((Number) r6).intValue() & 3) == 2) goto L5;
    L8:
        r53.T(1264683960);
        r53.p(false);
        C0501x r62 = M.f4922a;
        boolean r02 = this.f5093b;
        C0402d0 r12 = this.f5092a;
        if (r02 == false) goto L11;
        long r03 = r12.f5070a;
    L12:
        C0464d.a(r62.a(new C1292u(r03)), a0.f.b(-1728894036, new A.I(this.f5094c, 6, 0), r53), r53, 56);
    L14:
        return C1514n.f14137a;
    L11:
        r03 = r12.f5073d;
        goto L12
    L5:
        if (r53.z() == false) goto L8;
        r53.N();
        goto L14
    }
}
