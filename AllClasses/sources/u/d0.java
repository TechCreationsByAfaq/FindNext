package u;

import S.C0464d;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class d0 extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public float f15724a;

    /* renamed from: b, reason: collision with root package name */
    public int f15725b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f15726c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f15727d;

    public d0(f0 r12, InterfaceC1690d r22) {
        this.f15727d = r12;
        super(2, r22);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        d0 r02 = new d0(this.f15727d, r42);
        r02.f15726c = r32;
        return r02;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((d0) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r6) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f15725b;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        float r13 = this.f15724a;
        L5.D r32 = (L5.D) this.f15726c;
        K2.h.R(r6);
    L10:
        if (L5.F.s(r32) == false) goto L15;
        Q.j r62 = new Q.j(this.f15727d, r13);
        this.f15726c = r32;
        this.f15724a = r13;
        this.f15725b = 1;
        if (C0464d.H(getContext()).b(r62, this) != r02) goto L10;
        return r02;
    L15:
        return C1514n.f14137a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r6);
        L5.D r63 = (L5.D) this.f15726c;
        r13 = AbstractC1751d.k(r63.d());
        r32 = r63;
        goto L10
    }
}
