package com.google.android.recaptcha.internal;

import B5.e;
import K2.h;
import L5.D;
import L5.F;
import L5.H0;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
final class zzdg extends AbstractC1789i implements e {
    Object zza;
    int zzb;
    final /* synthetic */ zzdt zzc;
    final /* synthetic */ String zzd;
    final /* synthetic */ long zze;
    final /* synthetic */ zzsp zzf;

    public zzdg(zzdt r12, String r22, long r32, zzsp r52, InterfaceC1690d r6) {
        this.zzc = r12;
        this.zzd = r22;
        this.zze = r32;
        this.zzf = r52;
        super(2, r6);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r8, InterfaceC1690d r9) {
        return new zzdg(this.zzc, this.zzd, this.zze, this.zzf, r9);
    }

    @Override // B5.e
    public final /* bridge */ /* synthetic */ Object invoke(Object r12, Object r22) {
        return ((zzdg) create((D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r9) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        if (this.zzb == 0) goto L13;
        zzen r03 = (zzen) this.zza;
        h.R(r9);     // Catch: Exception -> L7 zzbd -> L9 H0 -> L11
    L17:
        return (zzsr) r9;
    L11:
        H0 e6 = e;
    L33:
        zzbd r92 = zzdt.zzb(this.zzc, e6, new zzbd(zzbb.zzc, zzba.zzb, e6.getMessage()));
        r03.zzb(r92);
        throw r92;
    L9:
        zzbd e7 = e;
    L30:
        zzbd r93 = zzdt.zzb(this.zzc, e7, e7);
        r03.zzb(r93);
        throw r93;
    L7:
        Exception e8 = e;
    L27:
        zzbd r94 = zzdt.zzb(this.zzc, e8, new zzbd(zzbb.zzc, zzba.zzZ, e8.getMessage()));
        r03.zzb(r94);
        throw r94;
    L13:
        h.R(r9);
        zzen r95 = zzdt.zzf(this.zzc, this.zzd).zzf(28);
        long r12 = this.zze;     // Catch: Exception -> L20 zzbd -> L22 H0 -> L24
        zzdf r32 = new zzdf(this.zzc, this.zzf, r95, null);     // Catch: Exception -> L20 zzbd -> L22 H0 -> L24
        this.zza = r95;     // Catch: Exception -> L20 zzbd -> L22 H0 -> L24
        this.zzb = 1;     // Catch: Exception -> L20 zzbd -> L22 H0 -> L24
        Object r13 = F.H(r12, r32, this);     // Catch: Exception -> L20 zzbd -> L22 H0 -> L24
        if (r13 == r02) goto L19;
        r03 = r95;
        r9 = r13;
        goto L17
    L19:
        return r02;
    L24:
        e = move-exception;
        r03 = r95;
        e6 = e;
    L22:
        e = move-exception;
        r03 = r95;
        e7 = e;
    L20:
        e = move-exception;
        r03 = r95;
        e8 = e;
        goto L27
    }
}
