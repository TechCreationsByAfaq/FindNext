package O5;

import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class r extends AbstractC1789i implements B5.f {

    /* renamed from: a, reason: collision with root package name */
    public int f4737a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ InterfaceC0383i f4738b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f4739c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f4740d;

    public r(x r12, InterfaceC1690d r22) {
        this.f4740d = r12;
        super(3, r22);
    }

    @Override // B5.f
    public final Object invoke(Object r32, Object r42, Object r52) {
        x r12 = this.f4740d;
        r r02 = new r(r12, (InterfaceC1690d) r52);
        r02.f4738b = (InterfaceC0383i) r32;
        r02.f4739c = r42;
        return r02.invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r52) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f4737a;
        if (r12 == 0) goto L10;
        if (r12 == 1) goto L9;
        if (r12 != 2) goto L8;
        K2.h.R(r52);
    L17:
        return C1514n.f14137a;
    L8:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L9:
        InterfaceC0383i r13 = this.f4738b;
        K2.h.R(r52);
    L13:
        this.f4738b = null;
        this.f4737a = 2;
        if (r13.b(r52, this) != r02) goto L17;
        return r02;
    L10:
        K2.h.R(r52);
        r13 = this.f4738b;
        Object r53 = this.f4739c;
        this.f4738b = r13;
        this.f4737a = 1;
        r52 = this.f4740d.invoke(r53, this);
        if (r52 != r02) goto L13;
        return r02;
    }
}
