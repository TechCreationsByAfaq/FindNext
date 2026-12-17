package D;

import C.C0109k;
import D0.AbstractC0124f;
import D0.d0;
import L5.D;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class g extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f1031a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f1032b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0109k f1033c;

    public g(i r12, C0109k r22, InterfaceC1690d r32) {
        this.f1032b = r12;
        this.f1033c = r22;
        super(2, r32);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        C0109k r02 = this.f1033c;
        return new g(this.f1032b, r02, r42);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((g) create((D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r42) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f1031a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r42);
    L21:
        return C1514n.f14137a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r42);
        i r43 = this.f1032b;
        if (r43.f11180r == false) goto L21;
        if (r43.f11168a.f11180r == true) goto L13;
        a r13 = null;
    L16:
        if (r13 == null) goto L21;
        d0 r44 = AbstractC0124f.u(r43);
        this.f1031a = 1;
        if (r13.y(r44, this.f1033c, this) != r02) goto L21;
        return r02;
    L13:
        r13 = (a) AbstractC0124f.j(r43, i.f1039u);
        if (r13 != null) goto L16;
        r13 = new j(r43);
        goto L16
    }
}
