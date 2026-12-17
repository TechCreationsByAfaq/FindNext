package com.google.android.recaptcha.internal;

import B5.e;
import K2.h;
import L5.D;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
final class zzaj extends AbstractC1789i implements e {
    int zza;
    final /* synthetic */ zzan zzb;

    public zzaj(zzan r12, InterfaceC1690d r22) {
        this.zzb = r12;
        super(2, r22);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r22, InterfaceC1690d r32) {
        return new zzaj(this.zzb, r32);
    }

    @Override // B5.e
    public final /* bridge */ /* synthetic */ Object invoke(Object r12, Object r22) {
        return ((zzaj) create((D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r32) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.zza;
        h.R(r32);
        if (r12 != 0) goto L9;
        zzan.zzh(this.zzb, zzao.zza);
        zzan r33 = this.zzb;
        this.zza = 1;
        if (r33.zze(this) != r02) goto L9;
        return r02;
    L9:
        return C1514n.f14137a;
    }
}
