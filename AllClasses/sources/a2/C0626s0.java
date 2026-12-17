package a2;

import com.findnext.app.LiveLocationService;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* renamed from: a2.s0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0626s0 extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f8552a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0638v0 f8553b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ LiveLocationService f8554c;

    public C0626s0(C0638v0 r12, LiveLocationService r22, InterfaceC1690d r32) {
        this.f8553b = r12;
        this.f8554c = r22;
        super(2, r32);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        return new C0626s0(this.f8553b, this.f8554c, r42);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((C0626s0) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r7) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f8552a;
        C0638v0 r22 = this.f8553b;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r7);
    L11:
        O5.S r72 = C0642w0.f8647a;
        if (C0642w0.f8647a.getValue() != r22) goto L15;
        C0642w0.b(this.f8554c, "Live sharing ended.");
    L15:
        return C1514n.f14137a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r7);
        long r42 = r22.a();
        this.f8552a = 1;
        if (L5.F.i(r42, this) != r02) goto L11;
        return r02;
    }
}
