package u;

import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* renamed from: u.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1749b extends AbstractC1789i implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1750c f15692a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f15693b;

    public C1749b(C1750c r12, Object r22, InterfaceC1690d r32) {
        this.f15692a = r12;
        this.f15693b = r22;
        super(1, r32);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(InterfaceC1690d r42) {
        return new C1749b(this.f15692a, this.f15693b, r42);
    }

    @Override // B5.c
    public final Object invoke(Object r22) {
        C1749b r23 = (C1749b) create((InterfaceC1690d) r22);
        C1514n r02 = C1514n.f14137a;
        r23.invokeSuspend(r02);
        return r02;
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r42) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        K2.h.R(r42);
        C1750c r43 = this.f15692a;
        C1760m r03 = r43.f15698c;
        r03.f15791c.d();
        r03.f15792d = Long.MIN_VALUE;
        Boolean r04 = Boolean.FALSE;
        r43.f15699d.setValue(r04);
        Object r05 = C1750c.a(r43, this.f15693b);
        r43.f15698c.f15790b.setValue(r05);
        r43.f15700e.setValue(r05);
        return C1514n.f14137a;
    }
}
