package P5;

import L5.D;
import O5.InterfaceC0383i;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class k extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f5623a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n f5624b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0383i f5625c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f5626d;

    public k(n r12, InterfaceC0383i r22, Object r32, InterfaceC1690d r42) {
        this.f5624b = r12;
        this.f5625c = r22;
        this.f5626d = r32;
        super(2, r42);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r42, InterfaceC1690d r52) {
        InterfaceC0383i r02 = this.f5625c;
        Object r12 = this.f5626d;
        return new k(this.f5624b, r02, r12, r52);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((k) create((D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [B5.f, u5.i] */
    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r42) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f5623a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r42);
    L12:
        return C1514n.f14137a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r42);
        ?? r43 = this.f5624b.f5636e;
        this.f5623a = 1;
        if (r43.invoke(this.f5625c, this.f5626d, this) != r02) goto L12;
        return r02;
    }
}
