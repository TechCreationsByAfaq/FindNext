package a2;

import android.content.SharedPreferences;
import java.util.List;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class Q0 extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f7970a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f7971b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SharedPreferences f7972c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ S.X f7973d;

    public Q0(String r12, SharedPreferences r22, S.X r32, InterfaceC1690d r42) {
        this.f7971b = r12;
        this.f7972c = r22;
        this.f7973d = r32;
        super(2, r42);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r42, InterfaceC1690d r52) {
        SharedPreferences r02 = this.f7972c;
        S.X r12 = this.f7973d;
        return new Q0(this.f7971b, r02, r12, r52);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((Q0) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r42) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f7970a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r42);
    L12:
        if (this.f7971b == null) goto L15;
        EnumC0643w1 r43 = EnumC0643w1.f8655e;
    L18:
        List r03 = X0.f8104f;
        this.f7973d.setValue(r43);
        return C1514n.f14137a;
    L15:
        if (this.f7972c.contains("language") == false) goto L17;
        r43 = EnumC0643w1.f8653c;
        goto L18
    L17:
        r43 = EnumC0643w1.f8652b;
        goto L18
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r42);
        this.f7970a = 1;
        if (L5.F.i(550, this) != r02) goto L12;
        return r02;
    }
}
