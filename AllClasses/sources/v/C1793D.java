package v;

import G.C0241m;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* renamed from: v.D, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1793D extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f15905a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1794E f15906b;

    public C1793D(C1794E r12, InterfaceC1690d r22) {
        this.f15906b = r12;
        super(2, r22);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r22, InterfaceC1690d r32) {
        return new C1793D(this.f15906b, r32);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((C1793D) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r10) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f15905a;
        if (r12 == 0) goto L9;
        if (r12 != 1) goto L8;
        K2.h.R(r10);
        return C1514n.f14137a;
    L8:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L9:
        K2.h.R(r10);
        kotlin.jvm.internal.v r42 = new kotlin.jvm.internal.v();
        kotlin.jvm.internal.v r52 = new kotlin.jvm.internal.v();
        kotlin.jvm.internal.v r6 = new kotlin.jvm.internal.v();
        C1794E r7 = this.f15906b;
        O5.G r102 = r7.f15907s.f17128a;
        C0241m r13 = new C0241m(r42, r52, r6, r7, 2);
        this.f15905a = 1;
        r102.getClass();
        O5.G.i(r102, r13, this);
        return r02;
    }
}
