package O5;

import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class M extends AbstractC1789i implements B5.f {

    /* renamed from: a, reason: collision with root package name */
    public int f4663a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ InterfaceC0383i f4664b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ int f4665c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ O f4666d;

    public M(O r12, InterfaceC1690d r22) {
        this.f4666d = r12;
        super(3, r22);
    }

    @Override // B5.f
    public final Object invoke(Object r32, Object r42, Object r52) {
        int r43 = ((Number) r42).intValue();
        O r12 = this.f4666d;
        M r02 = new M(r12, (InterfaceC1690d) r52);
        r02.f4664b = (InterfaceC0383i) r32;
        r02.f4665c = r43;
        return r02.invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r11) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f4663a;
        O r9 = this.f4666d;
        if (r12 == 0) goto L16;
        if (r12 == 1) goto L15;
        if (r12 == 2) goto L14;
        if (r12 == 3) goto L13;
        if (r12 == 4) goto L12;
        if (r12 == 5) goto L15;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L12:
        InterfaceC0383i r13 = this.f4664b;
        K2.h.R(r11);
    L32:
        J r112 = J.f4655c;
        this.f4664b = null;
        this.f4663a = 5;
        if (r13.b(r112, this) != r02) goto L36;
        return r02;
    L36:
        return C1514n.f14137a;
    L13:
        r13 = this.f4664b;
        K2.h.R(r11);
    L29:
        long r22 = r9.f4668a;
        this.f4664b = r13;
        this.f4663a = 4;
        if (L5.F.i(r22, this) != r02) goto L32;
        return r02;
    L14:
        r13 = this.f4664b;
        K2.h.R(r11);
    L25:
        if (r9.f4668a <= 0) goto L32;
        J r113 = J.f4654b;
        this.f4664b = r13;
        this.f4663a = 3;
        if (r13.b(r113, this) != r02) goto L29;
        return r02;
    L15:
        K2.h.R(r11);
        goto L36
    L16:
        K2.h.R(r11);
        r13 = this.f4664b;
        if (this.f4665c <= 0) goto L21;
        J r114 = J.f4653a;
        this.f4663a = 1;
        if (r13.b(r114, this) != r02) goto L36;
        return r02;
    L21:
        r9.getClass();
        this.f4664b = r13;
        this.f4663a = 2;
        if (L5.F.i(0, this) != r02) goto L25;
        return r02;
    }
}
