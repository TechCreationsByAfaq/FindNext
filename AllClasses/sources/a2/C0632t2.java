package a2;

import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* renamed from: a2.t2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0632t2 extends AbstractC1789i implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public int f8608a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ B5.c f8609b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Long f8610c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ S.X f8611d;

    public C0632t2(B5.c r12, Long r22, S.X r32, InterfaceC1690d r42) {
        this.f8609b = r12;
        this.f8610c = r22;
        this.f8611d = r32;
        super(1, r42);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(InterfaceC1690d r52) {
        Long r12 = this.f8610c;
        S.X r22 = this.f8611d;
        return new C0632t2(this.f8609b, r12, r22, r52);
    }

    @Override // B5.c
    public final Object invoke(Object r22) {
        return ((C0632t2) create((InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r42) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f8608a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r42);
    L12:
        if (this.f8610c != null) goto L14;
        String r43 = "Checked for a shared location.";
    L15:
        this.f8611d.setValue(r43);
        return C1514n.f14137a;
    L14:
        r43 = "Checked for updates. Times reflect the last device report.";
        goto L15
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r42);
        this.f8608a = 1;
        if (this.f8609b.invoke(this) != r02) goto L12;
        return r02;
    }
}
