package H1;

import o5.C1514n;
import p5.AbstractC1557w;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class i extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f2774a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f2775b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AbstractC1789i f2776c;

    /* JADX WARN: Multi-variable type inference failed */
    public i(B5.e r12, InterfaceC1690d r22) {
        this.f2776c = (AbstractC1789i) r12;
        super(2, r22);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [B5.e, u5.i] */
    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        i r02 = new i(this.f2776c, r42);
        r02.f2775b = r32;
        return r02;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((i) create((b) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    /* JADX WARN: Type inference failed for: r5v5, types: [B5.e, u5.i] */
    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r52) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f2774a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        b r03 = (b) this.f2775b;
        K2.h.R(r52);
        return r03;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r52);
        b r13 = new b(AbstractC1557w.d0(((b) this.f2775b).a()), false);
        this.f2775b = r13;
        this.f2774a = 1;
        if (this.f2776c.invoke(r13, this) != r02) goto L12;
        return r02;
    L12:
        return r13;
    }
}
