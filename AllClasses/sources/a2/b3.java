package a2;

import S.C0463c0;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class b3 extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f8201a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0638v0 f8202b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0463c0 f8203c;

    public b3(C0638v0 r12, C0463c0 r22, InterfaceC1690d r32) {
        this.f8202b = r12;
        this.f8203c = r22;
        super(2, r32);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        return new b3(this.f8202b, this.f8203c, r42);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((b3) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x002c -> B:14:0x002f). Please report as a decompilation issue!!! */
    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r9) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f8201a;
        C0463c0 r22 = this.f8203c;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r9);
    L14:
        r22.g(this.f8202b.a());
    L10:
        if (r22.f() <= 0) goto L16;
        this.f8201a = 1;
        if (L5.F.i(1000, this) != r02) goto L14;
        return r02;
    L16:
        return C1514n.f14137a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r9);
        goto L10
    }
}
