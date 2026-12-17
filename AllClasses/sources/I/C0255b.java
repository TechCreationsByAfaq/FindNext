package I;

import D1.C0168z;
import O5.G;
import S.C0464d;
import S.T;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* renamed from: I.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0255b extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f2865a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0259f f2866b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ v f2867c;

    public C0255b(C0259f r12, v r22, InterfaceC1690d r32) {
        this.f2866b = r12;
        this.f2867c = r22;
        super(2, r32);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        v r02 = this.f2867c;
        return new C0255b(this.f2866b, r02, r42);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((C0255b) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r6) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f2865a;
        if (r12 == 0) goto L11;
        if (r12 == 1) goto L10;
        if (r12 != 2) goto L7;
        K2.h.R(r6);
        throw new I0.f();
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L10:
        K2.h.R(r6);
    L14:
        O5.z r62 = this.f2866b.i();
        if (r62 == null) goto L19;
        C0168z r13 = new C0168z(this.f2867c, 2);
        this.f2865a = 2;
        G.i((G) r62, r13, this);
        return r02;
    L19:
        return C1514n.f14137a;
    L11:
        K2.h.R(r6);
        C0254a r63 = C0254a.f2861b;
        this.f2865a = 1;
        if (C0464d.H(getContext()).b(new T(r63, 0), this) != r02) goto L14;
        return r02;
    }
}
