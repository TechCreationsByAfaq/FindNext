package K;

import E0.A0;
import E0.i1;
import S.C0464d;
import S.C0479k0;
import S.C0488p;
import e0.InterfaceC1006q;
import o5.C1514n;

/* renamed from: K.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0262c extends kotlin.jvm.internal.m implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i1 f3243a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f3244b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f3245c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1006q f3246d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0271l f3247e;

    public C0262c(i1 r12, long r22, boolean r42, InterfaceC1006q r52, InterfaceC0271l r6) {
        this.f3243a = r12;
        this.f3244b = r22;
        this.f3245c = r42;
        this.f3246d = r52;
        this.f3247e = r6;
        super(2);
    }

    @Override // B5.e
    public final Object invoke(Object r8, Object r9) {
        C0488p r82 = (C0488p) r8;
        if ((((Number) r9).intValue() & 3) == 2) goto L5;
    L8:
        C0479k0 r92 = A0.f1715q.a(this.f3243a);
        InterfaceC1006q r42 = this.f3246d;
        InterfaceC0271l r52 = this.f3247e;
        C0464d.a(r92, a0.f.b(-1426434671, new C0261b(this.f3244b, this.f3245c, r42, r52), r82), r82, 56);
    L10:
        return C1514n.f14137a;
    L5:
        if (r82.z() == false) goto L8;
        r82.N();
        goto L10
    }
}
