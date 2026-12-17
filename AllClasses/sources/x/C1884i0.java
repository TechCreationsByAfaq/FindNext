package x;

import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* renamed from: x.i0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1884i0 extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f16556a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1888k0 f16557b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f16558c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f16559d;

    public C1884i0(C1888k0 r12, float r22, float r32, InterfaceC1690d r42) {
        this.f16557b = r12;
        this.f16558c = r22;
        this.f16559d = r32;
        super(2, r42);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r42, InterfaceC1690d r52) {
        float r02 = this.f16558c;
        float r12 = this.f16559d;
        return new C1884i0(this.f16557b, r02, r12, r52);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((C1884i0) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r6) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f16556a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r6);
    L12:
        return C1514n.f14137a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r6);
        C1903s0 r62 = this.f16557b.f16585H;
        long r32 = I2.b.j(this.f16558c, this.f16559d);
        this.f16556a = 1;
        if (androidx.compose.foundation.gestures.a.a(r62, r32, this) != r02) goto L12;
        return r02;
    }
}
