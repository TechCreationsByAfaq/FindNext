package u;

import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* renamed from: u.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1753f extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public N5.b f15733a;

    /* renamed from: b, reason: collision with root package name */
    public int f15734b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f15735c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ N5.g f15736d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C1750c f15737e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ S.X f15738f;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ S.X f15739l;

    public C1753f(N5.g r12, C1750c r22, S.X r32, S.X r42, InterfaceC1690d r52) {
        this.f15736d = r12;
        this.f15737e = r22;
        this.f15738f = r32;
        this.f15739l = r42;
        super(2, r52);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r8, InterfaceC1690d r9) {
        S.X r32 = this.f15738f;
        S.X r42 = this.f15739l;
        C1753f r6 = new C1753f(this.f15736d, this.f15737e, r32, r42, r9);
        r6.f15735c = r8;
        return r6;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((C1753f) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0033 -> B:12:0x0036). Please report as a decompilation issue!!! */
    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r15) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f15734b;
        N5.g r22 = this.f15736d;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        N5.b r13 = this.f15733a;
        L5.D r42 = (L5.D) this.f15735c;
        K2.h.R(r15);
    L13:
        if (((Boolean) r15).booleanValue() == false) goto L23;
        Object r152 = r13.c();
        Object r52 = r22.e();
        if ((r52 instanceof N5.i) == false) goto L18;
        r52 = null;
    L18:
        if (r52 != null) goto L20;
        Object r9 = r152;
    L21:
        S.X r122 = this.f15739l;
        L5.F.x(r42, null, new C1752e(r9, this.f15737e, this.f15738f, r122, null), 3);
    L9:
        this.f15735c = r42;
        this.f15733a = r13;
        this.f15734b = 1;
        r15 = r13.b(this);
        if (r15 != r02) goto L13;
        return r02;
    L20:
        r9 = r52;
        goto L21
    L23:
        return C1514n.f14137a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r15);
        L5.D r153 = (L5.D) this.f15735c;
        r13 = r22.iterator();
        r42 = r153;
        goto L9
    }
}
