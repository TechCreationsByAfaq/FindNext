package Q;

import S.C0464d;
import S.C0488p;
import o5.C1514n;

/* loaded from: classes.dex */
public final class q extends kotlin.jvm.internal.m implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f5722a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ B5.e f5723b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f5724c;

    public q(long r12, B5.e r32, int r42) {
        this.f5722a = r12;
        this.f5723b = r32;
        this.f5724c = r42;
        super(2);
    }

    @Override // B5.e
    public final Object invoke(Object r42, Object r52) {
        ((Number) r52).intValue();
        int r53 = C0464d.W(this.f5724c | 1);
        long r02 = this.f5722a;
        B5.e r22 = this.f5723b;
        t.c(r02, r22, (C0488p) r42, r53);
        return C1514n.f14137a;
    }
}
