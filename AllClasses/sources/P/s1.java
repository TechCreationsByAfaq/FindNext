package P;

import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u.C1750c;
import u.C1757j;
import u.InterfaceC1759l;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class s1 extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f5417a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v1 f5418b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f5419c;

    public s1(v1 r12, float r22, InterfaceC1690d r32) {
        this.f5418b = r12;
        this.f5419c = r22;
        super(2, r32);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        return new s1(this.f5418b, this.f5419c, r42);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((s1) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r6) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f5417a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r6);
    L17:
        C1757j r62 = (C1757j) r6;
    L19:
        return C1514n.f14137a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r6);
        v1 r63 = this.f5418b;
        C1750c r13 = r63.f5469w;
        if (r13 == null) goto L19;
        Float r32 = new Float(this.f5419c);
        if (r63.f5467u == false) goto L13;
        InterfaceC1759l r64 = androidx.compose.material3.a.f9044f;
    L14:
        this.f5417a = 1;
        r6 = C1750c.b(r13, r32, r64, this);
        if (r6 != r02) goto L17;
        return r02;
    L13:
        r64 = androidx.compose.material3.a.g;
        goto L14
    }
}
