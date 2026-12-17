package com.google.android.recaptcha.internal;

import B5.c;
import K2.h;
import L5.C0316u;
import L5.InterfaceC0315t;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
final class zzea extends AbstractC1789i implements c {
    Object zza;
    int zzb;
    final /* synthetic */ zzec zzc;
    final /* synthetic */ long zzd;
    final /* synthetic */ InterfaceC0315t zze;

    public zzea(zzec r12, long r22, InterfaceC0315t r42, InterfaceC1690d r52) {
        this.zzc = r12;
        this.zzd = r22;
        this.zze = r42;
        super(1, r52);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(InterfaceC1690d r8) {
        return new zzea(this.zzc, this.zzd, this.zze, r8);
    }

    @Override // B5.c
    public final /* bridge */ /* synthetic */ Object invoke(Object r22) {
        return ((zzea) create((InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r8) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.zzb;
        if (r12 == 0) goto L15;
        if (r12 == 1) goto L10;
        zzen r03 = (zzen) this.zza;
        h.R(r8);     // Catch: zzbd -> L8
    L23:
        r03.zza();     // Catch: zzbd -> L8
        zzec.zzj(this.zzc, zzcm.zzb());     // Catch: zzbd -> L8
        InterfaceC0315t r82 = this.zze;     // Catch: zzbd -> L8
        C0316u r83 = (C0316u) r82;     // Catch: zzbd -> L8
        return Boolean.valueOf(r83.J(C1514n.f14137a));
    L8:
        zzbd e6 = e;
    L29:
        zzec.zzi(this.zzc, e6);
        r03.zzb(e6);
        throw e6;
    L10:
        zzen r13 = (zzen) this.zza;
        h.R(r8);     // Catch: zzbd -> L13
    L19:
        zzsc r84 = (zzsc) r8;     // Catch: zzbd -> L13
        zzec.zzh(this.zzc, r84);     // Catch: zzbd -> L13
        zzdt r22 = zzec.zzc(this.zzc);     // Catch: zzbd -> L13
        long r32 = this.zzd;     // Catch: zzbd -> L13
        this.zza = r13;     // Catch: zzbd -> L13
        this.zzb = 2;     // Catch: zzbd -> L13
        if (r22.zzn(r84, r32, this) == r02) goto L26;
        r03 = r13;
    L26:
        return r02;
    L13:
        e6 = e;
        r03 = r13;
        goto L29
    L15:
        h.R(r8);
        zzen r85 = zzec.zzd(this.zzc).zzf(41);
        zzdt r14 = zzec.zzc(this.zzc);     // Catch: zzbd -> L27
        long r33 = this.zzd;     // Catch: zzbd -> L27
        this.zza = r85;     // Catch: zzbd -> L27
        this.zzb = 1;     // Catch: zzbd -> L27
        Object r15 = r14.zzo(r33, this);     // Catch: zzbd -> L27
        if (r15 == r02) goto L26;
        r13 = r85;
        r8 = r15;
    L27:
        e = move-exception;
        r03 = r85;
        e6 = e;
        goto L29
    }
}
