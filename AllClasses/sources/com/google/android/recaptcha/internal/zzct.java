package com.google.android.recaptcha.internal;

import B5.e;
import K2.h;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
final class zzct extends AbstractC1789i implements e {
    Object zza;
    int zzb;
    /* synthetic */ Object zzc;
    final /* synthetic */ zzcv zzd;
    final /* synthetic */ String zze;
    final /* synthetic */ long zzf;
    final /* synthetic */ zzcn zzg;
    final /* synthetic */ zzch zzh;
    final /* synthetic */ zzbi zzi;

    public zzct(zzcv r12, String r22, long r32, zzcn r52, zzbi r6, zzch r7, InterfaceC1690d r8) {
        this.zzd = r12;
        this.zze = r22;
        this.zzf = r32;
        this.zzg = r52;
        this.zzi = r6;
        this.zzh = r7;
        super(2, r8);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r11, InterfaceC1690d r12) {
        zzct r9 = new zzct(this.zzd, this.zze, this.zzf, this.zzg, this.zzi, this.zzh, r12);
        r9.zzc = r11;
        return r9;
    }

    @Override // B5.e
    public final /* bridge */ /* synthetic */ Object invoke(Object r12, Object r22) {
        return ((zzct) create((zzek) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r6) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        if (this.zzb == 0) goto L5;
        zzcn r03 = (zzcn) this.zza;
        zzek r12 = (zzek) this.zzc;
        h.R(r6);
    L15:
        zzdc r32 = new zzdc(r03, this.zze, this.zzi, r12);
        zzcv.zzb(this.zzd, r32);
        return r32;
    L5:
        h.R(r6);
        r12 = (zzek) this.zzc;
        zzdc r62 = zzcv.zza(this.zzd, this.zze);
        if (r62 == null) goto L8;
        return r62;
    L8:
        zzcv.zzc(this.zzd, this.zzf);
        zzcn r63 = this.zzg;
        if (r63 != null) goto L11;
        r63 = zzcv.zze(this.zzd, this.zze, this.zzi, this.zzh, r12);
    L11:
        long r22 = this.zzf;
        this.zzc = r12;
        this.zza = r63;
        this.zzb = 1;
        if (r63.zzb(r22, this) != r02) goto L14;
        return r02;
    L14:
        r03 = r63;
        goto L15
    }
}
