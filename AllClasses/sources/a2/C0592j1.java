package a2;

import android.content.Context;
import android.content.SharedPreferences;
import d.C0966h;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* renamed from: a2.j1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0592j1 extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ N1 f8357a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f8358b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0966h f8359c;

    public C0592j1(N1 r12, Context r22, C0966h r32, InterfaceC1690d r42) {
        this.f8357a = r12;
        this.f8358b = r22;
        this.f8359c = r32;
        super(2, r42);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r42, InterfaceC1690d r52) {
        Context r02 = this.f8358b;
        C0966h r12 = this.f8359c;
        return new C0592j1(this.f8357a, r02, r12, r52);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        C0592j1 r13 = (C0592j1) create((L5.D) r12, (InterfaceC1690d) r22);
        C1514n r23 = C1514n.f14137a;
        r13.invokeSuspend(r23);
        return r23;
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r42) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        K2.h.R(r42);
        C1514n r43 = C1514n.f14137a;
        if (this.f8357a == null) goto L10;
        Context r03 = this.f8358b;
        if (AbstractC0623r1.j(r03) != EnumC0554a.f8161a) goto L10;
        SharedPreferences r04 = r03.getSharedPreferences("findnext", 0);
        if (r04.getBoolean("dashboardLocationAsked", false) == true) goto L10;
        r04.edit().putBoolean("dashboardLocationAsked", true).apply();
        C0966h r12 = this.f8359c;
        r12.a(new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"});
    L10:
        return r43;
    }
}
