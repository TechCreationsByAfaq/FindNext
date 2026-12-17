package I;

import L5.InterfaceC0302j0;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class m extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f2889a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0302j0 f2890b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ o f2891c;

    public m(InterfaceC0302j0 r12, o r22, InterfaceC1690d r32) {
        this.f2890b = r12;
        this.f2891c = r22;
        super(2, r32);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        return new m(this.f2890b, this.f2891c, r42);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        ((m) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
        return EnumC1740a.f15587a;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0055 -> B:21:0x003a). Please report as a decompilation issue!!! */
    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r10) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f2889a;
        o r8 = this.f2891c;
        if (r12 == 0) goto L16;
        if (r12 == 1) goto L15;
        if (r12 == 2) goto L13;
        if (r12 != 3) goto L12;
        K2.h.R(r10);     // Catch: Throwable -> L9
    L21:
        r8.f2895b.g(1.0f);     // Catch: Throwable -> L9
        this.f2889a = 2;     // Catch: Throwable -> L9
        if (L5.F.i(500, this) != r02) goto L24;
        return r02;
    L24:
        r8.f2895b.g(0.0f);     // Catch: Throwable -> L9
        this.f2889a = 3;     // Catch: Throwable -> L9
        if (L5.F.i(500, this) != r02) goto L21;
        return r02;
    L12:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L13:
        K2.h.R(r10);     // Catch: Throwable -> L9
        goto L24
    L15:
        K2.h.R(r10);
        goto L21
    L16:
        K2.h.R(r10);
        InterfaceC0302j0 r102 = this.f2890b;
        if (r102 == null) goto L21;
        this.f2889a = 1;
        if (L5.F.g(r102, this) != r02) goto L21;
        return r02;
    L9:
        th = move-exception;
        r8.f2895b.g(0.0f);
        throw th;
    }
}
