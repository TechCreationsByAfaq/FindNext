package P;

import S.C0488p;
import o5.C1514n;

/* renamed from: P.k0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0416k0 extends kotlin.jvm.internal.m implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f5213a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ z.j f5214b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ n1 f5215c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0.S f5216d;

    public C0416k0(boolean r12, z.j r22, n1 r32, l0.S r42) {
        this.f5213a = r12;
        this.f5214b = r22;
        this.f5215c = r32;
        this.f5216d = r42;
        super(2);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r13) {
        C0488p r8 = (C0488p) r12;
        if ((((Number) r13).intValue() & 3) == 2) goto L5;
    L8:
        C0414j0 r02 = C0414j0.f5205a;
        n1 r42 = this.f5215c;
        r02.a(this.f5213a, this.f5214b, null, r42, this.f5216d, 0.0f, 0.0f, r8, 100663296, 200);
    L10:
        return C1514n.f14137a;
    L5:
        if (r8.z() == false) goto L8;
        r8.N();
        goto L10
    }
}
