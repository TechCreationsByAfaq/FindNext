package com.google.android.recaptcha.internal;

import B5.e;
import K2.h;
import L5.D;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
final class zzdf extends AbstractC1789i implements e {
    int zza;
    final /* synthetic */ zzdt zzb;
    final /* synthetic */ zzsp zzc;
    final /* synthetic */ zzen zzd;

    public zzdf(zzdt r12, zzsp r22, zzen r32, InterfaceC1690d r42) {
        this.zzb = r12;
        this.zzc = r22;
        this.zzd = r32;
        super(2, r42);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r42, InterfaceC1690d r52) {
        return new zzdf(this.zzb, this.zzc, this.zzd, r52);
    }

    @Override // B5.e
    public final /* bridge */ /* synthetic */ Object invoke(Object r12, Object r22) {
        return ((zzdf) create((D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r52) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.zza;
        h.R(r52);
        if (r12 != 0) goto L8;
        zzdt r53 = this.zzb;
        zzsp r13 = this.zzc;
        zzfj r22 = zzdt.zzh(r53);
        zzbr r54 = zzdt.zzd(r53);
        this.zza = 1;
        r52 = r22.zzb(r54, r13, this);
        if (r52 != r02) goto L8;
        return r02;
    L8:
        zzsr r55 = (zzsr) r52;
        this.zzd.zza();
        return r55;
    }
}
