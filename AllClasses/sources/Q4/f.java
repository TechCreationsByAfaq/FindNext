package Q4;

import O5.B;
import O5.C0381g;
import O5.InterfaceC0382h;
import O5.InterfaceC0383i;
import O5.U;
import o.v1;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class f extends AbstractC1789i implements B5.f {

    /* renamed from: a, reason: collision with root package name */
    public int f5881a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ InterfaceC0383i f5882b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f5883c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v1 f5884d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0382h f5885e;

    public f(InterfaceC1690d r12, v1 r22, InterfaceC0382h r32) {
        this.f5884d = r22;
        this.f5885e = r32;
        super(3, r12);
    }

    @Override // B5.f
    public final Object invoke(Object r42, Object r52, Object r6) {
        f r02 = new f((InterfaceC1690d) r6, this.f5884d, this.f5885e);
        r02.f5882b = (InterfaceC0383i) r42;
        r02.f5883c = r52;
        return r02.invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r7) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f5881a;
        C1514n r22 = C1514n.f14137a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r7);
    L29:
        return r22;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r7);
        InterfaceC0383i r72 = this.f5882b;
        C4.s r13 = (C4.s) this.f5883c;
        if (r13 != null) goto L11;
        int r14 = -1;
    L12:
        if (r14 == (-1)) goto L20;
        if (r14 != 1) goto L15;
        InterfaceC0382h r15 = (B) this.f5884d.f13961e;
    L21:
        this.f5881a = 1;
        if ((r72 instanceof U) == true) goto L31;
        Object r73 = r15.k(r72, this);
        if (r73 == r02) goto L27;
        r73 = r22;
    L27:
        if (r73 != r02) goto L29;
        return r02;
    L31:
        throw ((U) r72).f4680a;
    L15:
        if (r14 != 2) goto L18;
        r15 = new L3.c(this.f5885e, 8);
        goto L21
    L18:
        throw new I0.f();
    L20:
        r15 = C0381g.f4699b;
        goto L21
    L11:
        r14 = e.f5880a[r13.ordinal()];
        goto L12
    }
}
