package androidx.lifecycle;

import a2.C0596k1;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class H extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public U5.a f9329a;

    /* renamed from: b, reason: collision with root package name */
    public C0596k1 f9330b;

    /* renamed from: c, reason: collision with root package name */
    public int f9331c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ U5.d f9332d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0596k1 f9333e;

    public H(U5.d r12, C0596k1 r22, InterfaceC1690d r32) {
        this.f9332d = r12;
        this.f9333e = r22;
        super(2, r32);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        return new H(this.f9332d, this.f9333e, r42);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((H) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3, types: [U5.a] */
    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r7) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f9331c;
        if (r12 == 0) goto L14;
        if (r12 == 1) goto L13;
        if (r12 != 2) goto L12;
        U5.a r03 = this.f9329a;
        K2.h.R(r7);     // Catch: Throwable -> L9
    L21:
        ((U5.d) r03).e(null);
        return C1514n.f14137a;
    L9:
        Throwable th = th;
    L25:
        ((U5.d) r03).e(null);
        throw th;
    L12:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L13:
        C0596k1 r13 = this.f9330b;
        ?? r32 = this.f9329a;
        K2.h.R(r7);
        U5.d r72 = r32;
    L29:
        G r33 = new G(r13, null);     // Catch: Throwable -> L23
        this.f9329a = r72;     // Catch: Throwable -> L23
        this.f9330b = null;     // Catch: Throwable -> L23
        this.f9331c = 2;     // Catch: Throwable -> L23
        if (L5.F.h(r33, this) != r02) goto L20;
        return r02;
    L20:
        r03 = r72;
    L23:
        th = move-exception;
        r03 = r72;
        th = th;
        goto L25
    L14:
        K2.h.R(r7);
        r72 = this.f9332d;
        this.f9329a = r72;
        r13 = this.f9333e;
        this.f9330b = r13;
        this.f9331c = 1;
        if (r72.c(this) != r02) goto L29;
        return r02;
    }
}
