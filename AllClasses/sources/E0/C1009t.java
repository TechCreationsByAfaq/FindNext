package e0;

import L5.D;
import L5.F;
import L5.InterfaceC0302j0;
import java.util.concurrent.atomic.AtomicReference;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* renamed from: e0.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1009t extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f11183a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f11184b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.m f11185c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f11186d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AbstractC1789i f11187e;

    /* JADX WARN: Multi-variable type inference failed */
    public C1009t(B5.c r12, AtomicReference r22, B5.e r32, InterfaceC1690d r42) {
        this.f11185c = (kotlin.jvm.internal.m) r12;
        this.f11186d = r22;
        this.f11187e = (AbstractC1789i) r32;
        super(2, r42);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [B5.e, u5.i] */
    /* JADX WARN: Type inference failed for: r3v0, types: [B5.c, kotlin.jvm.internal.m] */
    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r52, InterfaceC1690d r6) {
        AtomicReference r12 = this.f11186d;
        ?? r22 = this.f11187e;
        C1009t r02 = new C1009t(this.f11185c, r12, r22, r6);
        r02.f11184b = r52;
        return r02;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((C1009t) create((D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    /* JADX WARN: Type inference failed for: r7v0, types: [B5.c, kotlin.jvm.internal.m] */
    /* JADX WARN: Type inference failed for: r9v9, types: [B5.e, u5.i] */
    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r9) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f11183a;
        AtomicReference r22 = this.f11186d;
        if (r12 == 0) goto L14;
        if (r12 == 1) goto L13;
        if (r12 != 2) goto L12;
        C1008s r03 = (C1008s) this.f11184b;
        K2.h.R(r9);     // Catch: Throwable -> L9
    L24:
        if (r22.compareAndSet(r03, null) == true) goto L28;
        if (r22.get() == r03) goto L24;
    L28:
        return r9;
    L9:
        th = th;
    L32:
        if (r22.compareAndSet(r03, null) == true) goto L36;
        if (r22.get() == r03) goto L32;
    L36:
        throw th;
    L12:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L13:
        C1008s r13 = (C1008s) this.f11184b;
        K2.h.R(r9);
    L37:
        ?? r92 = this.f11187e;     // Catch: Throwable -> L29
        Object r52 = r13.f11182b;     // Catch: Throwable -> L29
        this.f11184b = r13;     // Catch: Throwable -> L29
        this.f11183a = 2;     // Catch: Throwable -> L29
        r9 = r92.invoke(r52, this);     // Catch: Throwable -> L29
        if (r9 != r02) goto L22;
        return r02;
    L22:
        r03 = r13;
    L29:
        th = th;
        r03 = r13;
        goto L32
    L14:
        K2.h.R(r9);
        D r93 = (D) this.f11184b;
        r13 = new C1008s(F.o(r93.d()), this.f11185c.invoke(r93));
        C1008s r94 = (C1008s) r22.getAndSet(r13);
        if (r94 == null) goto L37;
        InterfaceC0302j0 r95 = r94.f11181a;
        this.f11184b = r13;
        this.f11183a = 1;
        if (F.g(r95, this) != r02) goto L37;
        return r02;
    }
}
