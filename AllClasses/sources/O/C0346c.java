package O;

import D0.AbstractC0124f;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* renamed from: O.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0346c extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f4383a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p f4384b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0347d f4385c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z.l f4386d;

    public C0346c(p r12, C0347d r22, z.l r32, InterfaceC1690d r42) {
        this.f4384b = r12;
        this.f4385c = r22;
        this.f4386d = r32;
        super(2, r42);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r42, InterfaceC1690d r52) {
        C0347d r02 = this.f4385c;
        z.l r12 = this.f4386d;
        return new C0346c(this.f4384b, r02, r12, r52);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((C0346c) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r6) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f4383a;
        z.l r22 = this.f4386d;
        C0347d r42 = this.f4385c;
        if (r12 == 0) goto L11;
        if (r12 != 1) goto L10;
        K2.h.R(r6);     // Catch: Throwable -> L7
    L15:
        r42.f4387C.g(r22);
        AbstractC0124f.n(r42);
        return C1514n.f14137a;
    L10:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L11:
        K2.h.R(r6);
        p r62 = this.f4384b;     // Catch: Throwable -> L7
        this.f4383a = 1;     // Catch: Throwable -> L7
        if (r62.a(this) != r02) goto L15;
        return r02;
    L7:
        th = move-exception;
        r42.f4387C.g(r22);
        AbstractC0124f.n(r42);
        throw th;
    }
}
