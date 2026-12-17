package D1;

import d4.AbstractC0984a;
import java.util.List;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* renamed from: D1.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0148e extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f1449a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f1450b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f1451c;

    public C0148e(List r12, InterfaceC1690d r22) {
        this.f1451c = r12;
        super(2, r22);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        C0148e r02 = new C0148e(this.f1451c, r42);
        r02.f1450b = r32;
        return r02;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((C0148e) create((C0155l) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r42) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f1449a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r42);
    L12:
        return C1514n.f14137a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r42);
        C0155l r43 = (C0155l) this.f1450b;
        this.f1449a = 1;
        if (AbstractC0984a.e(this.f1451c, r43, this) != r02) goto L12;
        return r02;
    }
}
