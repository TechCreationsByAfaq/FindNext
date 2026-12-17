package com.google.android.recaptcha.internal;

import s5.InterfaceC1690d;
import u5.AbstractC1783c;

/* loaded from: classes.dex */
final class zzdw extends AbstractC1783c {
    long zza;
    /* synthetic */ Object zzb;
    final /* synthetic */ zzec zzc;
    int zzd;
    zzec zze;

    public zzdw(zzec r12, InterfaceC1690d r22) {
        this.zzc = r12;
        super(r22);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r32) {
        this.zzb = r32;
        this.zzd |= Integer.MIN_VALUE;
        return zzec.zzf(this.zzc, 0, this);
    }
}
