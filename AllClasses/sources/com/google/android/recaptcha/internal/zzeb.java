package com.google.android.recaptcha.internal;

import B5.e;
import K2.h;
import L5.C0316u;
import L5.D;
import L5.InterfaceC0315t;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
final class zzeb extends AbstractC1789i implements e {
    int zza;
    final /* synthetic */ zzec zzb;
    final /* synthetic */ InterfaceC0315t zzc;
    final /* synthetic */ long zzd;

    public zzeb(zzec r12, InterfaceC0315t r22, long r32, InterfaceC1690d r52) {
        this.zzb = r12;
        this.zzc = r22;
        this.zzd = r32;
        super(2, r52);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r7, InterfaceC1690d r8) {
        return new zzeb(this.zzb, this.zzc, this.zzd, r8);
    }

    @Override // B5.e
    public final /* bridge */ /* synthetic */ Object invoke(Object r12, Object r22) {
        return ((zzeb) create((D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r12) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        if (this.zza == 0) goto L8;
        h.R(r12);     // Catch: zzbd -> L6
    L12:
        ((Boolean) r12).getClass();     // Catch: zzbd -> L6
    L16:
        return C1514n.f14137a;
    L8:
        h.R(r12);
        zzbq r13 = zzbq.zza;     // Catch: zzbd -> L6
        zzdz r22 = new zzdz(this.zzb);     // Catch: zzbd -> L6
        zzea r9 = new zzea(this.zzb, this.zzd, this.zzc, null);     // Catch: zzbd -> L6
        this.zza = 1;     // Catch: zzbd -> L6
        r12 = r13.zza(r22, 100, 1000, 2.0d, r9, this);     // Catch: zzbd -> L6
        if (r12 != r02) goto L12;
        return r02;
    L6:
        e = move-exception;
        zzec.zzj(this.zzb, zzcm.zza());
        ((C0316u) this.zzc).X(e);
        goto L16
    }
}
