package D1;

import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class J extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f1369a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractC1789i f1370b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0147d f1371c;

    /* JADX WARN: Multi-variable type inference failed */
    public J(B5.e r12, C0147d r22, InterfaceC1690d r32) {
        this.f1370b = (AbstractC1789i) r12;
        this.f1371c = r22;
        super(2, r32);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [B5.e, u5.i] */
    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        return new J(this.f1370b, this.f1371c, r42);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((J) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [B5.e, u5.i] */
    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r42) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f1369a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r42);
    L11:
        return r42;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r42);
        Object r43 = this.f1371c.f1446b;
        this.f1369a = 1;
        r42 = this.f1370b.invoke(r43, this);
        if (r42 != r02) goto L11;
        return r02;
    }
}
