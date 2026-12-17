package G;

import S.C0464d;
import S.C0488p;
import o5.C1514n;

/* loaded from: classes.dex */
public final class D extends kotlin.jvm.internal.m implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ K.O f2336a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f2337b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f2338c;

    public D(K.O r12, boolean r22, int r32) {
        this.f2336a = r12;
        this.f2337b = r22;
        this.f2338c = r32;
        super(2);
    }

    @Override // B5.e
    public final Object invoke(Object r32, Object r42) {
        ((Number) r42).intValue();
        int r43 = C0464d.W(this.f2338c | 1);
        K.O r02 = this.f2336a;
        boolean r12 = this.f2337b;
        T.f(r02, r12, (C0488p) r32, r43);
        return C1514n.f14137a;
    }
}
