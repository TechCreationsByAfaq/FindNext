package com.google.android.recaptcha.internal;

import s5.InterfaceC1690d;
import u5.AbstractC1783c;

/* loaded from: classes.dex */
final class zzdb extends AbstractC1783c {
    /* synthetic */ Object zza;
    final /* synthetic */ zzdc zzb;
    int zzc;
    zzen zzd;

    public zzdb(zzdc r12, InterfaceC1690d r22) {
        this.zzb = r12;
        super(r22);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r22) {
        this.zza = r22;
        this.zzc |= Integer.MIN_VALUE;
        return zzdc.zzc(this.zzb, null, null, this);
    }
}
