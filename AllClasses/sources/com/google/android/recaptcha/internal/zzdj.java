package com.google.android.recaptcha.internal;

import s5.InterfaceC1690d;
import u5.AbstractC1783c;

/* loaded from: classes.dex */
final class zzdj extends AbstractC1783c {
    Object zza;
    /* synthetic */ Object zzb;
    final /* synthetic */ zzdt zzc;
    int zzd;

    public zzdj(zzdt r12, InterfaceC1690d r22) {
        this.zzc = r12;
        super(r22);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r42) {
        this.zzb = r42;
        this.zzd |= Integer.MIN_VALUE;
        return zzdt.zzk(this.zzc, null, 0, this);
    }
}
