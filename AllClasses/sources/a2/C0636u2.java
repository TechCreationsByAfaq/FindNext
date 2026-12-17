package a2;

import java.util.concurrent.CancellationException;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* renamed from: a2.u2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0636u2 extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f8627a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractC1789i f8628b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f8629c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ S.X f8630d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ S.X f8631e;

    /* JADX WARN: Multi-variable type inference failed */
    public C0636u2(B5.c r12, String r22, S.X r32, S.X r42, InterfaceC1690d r52) {
        this.f8628b = (AbstractC1789i) r12;
        this.f8629c = r22;
        this.f8630d = r32;
        this.f8631e = r42;
        super(2, r52);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [B5.c, u5.i] */
    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r7, InterfaceC1690d r8) {
        return new C0636u2(this.f8628b, this.f8629c, this.f8630d, this.f8631e, r8);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((C0636u2) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    /* JADX WARN: Type inference failed for: r5v6, types: [B5.c, u5.i] */
    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r52) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f8627a;
        S.X r32 = this.f8631e;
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
        ?? r53 = this.f8628b;     // Catch: Throwable -> L7 CancellationException -> L9 Exception -> L18
        this.f8627a = 1;     // Catch: Throwable -> L7 CancellationException -> L9 Exception -> L18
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
        this.f8630d.setValue(this.f8629c);     // Catch: Throwable -> L7
        goto L17
    }
}
