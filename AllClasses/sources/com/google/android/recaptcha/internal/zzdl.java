package com.google.android.recaptcha.internal;

import B5.e;
import K2.h;
import L5.D;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
final class zzdl extends AbstractC1789i implements e {
    int zza;
    final /* synthetic */ zzdt zzb;
    final /* synthetic */ zzsc zzc;
    final /* synthetic */ long zzd;

    public zzdl(zzdt r12, zzsc r22, long r32, InterfaceC1690d r52) {
        this.zzb = r12;
        this.zzc = r22;
        this.zzd = r32;
        super(2, r52);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r7, InterfaceC1690d r8) {
        return new zzdl(this.zzb, this.zzc, this.zzd, r8);
    }

    @Override // B5.e
    public final /* bridge */ /* synthetic */ Object invoke(Object r12, Object r22) {
        return ((zzdl) create((D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r6) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.zza;
        h.R(r6);
        if (r12 != 0) goto L9;
        zzdt r62 = this.zzb;
        zzsc r13 = this.zzc;
        long r22 = this.zzd;
        this.zza = 1;
        if (zzdt.zzk(r62, r13, r22, this) != r02) goto L9;
        return r02;
    L9:
        return C1514n.f14137a;
    }
}
