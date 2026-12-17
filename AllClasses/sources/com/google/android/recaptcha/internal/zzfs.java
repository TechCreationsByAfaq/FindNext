package com.google.android.recaptcha.internal;

import B5.e;
import K2.h;
import L5.D;
import java.util.List;
import java.util.concurrent.TimeUnit;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
final class zzfs extends AbstractC1789i implements e {
    Object zza;
    Object zzb;
    int zzc;
    final /* synthetic */ zzgd zzd;
    final /* synthetic */ zzft zze;
    final /* synthetic */ String zzf;

    public zzfs(zzgd r12, zzft r22, String r32, InterfaceC1690d r42) {
        this.zzd = r12;
        this.zze = r22;
        this.zzf = r32;
        super(2, r42);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r42, InterfaceC1690d r52) {
        return new zzfs(this.zzd, this.zze, this.zzf, r52);
    }

    @Override // B5.e
    public final /* bridge */ /* synthetic */ Object invoke(Object r12, Object r22) {
        return ((zzfs) create((D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r7) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.zzc;
        if (r12 == 0) goto L11;
        if (r12 == 1) goto L6;
        h.R(r7);
    L21:
        return C1514n.f14137a;
    L6:
        zzjh r13 = (zzjh) this.zzb;
        zzub r22 = (zzub) this.zza;
        h.R(r7);     // Catch: Exception -> L9
    L15:
        r13.zzf();     // Catch: Exception -> L9
        new Long(r13.zza(TimeUnit.MICROSECONDS));     // Catch: Exception -> L9
        r22.zzf();     // Catch: Exception -> L9
        goto L21
    L11:
        h.R(r7);
        zzgd r72 = this.zzd;
        r72.zza = new zzbn();
        String r73 = this.zzf;     // Catch: Exception -> L9
        zzub r74 = zzub.zzi(zzkh.zzh().zzj(r73));     // Catch: Exception -> L9
        r74.zzf();     // Catch: Exception -> L9
        zztz r14 = zzft.zzb(this.zze).zza(r74);     // Catch: Exception -> L9
        zzjh r32 = zzjh.zzb();     // Catch: Exception -> L9
        zzft r42 = this.zze;     // Catch: Exception -> L9
        List r15 = r14.zzi();     // Catch: Exception -> L9
        zzgd r52 = this.zzd;     // Catch: Exception -> L9
        this.zza = r74;     // Catch: Exception -> L9
        this.zzb = r32;     // Catch: Exception -> L9
        this.zzc = 1;     // Catch: Exception -> L9
        if (zzft.zzc(r42, r15, r52, this) == r02) goto L19;
        r22 = r74;
        r13 = r32;
    L19:
        return r02;
    L9:
        e = move-exception;
        zzft r16 = this.zze;
        zzgd r23 = this.zzd;
        this.zza = null;
        this.zzb = null;
        this.zzc = 2;
        if (zzft.zzd(r16, e, r23, this) != r02) goto L21;
        goto L19
    }
}
