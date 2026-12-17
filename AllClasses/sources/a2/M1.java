package a2;

import android.content.Context;
import java.util.List;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class M1 extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f7895a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f7896b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f7897c;

    public M1(Context r12, List r22, InterfaceC1690d r32) {
        this.f7896b = r12;
        this.f7897c = r22;
        super(2, r32);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        return new M1(this.f7896b, this.f7897c, r42);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((M1) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r42) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f7895a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r42);
    L12:
        return Boolean.TRUE;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r42);
        this.f7895a = 1;
        List r43 = this.f7897c;
        if (K2.h.g(this.f7896b, r43, this) != r02) goto L12;
        return r02;
    }
}
