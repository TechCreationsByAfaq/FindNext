package com.google.android.recaptcha.internal;

import B5.e;
import K2.h;
import L5.D;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
final class zzfb extends AbstractC1789i implements e {
    final /* synthetic */ zzff zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ zzto zzc;

    public zzfb(zzff r12, String r22, zzto r32, InterfaceC1690d r42) {
        this.zza = r12;
        this.zzb = r22;
        this.zzc = r32;
        super(2, r42);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r42, InterfaceC1690d r52) {
        return new zzfb(this.zza, this.zzb, this.zzc, r52);
    }

    @Override // B5.e
    public final /* bridge */ /* synthetic */ Object invoke(Object r12, Object r22) {
        return ((zzfb) create((D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r42) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        h.R(r42);
    L9:
        e = move-exception;
        throw e;
    L7:
        e = move-exception;
        throw new zzbd(zzbb.zzb, zzba.zzaw, e.getMessage());
    L4:
        if (zzff.zzb(this.zza).zzb(this.zzb) == false) goto L12;
        return zzff.zza(this.zza).zza(this.zzb, this.zzc);
    L12:
        throw new zzbd(zzbb.zzc, zzba.zzQ, null);     // Catch: Exception -> L7 zzbd -> L9
    }
}
