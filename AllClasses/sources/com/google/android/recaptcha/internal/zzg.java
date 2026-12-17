package com.google.android.recaptcha.internal;

import B5.e;
import K2.h;
import L5.D;
import o5.C1510j;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
final class zzg extends AbstractC1789i implements e {
    int zza;
    final /* synthetic */ zze zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ long zzd;

    public zzg(zze r12, String r22, long r32, InterfaceC1690d r52) {
        this.zzb = r12;
        this.zzc = r22;
        this.zzd = r32;
        super(2, r52);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r7, InterfaceC1690d r8) {
        return new zzg(this.zzb, this.zzc, this.zzd, r8);
    }

    @Override // B5.e
    public final /* bridge */ /* synthetic */ Object invoke(Object r12, Object r22) {
        return ((zzg) create((D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r6) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.zza;
        h.R(r6);
        if (r12 == 0) goto L5;
        Object r62 = ((C1510j) r6).f14129a;
    L9:
        return new C1510j(r62);
    L5:
        zze r63 = this.zzb;
        String r13 = this.zzc;
        long r22 = this.zzd;
        this.zza = 1;
        r62 = r63.zzc(r13, r22, this);
        if (r62 != r02) goto L9;
        return r02;
    }
}
