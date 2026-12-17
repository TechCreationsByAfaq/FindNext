package com.google.android.recaptcha.internal;

import B5.c;
import K2.h;
import L5.F;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
final class zzdy extends AbstractC1789i implements c {
    int zza;
    final /* synthetic */ long zzb;
    final /* synthetic */ zzec zzc;

    public zzdy(long r12, zzec r32, InterfaceC1690d r42) {
        this.zzb = r12;
        this.zzc = r32;
        super(1, r42);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(InterfaceC1690d r52) {
        return new zzdy(this.zzb, this.zzc, r52);
    }

    @Override // B5.c
    public final /* bridge */ /* synthetic */ Object invoke(Object r22) {
        return ((zzdy) create((InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r6) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.zza;
        h.R(r6);
        if (r12 != 0) goto L9;
        long r13 = this.zzb;
        zzdx r32 = new zzdx(this.zzc, null);
        this.zza = 1;
        if (F.H(r13, r32, this) != r02) goto L9;
        return r02;
    L9:
        return C1514n.f14137a;
    }
}
