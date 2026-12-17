package com.google.android.recaptcha.internal;

import s5.InterfaceC1690d;
import u5.AbstractC1783c;

/* loaded from: classes.dex */
final class zzcu extends AbstractC1783c {
    /* synthetic */ Object zza;
    final /* synthetic */ zzcv zzb;
    int zzc;
    zzen zzd;

    public zzcu(zzcv r12, InterfaceC1690d r22) {
        this.zzb = r12;
        super(r22);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r32) {
        this.zza = r32;
        this.zzc |= Integer.MIN_VALUE;
        return zzcv.zzi(this.zzb, null, 0, null, this);
    }
}
