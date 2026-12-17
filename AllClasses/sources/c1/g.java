package c1;

import E0.K0;
import L5.D;
import L5.F;
import S.C0464d;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class g extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f9760a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f9761b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ s f9762c;

    public g(s r12, InterfaceC1690d r22) {
        this.f9762c = r12;
        super(2, r22);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        g r02 = new g(this.f9762c, r42);
        r02.f9761b = r32;
        return r02;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((g) create((D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0045 -> B:16:0x0048). Please report as a decompilation issue!!! */
    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r9) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f9760a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        D r13 = (D) this.f9761b;
        K2.h.R(r9);
    L16:
        s r92 = this.f9762c;
        int[] r32 = r92.f9796F;
        int r52 = r32[0];
        int r6 = r32[1];
        r92.f9800q.getLocationOnScreen(r32);
        if (r52 == r32[0]) goto L19;
    L20:
        r92.j();
    L10:
        if (F.s(r13) == false) goto L24;
        C0784b r93 = C0784b.f9742c;
        this.f9761b = r13;
        this.f9760a = 1;
        if (getContext().get(K0.f1861a) != null) goto L22;
        if (C0464d.H(getContext()).b(r93, this) != r02) goto L16;
        return r02;
    L22:
        throw new ClassCastException();
    L24:
        return C1514n.f14137a;
    L19:
        if (r6 == r32[1]) goto L10;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r9);
        r13 = (D) this.f9761b;
        goto L10
    }
}
