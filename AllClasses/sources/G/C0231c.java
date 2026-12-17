package G;

import S.C0464d;
import S.C0488p;
import e0.InterfaceC1006q;
import o5.C1514n;

/* renamed from: G.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0231c extends kotlin.jvm.internal.m implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1006q f2424a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f2425b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f2426c;

    public C0231c(InterfaceC1006q r12, int r22, int r32) {
        this.f2424a = r12;
        this.f2425b = r22;
        this.f2426c = r32;
        super(2);
    }

    @Override // B5.e
    public final Object invoke(Object r32, Object r42) {
        ((Number) r42).intValue();
        int r43 = C0464d.W(this.f2425b | 1);
        int r02 = this.f2426c;
        InterfaceC1006q r12 = this.f2424a;
        AbstractC0235g.b(r12, (C0488p) r32, r43, r02);
        return C1514n.f14137a;
    }
}
