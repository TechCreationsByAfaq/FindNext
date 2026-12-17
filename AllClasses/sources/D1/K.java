package D1;

import o5.C1514n;
import s5.InterfaceC1690d;
import s5.InterfaceC1696j;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class K extends AbstractC1789i implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public Object f1372a;

    /* renamed from: b, reason: collision with root package name */
    public int f1373b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Q f1374c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1696j f1375d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AbstractC1789i f1376e;

    /* JADX WARN: Multi-variable type inference failed */
    public K(Q r12, InterfaceC1696j r22, B5.e r32, InterfaceC1690d r42) {
        this.f1374c = r12;
        this.f1375d = r22;
        this.f1376e = (AbstractC1789i) r32;
        super(1, r42);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [B5.e, u5.i] */
    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(InterfaceC1690d r52) {
        ?? r12 = this.f1376e;
        return new K(this.f1374c, this.f1375d, r12, r52);
    }

    @Override // B5.c
    public final Object invoke(Object r22) {
        return ((K) create((InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [B5.e, u5.i] */
    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r9) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f1373b;
        Q r22 = this.f1374c;
        if (r12 == 0) goto L12;
        if (r12 == 1) goto L11;
        if (r12 == 2) goto L10;
        if (r12 != 3) goto L9;
        Object r03 = this.f1372a;
        K2.h.R(r9);
    L31:
        return r03;
    L9:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L10:
        C0147d r13 = (C0147d) this.f1372a;
        K2.h.R(r9);
    L18:
        Object r42 = r13.f1446b;
        if (r42 == null) goto L21;
        int r43 = r42.hashCode();
    L23:
        if (r43 != r13.f1447c) goto L33;
        if (kotlin.jvm.internal.l.c(r13.f1446b, r9) == true) goto L34;
        this.f1372a = r9;
        this.f1373b = 3;
        if (r22.k(r9, true, this) != r02) goto L29;
        return r02;
    L29:
        r03 = r9;
        goto L31
    L34:
        return r9;
    L33:
        throw new IllegalStateException("Data in DataStore was mutated but DataStore is only compatible with Immutable types.");
    L21:
        r43 = 0;
        goto L23
    L11:
        K2.h.R(r9);
    L15:
        r13 = (C0147d) r9;
        J r92 = new J(this.f1376e, r13, null);
        this.f1372a = r13;
        this.f1373b = 2;
        r9 = L5.F.G(this.f1375d, r92, this);
        if (r9 != r02) goto L18;
        return r02;
    L12:
        K2.h.R(r9);
        this.f1373b = 1;
        r9 = Q.g(r22, true, this);
        if (r9 != r02) goto L15;
        return r02;
    }
}
