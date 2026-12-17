package x;

import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* renamed from: x.r0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1901r0 extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f16637a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f16638b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1903s0 f16639c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AbstractC1789i f16640d;

    /* JADX WARN: Multi-variable type inference failed */
    public C1901r0(C1903s0 r12, B5.e r22, InterfaceC1690d r32) {
        this.f16639c = r12;
        this.f16640d = (AbstractC1789i) r22;
        super(2, r32);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [B5.e, u5.i] */
    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r42, InterfaceC1690d r52) {
        ?? r12 = this.f16640d;
        C1901r0 r02 = new C1901r0(this.f16639c, r12, r52);
        r02.f16638b = r42;
        return r02;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((C1901r0) create((U) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    /* JADX WARN: Type inference failed for: r4v3, types: [B5.e, u5.i] */
    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r42) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f16637a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r42);
    L12:
        return C1514n.f14137a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r42);
        U r43 = (U) this.f16638b;
        C1903s0 r13 = this.f16639c;
        r13.f16648h = r43;
        this.f16637a = 1;
        if (this.f16640d.invoke(r13.f16649i, this) != r02) goto L12;
        return r02;
    }
}
