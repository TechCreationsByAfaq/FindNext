package com.google.android.recaptcha.internal;

import o5.C1510j;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1783c;

/* loaded from: classes.dex */
final class zzc extends AbstractC1783c {
    Object zza;
    /* synthetic */ Object zzb;
    final /* synthetic */ zze zzc;
    int zzd;
    zzen zze;

    public zzc(zze r12, InterfaceC1690d r22) {
        this.zzc = r12;
        super(r22);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r42) {
        this.zzb = r42;
        this.zzd |= Integer.MIN_VALUE;
        Object r43 = this.zzc.zze(0, null, this);
        if (r43 != EnumC1740a.f15587a) goto L6;
        return r43;
    L6:
        return new C1510j(r43);
    }
}
