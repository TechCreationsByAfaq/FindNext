package com.google.android.recaptcha.internal;

import s5.InterfaceC1690d;
import u5.AbstractC1783c;

/* loaded from: classes.dex */
final class zzdr extends AbstractC1783c {
    /* synthetic */ Object zza;
    final /* synthetic */ zzdt zzb;
    int zzc;
    zzdt zzd;
    zzen zze;

    public zzdr(zzdt r12, InterfaceC1690d r22) {
        this.zzb = r12;
        super(r22);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r32) {
        this.zza = r32;
        this.zzc |= Integer.MIN_VALUE;
        return this.zzb.zzo(0, this);
    }
}
