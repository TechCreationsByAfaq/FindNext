package a2;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.List;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class G1 extends AbstractC1789i implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public int f7767a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f7768b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f7769c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SharedPreferences f7770d;

    public G1(Context r12, List r22, SharedPreferences r32, InterfaceC1690d r42) {
        this.f7768b = r12;
        this.f7769c = r22;
        this.f7770d = r32;
        super(1, r42);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(InterfaceC1690d r52) {
        List r12 = this.f7769c;
        SharedPreferences r22 = this.f7770d;
        return new G1(this.f7768b, r12, r22, r52);
    }

    @Override // B5.c
    public final Object invoke(Object r22) {
        return ((G1) create((InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r42) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f7767a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r42);
    L11:
        this.f7770d.edit().putBoolean("monitoringUnavailable", false).apply();
        return C1514n.f14137a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r42);
        this.f7767a = 1;
        if (K2.h.g(this.f7768b, this.f7769c, this) != r02) goto L11;
        return r02;
    }
}
