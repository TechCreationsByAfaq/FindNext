package u;

import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* renamed from: u.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1752e extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f15728a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f15729b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1750c f15730c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ S.X f15731d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ S.X f15732e;

    public C1752e(Object r12, C1750c r22, S.X r32, S.X r42, InterfaceC1690d r52) {
        this.f15729b = r12;
        this.f15730c = r22;
        this.f15731d = r32;
        this.f15732e = r42;
        super(2, r52);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r7, InterfaceC1690d r8) {
        S.X r32 = this.f15731d;
        S.X r42 = this.f15732e;
        return new C1752e(this.f15729b, this.f15730c, r32, r42, r8);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((C1752e) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r52) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f15728a;
        C1750c r22 = this.f15730c;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r52);
    L13:
        int r53 = AbstractC1754g.f15748a;
        B5.c r54 = (B5.c) this.f15732e.getValue();
        if (r54 == null) goto L17;
        r54.invoke(r22.c());
    L17:
        return C1514n.f14137a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r52);
        Object r55 = r22.f15700e.getValue();
        Object r13 = this.f15729b;
        if (kotlin.jvm.internal.l.c(r13, r55) == true) goto L17;
        int r56 = AbstractC1754g.f15748a;
        InterfaceC1759l r57 = (InterfaceC1759l) this.f15731d.getValue();
        this.f15728a = 1;
        if (C1750c.b(r22, r13, r57, this) != r02) goto L13;
        return r02;
    }
}
