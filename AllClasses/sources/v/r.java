package v;

import n0.AbstractC1390e;
import o5.C1514n;

/* loaded from: classes.dex */
public final class r extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l0.U f16070a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f16071b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f16072c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AbstractC1390e f16073d;

    public r(l0.U r12, long r22, long r42, AbstractC1390e r6) {
        this.f16070a = r12;
        this.f16071b = r22;
        this.f16072c = r42;
        this.f16073d = r6;
        super(1);
    }

    @Override // B5.c
    public final Object invoke(Object r10) {
        D0.H r02 = (D0.H) r10;
        r02.a();
        AbstractC1390e r7 = this.f16073d;
        f5.f.j(r02, this.f16070a, this.f16071b, this.f16072c, 0.0f, r7, 104);
        return C1514n.f14137a;
    }
}
