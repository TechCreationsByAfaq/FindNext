package D1;

import o5.C1507g;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class E extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public Throwable f1343a;

    /* renamed from: b, reason: collision with root package name */
    public int f1344b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ boolean f1345c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Q f1346d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f1347e;

    public E(Q r12, int r22, InterfaceC1690d r32) {
        this.f1346d = r12;
        this.f1347e = r22;
        super(2, r32);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r42, InterfaceC1690d r52) {
        E r02 = new E(this.f1346d, this.f1347e, r52);
        r02.f1345c = ((Boolean) r42).booleanValue();
        return r02;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        Boolean r13 = (Boolean) r12;
        r13.booleanValue();
        return ((E) create(r13, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r7) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        boolean r12 = this.f1344b;
        Q r22 = this.f1346d;
        if (r12 == 0) goto L14;
        if (r12 == 1) goto L9;
        if (r12 != 2) goto L8;
        boolean r03 = this.f1345c;
        Throwable r13 = this.f1343a;
        K2.h.R(r7);
    L25:
        int r72 = ((Number) r7).intValue();
    L27:
        d0 r23 = new d0(r72, r13);
        boolean r14 = r03;
        k0 r73 = r23;
    L29:
        return new C1507g(r73, Boolean.valueOf(r14));
    L8:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L9:
        boolean r15 = this.f1345c;
        K2.h.R(r7);     // Catch: Throwable -> L12
        r12 = r15;
    L18:
        r73 = (k0) r7;     // Catch: Throwable -> L12
        r14 = r12;
        goto L29
    L14:
        K2.h.R(r7);
        boolean r16 = this.f1345c;
        this.f1345c = r16;     // Catch: Throwable -> L12
        this.f1344b = 1;     // Catch: Throwable -> L12
        r7 = Q.g(r22, r16, this);     // Catch: Throwable -> L12
        r12 = r16;
        if (r7 != r02) goto L18;
        return r02;
    L12:
        th = move-exception;
        if (r12 == 0) goto L26;
        j0 r24 = r22.h();
        this.f1343a = th;
        this.f1345c = r12;
        this.f1344b = 2;
        Integer r25 = r24.a();
        if (r25 != r02) goto L24;
        return r02;
    L24:
        r03 = r12;
        r13 = th;
        r7 = r25;
        goto L25
    L26:
        boolean r52 = r12;
        r13 = th;
        r72 = this.f1347e;
        r03 = r52;
        goto L27
    }
}
