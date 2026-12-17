package D1;

import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class G extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public Object f1357a;

    /* renamed from: b, reason: collision with root package name */
    public int f1358b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ boolean f1359c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Q f1360d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f1361e;

    public G(Q r12, int r22, InterfaceC1690d r32) {
        this.f1360d = r12;
        this.f1361e = r22;
        super(2, r32);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r42, InterfaceC1690d r52) {
        G r02 = new G(this.f1360d, this.f1361e, r52);
        r02.f1359c = ((Boolean) r42).booleanValue();
        return r02;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        Boolean r13 = (Boolean) r12;
        r13.booleanValue();
        return ((G) create(r13, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r7) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f1358b;
        Q r22 = this.f1360d;
        if (r12 == 0) goto L10;
        if (r12 == 1) goto L9;
        if (r12 != 2) goto L8;
        Object r03 = this.f1357a;
        K2.h.R(r7);
    L18:
        int r72 = ((Number) r7).intValue();
    L21:
        if (r03 == null) goto L23;
        int r23 = r03.hashCode();
    L25:
        return new C0147d(r03, r23, r72);
    L23:
        r23 = 0;
        goto L25
    L8:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L9:
        boolean r13 = this.f1359c;
        K2.h.R(r7);
    L13:
        if (r13 == false) goto L19;
        j0 r14 = r22.h();
        this.f1357a = r7;
        this.f1358b = 2;
        Integer r15 = r14.a();
        if (r15 != r02) goto L17;
        return r02;
    L17:
        r03 = r7;
        r7 = r15;
        goto L18
    L19:
        r03 = r7;
        r72 = this.f1361e;
        goto L21
    L10:
        K2.h.R(r7);
        r13 = this.f1359c;
        this.f1359c = r13;
        this.f1358b = 1;
        r7 = r22.j(this);
        if (r7 != r02) goto L13;
        return r02;
    }
}
