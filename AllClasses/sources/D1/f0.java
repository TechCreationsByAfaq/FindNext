package D1;

import B3.C0092q;
import java.util.concurrent.atomic.AtomicInteger;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class f0 extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public N f1461a;

    /* renamed from: b, reason: collision with root package name */
    public int f1462b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0092q f1463c;

    public f0(C0092q r12, InterfaceC1690d r22) {
        this.f1463c = r12;
        super(2, r22);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r22, InterfaceC1690d r32) {
        return new f0(this.f1463c, r32);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((f0) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0059 -> B:18:0x005c). Please report as a decompilation issue!!! */
    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r7) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f1462b;
        C0092q r42 = this.f1463c;
        if (r12 == 0) goto L10;
        if (r12 == 1) goto L9;
        if (r12 != 2) goto L8;
        K2.h.R(r7);
    L19:
        if (((AtomicInteger) ((L3.c) r42.f651e).f3528b).decrementAndGet() == 0) goto L21;
    L12:
        L5.F.j(((L5.D) r42.f649c).d());
        N r13 = (N) r42.f648b;
        this.f1461a = r13;
        this.f1462b = 1;
        r7 = ((N5.c) r42.f650d).a(this);
        if (r7 != r02) goto L15;
        return r02;
    L15:
        this.f1461a = null;
        this.f1462b = 2;
        if (r13.invoke(r7, this) != r02) goto L19;
        return r02;
    L21:
        return C1514n.f14137a;
    L8:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L9:
        r13 = this.f1461a;
        K2.h.R(r7);
        goto L15
    L10:
        K2.h.R(r7);
        if (((AtomicInteger) ((L3.c) r42.f651e).f3528b).get() > 0) goto L12;
        throw new IllegalStateException("Check failed.");
    }
}
