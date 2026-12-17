package a2;

import d4.AbstractC0984a;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* renamed from: a2.p0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0615p0 extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f8495a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Long f8496b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c0.t f8497c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f8498d;

    public C0615p0(Long r12, c0.t r22, String r32, InterfaceC1690d r42) {
        this.f8496b = r12;
        this.f8497c = r22;
        this.f8498d = r32;
        super(2, r42);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r42, InterfaceC1690d r52) {
        c0.t r02 = this.f8497c;
        String r12 = this.f8498d;
        return new C0615p0(this.f8496b, r02, r12, r52);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((C0615p0) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r9) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f8495a;
        Long r22 = this.f8496b;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r9);
    L13:
        c0.t r92 = this.f8497c;
        String r03 = this.f8498d;
        C0571e0 r13 = (C0571e0) r92.get(r03);
        if (r13 == null) goto L16;
        Long r32 = new Long(r13.f8255f);
    L18:
        if (kotlin.jvm.internal.l.c(r32, r22) == false) goto L21;
        r92.remove(r03);
    L21:
        return C1514n.f14137a;
    L16:
        r32 = null;
        goto L18
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r9);
        if (r22 == null) goto L21;
        long r42 = AbstractC0984a.q(r22.longValue() - System.currentTimeMillis(), 0);
        this.f8495a = 1;
        if (L5.F.i(r42, this) != r02) goto L13;
        return r02;
    }
}
