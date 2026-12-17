package x;

import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;
import v.AbstractC1816w;
import x0.C1911A;

/* loaded from: classes.dex */
public final class A0 extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f16375a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f16376b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1911A f16377c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AbstractC1789i f16378d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.m f16379e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ T f16380f;

    /* JADX WARN: Multi-variable type inference failed */
    public A0(C1911A r12, B5.f r22, B5.c r32, T r42, InterfaceC1690d r52) {
        this.f16377c = r12;
        this.f16378d = (AbstractC1789i) r22;
        this.f16379e = (kotlin.jvm.internal.m) r32;
        this.f16380f = r42;
        super(2, r52);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [B5.f, u5.i] */
    /* JADX WARN: Type inference failed for: r3v0, types: [B5.c, kotlin.jvm.internal.m] */
    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r8, InterfaceC1690d r9) {
        ?? r32 = this.f16379e;
        T r42 = this.f16380f;
        ?? r22 = this.f16378d;
        A0 r6 = new A0(this.f16377c, r22, r32, r42, r9);
        r6.f16376b = r8;
        return r6;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((A0) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [B5.f, u5.i] */
    /* JADX WARN: Type inference failed for: r6v0, types: [B5.c, kotlin.jvm.internal.m] */
    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r10) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f16375a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r10);
    L12:
        return C1514n.f14137a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r10);
        L5.D r42 = (L5.D) this.f16376b;
        T r7 = this.f16380f;
        z0 r102 = new z0(r42, this.f16378d, this.f16379e, r7, null);
        this.f16375a = 1;
        if (AbstractC1816w.c(this.f16377c, r102, this) != r02) goto L12;
        return r02;
    }
}
