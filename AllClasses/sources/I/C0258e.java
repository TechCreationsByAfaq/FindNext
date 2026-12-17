package I;

import E0.C0188g0;
import G.h0;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* renamed from: I.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0258e extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f2875a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f2876b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h0 f2877c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0259f f2878d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x f2879e;

    public C0258e(h0 r12, C0259f r22, x r32, InterfaceC1690d r42) {
        this.f2877c = r12;
        this.f2878d = r22;
        this.f2879e = r32;
        super(2, r42);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r52, InterfaceC1690d r6) {
        x r12 = this.f2879e;
        C0258e r02 = new C0258e(this.f2877c, this.f2878d, r12, r6);
        r02.f2876b = r52;
        return r02;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        ((C0258e) create((C0188g0) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
        return EnumC1740a.f15587a;
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r10) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f2875a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L6;
        K2.h.R(r10);
    L12:
        throw new I0.f();
    L6:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r10);
        C0257d r102 = new C0257d((C0188g0) this.f2876b, this.f2877c, this.f2878d, this.f2879e, null);
        this.f2875a = 1;
        if (L5.F.h(r102, this) != r02) goto L12;
        return r02;
    }
}
