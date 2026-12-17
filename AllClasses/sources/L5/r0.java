package L5;

import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1788h;

/* loaded from: classes.dex */
public final class r0 extends AbstractC1788h implements B5.e {

    /* renamed from: b, reason: collision with root package name */
    public x0 f3634b;

    /* renamed from: c, reason: collision with root package name */
    public Q5.i f3635c;

    /* renamed from: d, reason: collision with root package name */
    public int f3636d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f3637e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v0 f3638f;

    public r0(v0 r12, InterfaceC1690d r22) {
        this.f3638f = r12;
        super(r22);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        r0 r02 = new r0(this.f3638f, r42);
        r02.f3637e = r32;
        return r02;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((r0) create((J5.j) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0069 -> B:25:0x007e). Please report as a decompilation issue!!! */
    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r7) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f3636d;
        if (r12 == 0) goto L10;
        if (r12 == 1) goto L9;
        if (r12 != 2) goto L8;
        Q5.i r13 = this.f3635c;
        x0 r32 = this.f3634b;
        J5.j r42 = (J5.j) this.f3637e;
        K2.h.R(r7);
    L25:
        r13 = r13.g();
    L20:
        if (r13.equals(r32) == true) goto L27;
        if ((r13 instanceof r) == false) goto L25;
        this.f3637e = r42;
        this.f3634b = r32;
        this.f3635c = r13;
        this.f3636d = 2;
        r42.c(((r) r13).f3633e, this);
        EnumC1740a r72 = EnumC1740a.f15587a;
        return r02;
    L27:
        return C1514n.f14137a;
    L8:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L9:
        K2.h.R(r7);
        goto L27
    L10:
        K2.h.R(r7);
        J5.j r73 = (J5.j) this.f3637e;
        v0 r14 = this.f3638f;
        r14.getClass();
        Object r15 = v0.f3647a.get(r14);
        if ((r15 instanceof r) == false) goto L15;
        InterfaceC0314s r16 = ((r) r15).f3633e;
        this.f3636d = 1;
        r73.c(r16, this);
        return r02;
    L15:
        if ((r15 instanceof InterfaceC0296g0) == false) goto L27;
        x0 r17 = ((InterfaceC0296g0) r15).c();
        if (r17 == null) goto L27;
        Object r33 = Q5.i.f5979a.get(r17);
        kotlin.jvm.internal.l.e(r33, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        Q5.i r34 = (Q5.i) r33;
        r42 = r73;
        r32 = r17;
        r13 = r34;
        goto L20
    }
}
