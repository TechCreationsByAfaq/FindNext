package com.google.android.recaptcha.internal;

import B5.e;
import K2.h;
import L5.D;
import android.app.Application;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
final class zzcp extends AbstractC1789i implements e {
    int zza;
    final /* synthetic */ Application zzb;
    final /* synthetic */ String zzc;

    public zzcp(Application r12, String r22, InterfaceC1690d r32) {
        this.zzb = r12;
        this.zzc = r22;
        super(2, r32);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        return new zzcp(this.zzb, this.zzc, r42);
    }

    @Override // B5.e
    public final /* bridge */ /* synthetic */ Object invoke(Object r12, Object r22) {
        return ((zzcp) create((D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r42) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.zza;
        h.R(r42);
        if (r12 != 0) goto L8;
        Application r43 = this.zzb;
        String r13 = this.zzc;
        this.zza = 1;
        r42 = zzcq.zzd(r43, r13, this);
        if (r42 != r02) goto L8;
        return r02;
    L8:
        return r42;
    }
}
