package com.google.android.recaptcha.internal;

import s5.InterfaceC1690d;
import u5.AbstractC1783c;

/* loaded from: classes.dex */
final class zzbp extends AbstractC1783c {
    Object zza;
    Object zzb;
    long zzc;
    long zzd;
    double zze;
    /* synthetic */ Object zzf;
    final /* synthetic */ zzbq zzg;
    int zzh;

    public zzbp(zzbq r12, InterfaceC1690d r22) {
        this.zzg = r12;
        super(r22);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r11) {
        this.zzf = r11;
        this.zzh |= Integer.MIN_VALUE;
        return this.zzg.zza(null, 0, 0, 0.0d, null, this);
    }
}
