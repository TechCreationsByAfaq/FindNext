package O5;

import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class x extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f4756a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f4757b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0382h f4758c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ P5.b f4759d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f4760e;

    /* JADX WARN: Multi-variable type inference failed */
    public x(InterfaceC0382h r12, z r22, Object r32, InterfaceC1690d r42) {
        this.f4758c = r12;
        this.f4759d = (P5.b) r22;
        this.f4760e = r32;
        super(2, r42);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [O5.z, P5.b] */
    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r52, InterfaceC1690d r6) {
        ?? r12 = this.f4759d;
        Object r22 = this.f4760e;
        x r02 = new x(this.f4758c, r12, r22, r6);
        r02.f4757b = r52;
        return r02;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((x) create((J) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [O5.i, O5.z, P5.b] */
    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r42) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f4756a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r42);
    L23:
        return C1514n.f14137a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r42);
        int r43 = ((J) this.f4757b).ordinal();
        ?? r13 = this.f4759d;
        if (r43 == 0) goto L19;
        if (r43 == 1) goto L23;
        if (r43 != 2) goto L18;
        C.y r44 = H.f4648a;
        Object r03 = this.f4760e;
        if (r03 != r44) goto L16;
        r13.l();
        goto L23
    L16:
        r13.n(r03);
        goto L23
    L18:
        throw new I0.f();
    L19:
        this.f4756a = 1;
        if (this.f4758c.k(r13, this) != r02) goto L23;
        return r02;
    }
}
