package P;

import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u.C1750c;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class J0 extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f4901a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1750c f4902b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f4903c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f4904d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z.i f4905e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ S.X f4906f;

    public J0(C1750c r12, float r22, boolean r32, z.i r42, S.X r52, InterfaceC1690d r6) {
        this.f4902b = r12;
        this.f4903c = r22;
        this.f4904d = r32;
        this.f4905e = r42;
        this.f4906f = r52;
        super(2, r6);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r8, InterfaceC1690d r9) {
        float r22 = this.f4903c;
        boolean r32 = this.f4904d;
        return new J0(this.f4902b, r22, r32, this.f4905e, this.f4906f, r9);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((J0) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r8) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f4901a;
        z.i r22 = this.f4905e;
        S.X r32 = this.f4906f;
        if (r12 == 0) goto L10;
        if (r12 == 1) goto L9;
        if (r12 == 2) goto L9;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L9:
        K2.h.R(r8);
    L20:
        r32.setValue(r22);
    L22:
        return C1514n.f14137a;
    L10:
        K2.h.R(r8);
        C1750c r82 = this.f4902b;
        float r13 = ((Y0.e) r82.f15700e.getValue()).f7350a;
        float r6 = this.f4903c;
        if (Y0.e.a(r13, r6) == true) goto L22;
        if (this.f4904d == true) goto L17;
        Y0.e r14 = new Y0.e(r6);
        this.f4901a = 1;
        if (r82.d(r14, this) != r02) goto L20;
        return r02;
    L17:
        z.i r15 = (z.i) r32.getValue();
        this.f4901a = 2;
        if (Q.e.a(r82, r6, r15, r22, this) != r02) goto L20;
        return r02;
    }
}
