package com.google.android.recaptcha.internal;

import B5.e;
import K2.h;
import L5.D;
import L5.F;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
final class zziz extends AbstractC1789i implements e {
    Object zza;
    int zzb;
    final /* synthetic */ zzja zzc;
    final /* synthetic */ zzen zzd;

    public zziz(zzja r12, zzen r22, InterfaceC1690d r32) {
        this.zzc = r12;
        this.zzd = r22;
        super(2, r32);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        return new zziz(this.zzc, this.zzd, r42);
    }

    @Override // B5.e
    public final /* bridge */ /* synthetic */ Object invoke(Object r12, Object r22) {
        return ((zziz) create((D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r6) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.zzb;
        if (r12 == 0) goto L12;
        if (r12 == 1) goto L10;
        if (r12 == 2) goto L7;
        zzbd r03 = (zzbd) this.zza;
        h.R(r6);
    L22:
        this.zzd.zzb(r03);
    L24:
        return C1514n.f14137a;
    L7:
        h.R(r6);     // Catch: Exception -> L8
        goto L24
    L10:
        h.R(r6);     // Catch: Exception -> L8
    L15:
        zziy r62 = new zziy(this.zzc, this.zzd, null);     // Catch: Exception -> L8
        this.zzb = 2;     // Catch: Exception -> L8
        if (F.H(20000, r62, this) != r02) goto L24;
    L20:
        return r02;
    L12:
        h.R(r6);
        zzja r63 = this.zzc;     // Catch: Exception -> L8
        this.zzb = 1;     // Catch: Exception -> L8
        if (r63.zzx(this) == r02) goto L20;
    L8:
        e = move-exception;
        e.getMessage();
        zzbd r64 = zzf.zza(e, new zzbd(zzbb.zzb, zzba.zzV, e.getMessage()));
        zzcb r13 = this.zzc.zzm();
        zzje r22 = zzje.zza;
        this.zza = r64;
        this.zzb = 3;
        if (r13.zzc(r22, this) == r02) goto L20;
        r03 = r64;
        goto L22
    }
}
