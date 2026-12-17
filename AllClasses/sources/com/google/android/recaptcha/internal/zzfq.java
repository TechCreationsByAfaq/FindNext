package com.google.android.recaptcha.internal;

import B5.e;
import K2.h;
import L5.D;
import L5.F;
import java.util.List;
import o5.C1514n;
import p5.AbstractC1545k;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
final class zzfq extends AbstractC1789i implements e {
    int zza;
    final /* synthetic */ zzgd zzb;
    final /* synthetic */ List zzc;
    final /* synthetic */ zzft zzd;
    private /* synthetic */ Object zze;

    public zzfq(zzgd r12, List r22, zzft r32, InterfaceC1690d r42) {
        this.zzb = r12;
        this.zzc = r22;
        this.zzd = r32;
        super(2, r42);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r52, InterfaceC1690d r6) {
        zzfq r02 = new zzfq(this.zzb, this.zzc, this.zzd, r6);
        r02.zze = r52;
        return r02;
    }

    @Override // B5.e
    public final /* bridge */ /* synthetic */ Object invoke(Object r12, Object r22) {
        return ((zzfq) create((D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r12) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r13 = this.zza;
        C1514n r22 = C1514n.f14137a;
        h.R(r12);
        if (r13 != 0) goto L19;
        D r122 = (D) this.zze;
    L6:
        zzgd r14 = this.zzb;
        if (r14.zza() < 0) goto L19;
        List r32 = this.zzc;
        if (r14.zza() >= r32.size()) goto L19;
        if (F.s(r122) == false) goto L19;
        zzuf r15 = (zzuf) this.zzc.get(this.zzb.zza());
        zzft.zzf(this.zzd, r15, this.zzb);     // Catch: Exception -> L15
    L15:
        e = move-exception;
        r15.zzk();
        new Integer(r15.zzg());
        AbstractC1545k.z0(r15.zzj(), null, null, null, new zzfp(this.zzd), 31);
        zzft r16 = this.zzd;
        zzgd r33 = this.zzb;
        this.zza = 1;
        if (zzft.zzd(r16, e, r33, this) != r02) goto L19;
        return r02;
    L19:
        return r22;
    }
}
