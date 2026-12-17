package b1;

import L5.D;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class e extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f9476a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f9477b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i f9478c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f9479d;

    public e(boolean r12, i r22, long r32, InterfaceC1690d r52) {
        this.f9477b = r12;
        this.f9478c = r22;
        this.f9479d = r32;
        super(2, r52);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r7, InterfaceC1690d r8) {
        i r22 = this.f9478c;
        long r32 = this.f9479d;
        return new e(this.f9477b, r22, r32, r8);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((e) create((D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r11) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f9476a;
        if (r12 == 0) goto L10;
        if (r12 == 1) goto L9;
        if (r12 == 2) goto L9;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L9:
        K2.h.R(r11);
    L19:
        return C1514n.f14137a;
    L10:
        K2.h.R(r11);
        i r112 = this.f9478c;
        if (this.f9477b == true) goto L15;
        this.f9476a = 1;
        long r7 = this.f9479d;
        if (r112.f9490a.a(0, r7, this) != r02) goto L19;
        return r02;
    L15:
        this.f9476a = 2;
        long r22 = this.f9479d;
        if (r112.f9490a.a(r22, 0, this) != r02) goto L19;
        return r02;
    }
}
