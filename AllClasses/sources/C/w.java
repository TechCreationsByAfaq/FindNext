package C;

import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class w extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f873a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0102d f874b;

    public w(C0102d r12, InterfaceC1690d r22) {
        this.f874b = r12;
        super(2, r22);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r22, InterfaceC1690d r32) {
        return new w(this.f874b, r32);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((w) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r6) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f873a;
        C1514n r22 = C1514n.f14137a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r6);
    L16:
        return r22;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r6);
        this.f873a = 1;
        float r62 = S.f783a;
        C0102d r63 = this.f874b;
        if ((r63.j() + 1) >= r63.l()) goto L13;
        Object r64 = N.g(r63, r63.j() + 1, null, this, 6);
        if (r64 != r02) goto L13;
    L14:
        if (r64 != r02) goto L16;
        return r02;
    L13:
        r64 = r22;
        goto L14
    }
}
