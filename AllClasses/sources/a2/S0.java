package a2;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.List;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class S0 extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i3.l f8019a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0602m f8020b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f8021c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f8022d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SharedPreferences f8023e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ S.X f8024f;

    public S0(i3.l r12, C0602m r22, boolean r32, Context r42, SharedPreferences r52, S.X r6, InterfaceC1690d r7) {
        this.f8019a = r12;
        this.f8020b = r22;
        this.f8021c = r32;
        this.f8022d = r42;
        this.f8023e = r52;
        this.f8024f = r6;
        super(2, r7);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r9, InterfaceC1690d r10) {
        SharedPreferences r52 = this.f8023e;
        S.X r6 = this.f8024f;
        C0602m r22 = this.f8020b;
        boolean r32 = this.f8021c;
        Context r42 = this.f8022d;
        return new S0(this.f8019a, r22, r32, r42, r52, r6, r10);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        S0 r13 = (S0) create((L5.D) r12, (InterfaceC1690d) r22);
        C1514n r23 = C1514n.f14137a;
        r13.invokeSuspend(r23);
        return r23;
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r9) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        K2.h.R(r9);
        C1514n r92 = C1514n.f14137a;
        i3.l r03 = this.f8019a;
        if (r03 == null) goto L24;
        String r04 = ((j3.e) r03).f12733b.f12724a;
        if (r04 == null) goto L24;
        C0602m r12 = this.f8020b;
        S.X r22 = this.f8024f;
        if (r12.f8423a == false) goto L14;
        List r32 = X0.f8104f;
        if (((C0638v0) r22.getValue()) == null) goto L14;
        if (this.f8021c == true) goto L14;
        O5.S r33 = C0642w0.f8647a;
        C0642w0.b(this.f8022d, null);
    L14:
        String r13 = r12.f8425c;
        if (r13 != null) goto L17;
        return r92;
    L17:
        SharedPreferences r34 = this.f8023e;
        if (r34.getBoolean("familyLocationSharing", false) == false) goto L20;
    L21:
        r34.edit().remove("familyLocationSharing").remove("familyLocationRevoking").apply();
        List r35 = X0.f8104f;
        if (((C0638v0) r22.getValue()) != null) goto L24;
        O5.S r23 = C0642w0.f8647a;
        C0642w0.a(r04, r13);
        goto L24
    L20:
        if (r34.getBoolean("familyLocationRevoking", false) == true) goto L21;
    L24:
        return r92;
    }
}
