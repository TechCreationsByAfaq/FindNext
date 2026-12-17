package com.google.android.recaptcha.internal;

import o5.C1510j;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1783c;

/* loaded from: classes.dex */
final class zza extends AbstractC1783c {
    Object zza;
    long zzb;
    /* synthetic */ Object zzc;
    final /* synthetic */ zze zzd;
    int zze;
    String zzf;
    zzen zzg;

    public zza(zze r12, InterfaceC1690d r22) {
        this.zzd = r12;
        super(r22);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r42) {
        this.zzc = r42;
        this.zze |= Integer.MIN_VALUE;
        Object r43 = this.zzd.zzc(null, 0, this);
        if (r43 != EnumC1740a.f15587a) goto L6;
        return r43;
    L6:
        return new C1510j(r43);
    }
}
