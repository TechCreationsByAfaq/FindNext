package a2;

import a.AbstractC0552a;
import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.gms.internal.location.zzct;
import com.google.android.gms.tasks.Task;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class H1 extends AbstractC1789i implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public int f7779a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f7780b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0594k f7781c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SharedPreferences f7782d;

    public H1(Context r12, C0594k r22, SharedPreferences r32, InterfaceC1690d r42) {
        this.f7780b = r12;
        this.f7781c = r22;
        this.f7782d = r32;
        super(1, r42);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(InterfaceC1690d r52) {
        C0594k r12 = this.f7781c;
        SharedPreferences r22 = this.f7782d;
        return new H1(this.f7780b, r12, r22, r52);
    }

    @Override // B5.c
    public final Object invoke(Object r22) {
        return ((H1) create((InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r52) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f7779a;
        C0594k r22 = this.f7781c;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r52);
    L11:
        this.f7782d.edit().remove("place:".concat(r22.f8376a)).apply();
        return C1514n.f14137a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r52);
        int r53 = Q2.r.f5820a;
        Task<Void> r54 = new zzct(this.f7780b).removeGeofences(v0.c.W(r22.f8376a));
        kotlin.jvm.internal.l.f(r54, "removeGeofences(...)");
        this.f7779a = 1;
        if (AbstractC0552a.w(r54, this) != r02) goto L11;
        return r02;
    }
}
