package P;

import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class u1 extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f5448a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v1 f5449b;

    public u1(v1 r12, InterfaceC1690d r22) {
        this.f5449b = r12;
        super(2, r22);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r22, InterfaceC1690d r32) {
        return new u1(this.f5449b, r32);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((u1) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r7) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f5448a;
        if (r12 == 0) goto L9;
        if (r12 != 1) goto L8;
        K2.h.R(r7);
        return C1514n.f14137a;
    L8:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L9:
        K2.h.R(r7);
        kotlin.jvm.internal.v r72 = new kotlin.jvm.internal.v();
        v1 r13 = this.f5449b;
        O5.G r32 = r13.f5465s.f17128a;
        K.E r42 = new K.E(5, r72, r13);
        this.f5448a = 1;
        r32.getClass();
        O5.G.i(r32, r42, this);
        return r02;
    }
}
