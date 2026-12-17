package a2;

import java.util.concurrent.CancellationException;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class K1 extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f7862a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractC1789i f7863b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ S.X f7864c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ S.X f7865d;

    /* JADX WARN: Multi-variable type inference failed */
    public K1(B5.c r12, S.X r22, S.X r32, InterfaceC1690d r42) {
        this.f7863b = (AbstractC1789i) r12;
        this.f7864c = r22;
        this.f7865d = r32;
        super(2, r42);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [B5.c, u5.i] */
    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r42, InterfaceC1690d r52) {
        return new K1(this.f7863b, this.f7864c, this.f7865d, r52);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((K1) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    /* JADX WARN: Type inference failed for: r5v6, types: [B5.c, u5.i] */
    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r52) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f7862a;
        S.X r32 = this.f7865d;
        if (r12 == 0) goto L13;
        if (r12 != 1) goto L12;
        K2.h.R(r52);     // Catch: Throwable -> L7 CancellationException -> L9 Exception -> L18
    L26:
    L17:
        r32.setValue(Boolean.FALSE);
        return C1514n.f14137a;
    L12:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L13:
        K2.h.R(r52);
        ?? r53 = this.f7863b;     // Catch: Throwable -> L7 CancellationException -> L9 Exception -> L18
        this.f7862a = 1;     // Catch: Throwable -> L7 CancellationException -> L9 Exception -> L18
        if (r53.invoke(this) != r02) goto L26;
        return r02;
    L7:
        th = move-exception;
        r32.setValue(Boolean.FALSE);
        throw th;
    L9:
        e = move-exception;
        throw e;     // Catch: Throwable -> L7
    L18:
        this.f7864c.setValue("Could not update place monitoring. Check that Location and Google Play services are enabled.");     // Catch: Throwable -> L7
        goto L17
    }
}
