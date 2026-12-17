package E0;

import c0.C0777b;
import java.util.concurrent.CancellationException;
import o5.C1514n;
import r.C1585C;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class H0 extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public N5.t f1819a;

    /* renamed from: b, reason: collision with root package name */
    public N5.b f1820b;

    /* renamed from: c, reason: collision with root package name */
    public int f1821c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ N5.c f1822d;

    public H0(N5.c r12, InterfaceC1690d r22) {
        this.f1822d = r12;
        super(2, r22);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r22, InterfaceC1690d r32) {
        return new H0(this.f1822d, r32);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((H0) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [N5.t] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0031 -> B:17:0x0034). Please report as a decompilation issue!!! */
    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r8) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f1821c;
        CancellationException r22 = null;
        if (r12 == 0) goto L12;
        if (r12 != 1) goto L11;
        N5.b r13 = this.f1820b;
        ?? r42 = this.f1819a;
        K2.h.R(r8);     // Catch: Throwable -> L8
        N5.c r43 = r42;
    L18:
        if (((Boolean) r8).booleanValue() == false) goto L33;
        C1514n r82 = (C1514n) r13.c();     // Catch: Throwable -> L8
        boolean r52 = false;
        I0.f1828b.set(false);     // Catch: Throwable -> L8
        Object r83 = c0.m.f9689b;     // Catch: Throwable -> L8
        monitor-enter(r83);     // Catch: Throwable -> L8
        C1585C r6 = ((C0777b) c0.m.f9695i.get()).f9658h;     // Catch: Throwable -> L26
        if (r6 != null) goto L24;
    L28:
        monitor-exit(r83);     // Catch: Throwable -> L8
        if (r52 == true) goto L30;
    L14:
        this.f1819a = r43;     // Catch: Throwable -> L8
        this.f1820b = r13;     // Catch: Throwable -> L8
        this.f1821c = 1;     // Catch: Throwable -> L8
        r8 = r13.b(this);     // Catch: Throwable -> L8
        r43 = r43;
        if (r8 != r02) goto L18;
        return r02;
    L30:
        c0.m.a();     // Catch: Throwable -> L8
        goto L14
    L24:
        if (r6.h() != true) goto L28;
        r52 = true;
        goto L28
    L26:
        th = move-exception;
        throw th;     // Catch: Throwable -> L8
    L33:
        r43.cancel(null);
        return C1514n.f14137a;
    L11:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L12:
        K2.h.R(r8);
        r43 = this.f1822d;
        r13 = new N5.b(r43);     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        throw th;     // Catch: Throwable -> L36
    L36:
        th = move-exception;
        if ((th instanceof CancellationException) == false) goto L40;
        r22 = th;
    L40:
        if (r22 != null) goto L42;
        r22 = new CancellationException("Channel was consumed, consumer had failed");
        r22.initCause(th);
    L42:
        r43.cancel(r22);
        throw th;
    }
}
