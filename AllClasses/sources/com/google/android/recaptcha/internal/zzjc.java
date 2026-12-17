package com.google.android.recaptcha.internal;

import B5.e;
import K2.h;
import L5.D;
import android.content.Context;
import android.webkit.WebView;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
final class zzjc extends AbstractC1789i implements e {
    final /* synthetic */ zzjd zza;
    final /* synthetic */ Context zzb;

    public zzjc(zzjd r12, Context r22, InterfaceC1690d r32) {
        this.zza = r12;
        this.zzb = r22;
        super(2, r32);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        return new zzjc(this.zza, this.zzb, r42);
    }

    @Override // B5.e
    public final /* bridge */ /* synthetic */ Object invoke(Object r12, Object r22) {
        return ((zzjc) create((D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r22) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        h.R(r22);
        WebView r23 = zzjd.zza(this.zza);
        if (r23 != null) goto L5;
        r23 = new WebView(this.zzb);
    L5:
        zzjd.zzb(this.zza, r23);
        return r23;
    }
}
