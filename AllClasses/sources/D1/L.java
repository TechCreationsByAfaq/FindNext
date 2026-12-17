package D1;

import B3.C0092q;
import L5.C0316u;
import java.util.concurrent.atomic.AtomicInteger;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class L extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f1377a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f1378b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Q f1379c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AbstractC1789i f1380d;

    /* JADX WARN: Multi-variable type inference failed */
    public L(Q r12, B5.e r22, InterfaceC1690d r32) {
        this.f1379c = r12;
        this.f1380d = (AbstractC1789i) r22;
        super(2, r32);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [B5.e, u5.i] */
    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r42, InterfaceC1690d r52) {
        ?? r12 = this.f1380d;
        L r02 = new L(this.f1379c, r12, r52);
        r02.f1378b = r42;
        return r02;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((L) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [B5.e, u5.i] */
    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r8) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f1377a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r8);
    L27:
        return r8;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r8);
        L5.D r82 = (L5.D) this.f1378b;
        C0316u r13 = L5.F.a();
        Q r32 = this.f1379c;
        c0 r52 = new c0(this.f1380d, r13, r32.f1402h.n(), r82.d());
        C0092q r83 = r32.f1405l;
        Object r33 = ((N5.c) r83.f650d).g(r52);
        Throwable r53 = null;
        if ((r33 instanceof N5.h) == false) goto L20;
        if ((r33 instanceof N5.h) == false) goto L13;
        N5.h r34 = (N5.h) r33;
    L14:
        if (r34 == null) goto L16;
        r53 = r34.f4333a;
    L16:
        if (r53 == null) goto L18;
        throw r53;
    L18:
        throw new N5.n("Channel was closed normally");
    L13:
        r34 = null;
        goto L14
    L20:
        if ((r33 instanceof N5.i) == true) goto L29;
        if (((AtomicInteger) ((L3.c) r83.f651e).f3528b).getAndIncrement() != 0) goto L24;
        L5.F.x((L5.D) r83.f649c, null, new f0(r83, null), 3);
    L24:
        this.f1377a = 1;
        r8 = r13.p(this);
        if (r8 != r02) goto L27;
        return r02;
    L29:
        throw new IllegalStateException("Check failed.");
    }
}
