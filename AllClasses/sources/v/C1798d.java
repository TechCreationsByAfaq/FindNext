package v;

import L5.InterfaceC0302j0;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* renamed from: v.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1798d extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public boolean f15975a;

    /* renamed from: b, reason: collision with root package name */
    public int f15976b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f15977c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x.T f15978d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f15979e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z.j f15980f;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C1790A f15981l;

    public C1798d(x.T r12, long r22, z.j r42, C1790A r52, InterfaceC1690d r6) {
        this.f15978d = r12;
        this.f15979e = r22;
        this.f15980f = r42;
        this.f15981l = r52;
        super(2, r6);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r9, InterfaceC1690d r10) {
        z.j r42 = this.f15980f;
        C1790A r52 = this.f15981l;
        C1798d r7 = new C1798d(this.f15978d, this.f15979e, r42, r52, r10);
        r7.f15977c = r9;
        return r7;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((C1798d) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r19) {
        EnumC1740a r12 = EnumC1740a.f15587a;
        int r22 = this.f15976b;
        C1790A r52 = this.f15981l;
        z.j r10 = this.f15980f;
        if (r22 == 0) goto L16;
        if (r22 == 1) goto L15;
        if (r22 == 2) goto L14;
        if (r22 == 3) goto L13;
        if (r22 == 4) goto L12;
        if (r22 == 5) goto L12;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L12:
        K2.h.R(r19);
    L41:
        r52.f15887E = null;
        return C1514n.f14137a;
    L13:
        z.m r23 = (z.m) this.f15977c;
        K2.h.R(r19);
    L30:
        this.f15977c = null;
        this.f15976b = 4;
        if (r10.a(r23, this) != r12) goto L41;
        return r12;
    L14:
        boolean r24 = this.f15975a;
        K2.h.R(r19);
    L25:
        if (r24 == false) goto L41;
        z.l r25 = new z.l(this.f15979e);
        z.m r6 = new z.m(r25);
        this.f15977c = r6;
        this.f15976b = 3;
        if (r10.a(r25, this) != r12) goto L29;
        return r12;
    L29:
        r23 = r6;
        goto L30
    L15:
        InterfaceC0302j0 r26 = (InterfaceC0302j0) this.f15977c;
        K2.h.R(r19);
        Object r62 = r19;
    L19:
        boolean r63 = ((Boolean) r62).booleanValue();
        if (r26.isActive() == false) goto L33;
        this.f15977c = null;
        this.f15975a = r63;
        this.f15976b = 2;
        if (L5.F.g(r26, this) != r12) goto L24;
        return r12;
    L24:
        r24 = r63;
        goto L25
    L33:
        z.l r27 = r52.f15887E;
        if (r27 == null) goto L41;
        if (r63 == false) goto L37;
        z.i r42 = new z.m(r27);
    L38:
        this.f15977c = null;
        this.f15976b = 5;
        if (r10.a(r42, this) != r12) goto L41;
        return r12;
    L37:
        r42 = new z.k(r27);
        goto L38
    L16:
        K2.h.R(r19);
        r26 = L5.F.x((L5.D) this.f15977c, null, new C1797c(this.f15981l, this.f15979e, this.f15980f, null), 3);
        this.f15977c = r26;
        this.f15976b = 1;
        r62 = this.f15978d.c(this);
        if (r62 != r12) goto L19;
        return r12;
    }
}
