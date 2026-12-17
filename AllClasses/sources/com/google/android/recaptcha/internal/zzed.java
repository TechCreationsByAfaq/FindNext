package com.google.android.recaptcha.internal;

import com.google.android.recaptcha.RecaptchaAction;
import s5.InterfaceC1690d;
import u5.AbstractC1783c;

/* loaded from: classes.dex */
final class zzed extends AbstractC1783c {
    double zza;
    /* synthetic */ Object zzb;
    final /* synthetic */ zzef zzc;
    int zzd;
    zzef zze;
    String zzf;
    RecaptchaAction zzg;

    public zzed(zzef r12, InterfaceC1690d r22) {
        this.zzc = r12;
        super(r22);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r7) {
        this.zzb = r7;
        this.zzd |= Integer.MIN_VALUE;
        return this.zzc.zza(null, null, 0, this);
    }
}
