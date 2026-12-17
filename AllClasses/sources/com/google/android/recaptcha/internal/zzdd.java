package com.google.android.recaptcha.internal;

import s5.InterfaceC1690d;
import u5.AbstractC1783c;

/* loaded from: classes.dex */
final class zzdd extends AbstractC1783c {
    /* synthetic */ Object zza;
    final /* synthetic */ zzdt zzb;
    int zzc;
    zzen zzd;

    public zzdd(zzdt r12, InterfaceC1690d r22) {
        this.zzb = r12;
        super(r22);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r42) {
        this.zza = r42;
        this.zzc |= Integer.MIN_VALUE;
        return this.zzb.zzl(null, 0, this);
    }
}
