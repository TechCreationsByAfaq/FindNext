package O;

import O5.G;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class v extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f4439a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f4440b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ w f4441c;

    public v(w r12, InterfaceC1690d r22) {
        this.f4441c = r12;
        super(2, r22);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        v r02 = new v(this.f4441c, r42);
        r02.f4440b = r32;
        return r02;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((v) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r7) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f4439a;
        if (r12 == 0) goto L9;
        if (r12 != 1) goto L8;
        K2.h.R(r7);
        return C1514n.f14137a;
    L8:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L9:
        K2.h.R(r7);
        L5.D r72 = (L5.D) this.f4440b;
        w r13 = this.f4441c;
        G r32 = r13.f4444s.f17128a;
        K.E r42 = new K.E(2, r13, r72);
        this.f4439a = 1;
        r32.getClass();
        G.i(r32, r42, this);
        return r02;
    }
}
