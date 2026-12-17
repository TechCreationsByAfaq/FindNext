package a2;

import java.util.concurrent.CancellationException;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* renamed from: a2.k0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0595k0 extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f8380a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ B5.c f8381b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ S.X f8382c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ S.X f8383d;

    public C0595k0(B5.c r12, S.X r22, S.X r32, InterfaceC1690d r42) {
        this.f8381b = r12;
        this.f8382c = r22;
        this.f8383d = r32;
        super(2, r42);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r42, InterfaceC1690d r52) {
        S.X r02 = this.f8382c;
        S.X r12 = this.f8383d;
        return new C0595k0(this.f8381b, r02, r12, r52);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((C0595k0) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r6) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f8380a;
        S.X r22 = this.f8382c;
        S.X r42 = this.f8383d;
        if (r12 == 0) goto L13;
        if (r12 != 1) goto L12;
        K2.h.R(r6);     // Catch: Throwable -> L7 CancellationException -> L9 Exception -> L19
    L17:
        O5.S r03 = AbstractC0619q0.f8512a;     // Catch: Throwable -> L7 CancellationException -> L9 Exception -> L19
        r22.setValue("Location checked.");     // Catch: Throwable -> L7 CancellationException -> L9 Exception -> L19
    L18:
        r42.setValue(Boolean.FALSE);
        return C1514n.f14137a;
    L12:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L13:
        K2.h.R(r6);
        B5.c r62 = this.f8381b;     // Catch: Throwable -> L7 CancellationException -> L9 Exception -> L19
        this.f8380a = 1;     // Catch: Throwable -> L7 CancellationException -> L9 Exception -> L19
        if (r62.invoke(this) != r02) goto L17;
        return r02;
    L7:
        th = move-exception;
        O5.S r04 = AbstractC0619q0.f8512a;
        r42.setValue(Boolean.FALSE);
        throw th;
    L19:
        O5.S r05 = AbstractC0619q0.f8512a;     // Catch: Throwable -> L7
        r22.setValue("Couldn't check for a newer location.");     // Catch: Throwable -> L7
    L9:
        e = move-exception;
        throw e;     // Catch: Throwable -> L7
    }
}
