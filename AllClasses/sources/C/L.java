package C;

import S.C0459a0;
import S.C0461b0;
import d4.AbstractC0984a;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class L extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f740a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0102d f741b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f742c;

    public L(C0102d r12, int r22, InterfaceC1690d r32) {
        this.f741b = r12;
        this.f742c = r22;
        super(2, r32);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        int r02 = this.f742c;
        return new L(this.f741b, r02, r42);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((L) create((x.U) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r8) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f740a;
        C1514n r22 = C1514n.f14137a;
        C0102d r32 = this.f741b;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r8);
    L14:
        double r03 = 0.0f;
        if ((-0.5d) > r03) goto L26;
        if (r03 > 0.5d) goto L26;
        int r04 = r32.i(this.f742c);
        G r13 = r32.f754c;
        ((C0461b0) r13.f724d).g(r04);
        B.v r42 = (B.v) r13.g;
        if (r04 == r42.f384b) goto L21;
        r42.f384b = r04;
        int r05 = (r04 / 30) * 30;
        r42.f383a.setValue(AbstractC0984a.X(Math.max(r05 - 100, 0), r05 + 130));
    L21:
        ((C0459a0) r13.f725e).g(0.0f);
        r13.f726f = null;
        D0.F r82 = (D0.F) r32.f773x.getValue();
        if (r82 == null) goto L24;
        r82.k();
    L24:
        return r22;
    L26:
        throw new IllegalArgumentException("pageOffsetFraction 0.0 is not within the range -0.5 to 0.5".toString());
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r8);
        this.f740a = 1;
        Object r83 = r32.f772w.j(this);
        if (r83 == r02) goto L12;
        r83 = r22;
    L12:
        if (r83 != r02) goto L14;
        return r02;
    }
}
