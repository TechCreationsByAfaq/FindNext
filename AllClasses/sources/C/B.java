package C;

import e0.C0991b;
import e0.C0996g;
import e0.C0997h;
import s5.AbstractC1693g;
import x.EnumC1865P;

/* loaded from: classes.dex */
public final class B extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f686a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ B.u f687b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f688c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ A f689d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f690e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C0997h f691f;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f692l;

    public /* synthetic */ B(B.u r12, long r22, A r42, long r52, C0997h r7, int r8, int r9) {
        this.f686a = r9;
        this.f687b = r12;
        this.f688c = r22;
        this.f689d = r42;
        this.f690e = r52;
        this.f691f = r7;
        this.f692l = r8;
        super(1);
    }

    @Override // B5.c
    public final Object invoke(Object r14) {
        switch(this.f686a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        int r12 = ((Number) r14).intValue();
        B.u r02 = this.f687b;
        Y0.k r10 = r02.f380b.getLayoutDirection();
        EnumC1865P r7 = EnumC1865P.f16472b;
        C0996g r8 = C0991b.f11153s;
        C0997h r9 = this.f691f;
        return AbstractC1693g.B(r02, r12, this.f688c, this.f689d, this.f690e, r7, r8, r9, r10, false, this.f692l);
    L6:
        int r13 = ((Number) r14).intValue();
        B.u r03 = this.f687b;
        Y0.k r102 = r03.f380b.getLayoutDirection();
        EnumC1865P r72 = EnumC1865P.f16472b;
        C0996g r82 = C0991b.f11153s;
        C0997h r92 = this.f691f;
        return AbstractC1693g.B(r03, r13, this.f688c, this.f689d, this.f690e, r72, r82, r92, r102, false, this.f692l);
    }
}
