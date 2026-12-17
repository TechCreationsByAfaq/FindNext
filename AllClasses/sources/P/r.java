package P;

import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u.C1750c;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class r extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f5387a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1750c f5388b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f5389c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f5390d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0430s f5391e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z.i f5392f;

    public r(C1750c r12, float r22, boolean r32, C0430s r42, z.i r52, InterfaceC1690d r6) {
        this.f5388b = r12;
        this.f5389c = r22;
        this.f5390d = r32;
        this.f5391e = r42;
        this.f5392f = r52;
        super(2, r6);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r8, InterfaceC1690d r9) {
        C0430s r42 = this.f5391e;
        z.i r52 = this.f5392f;
        return new r(this.f5388b, this.f5389c, this.f5390d, r42, r52, r9);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((r) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r8) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f5387a;
        if (r12 == 0) goto L10;
        if (r12 == 1) goto L9;
        if (r12 == 2) goto L9;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L9:
        K2.h.R(r8);
    L31:
        return C1514n.f14137a;
    L10:
        K2.h.R(r8);
        C1750c r82 = this.f5388b;
        float r13 = ((Y0.e) r82.f15700e.getValue()).f7350a;
        float r42 = this.f5389c;
        if (Y0.e.a(r13, r42) == true) goto L31;
        if (this.f5390d == true) goto L17;
        Y0.e r14 = new Y0.e(r42);
        this.f5387a = 1;
        if (r82.d(r14, this) != r02) goto L31;
        return r02;
    L17:
        float r15 = ((Y0.e) r82.f15700e.getValue()).f7350a;
        C0430s r32 = this.f5391e;
        if (Y0.e.a(r15, r32.f5400b) == false) goto L21;
        z.i r16 = new z.l(0);
    L27:
        this.f5387a = 2;
        if (Q.e.a(r82, r42, r16, this.f5392f, this) != r02) goto L31;
        return r02;
    L21:
        if (Y0.e.a(r15, r32.f5402d) == false) goto L24;
        r16 = new z.g();
        goto L27
    L24:
        if (Y0.e.a(r15, r32.f5401c) == false) goto L26;
        r16 = new z.d();
        goto L27
    L26:
        r16 = null;
        goto L27
    }
}
