package com.google.android.recaptcha.internal;

import B5.e;
import K2.h;
import L5.D;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
final class zzfh extends AbstractC1789i implements e {
    final /* synthetic */ zzfj zza;
    final /* synthetic */ zzbr zzb;
    final /* synthetic */ zzsp zzc;

    public zzfh(zzfj r12, zzbr r22, zzsp r32, InterfaceC1690d r42) {
        this.zza = r12;
        this.zzb = r22;
        this.zzc = r32;
        super(2, r42);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r42, InterfaceC1690d r52) {
        return new zzfh(this.zza, this.zzb, this.zzc, r52);
    }

    @Override // B5.e
    public final /* bridge */ /* synthetic */ Object invoke(Object r12, Object r22) {
        return ((zzfh) create((D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r52) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        h.R(r52);
        zzew r53 = null;
        r53 = zzfj.zza(this.zza).zza(this.zzb.zzd());     // Catch: Throwable -> L6 Exception -> L8 zzbd -> L10
        r53.zzc();     // Catch: Throwable -> L6 Exception -> L8 zzbd -> L10
        r53.zze(this.zzc.zzd());     // Catch: Throwable -> L6 Exception -> L8 zzbd -> L10
        zzsr r03 = (zzsr) r53.zza(zzsr.zzi());     // Catch: Throwable -> L6 Exception -> L8 zzbd -> L10
        r53.zzd();
        return r03;
    L6:
        th = move-exception;
        if (r53 == null) goto L17;
        r53.zzd();
    L17:
        throw th;
    L10:
        e = move-exception;
        throw e;     // Catch: Throwable -> L6
    L8:
        e = move-exception;
        throw new zzbd(zzbb.zzc, zzba.zzF, e.getMessage());     // Catch: Throwable -> L6
    }
}
