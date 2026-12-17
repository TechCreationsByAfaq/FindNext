package com.google.android.recaptcha.internal;

import B5.e;
import K2.h;
import L5.D;
import android.os.Build;
import com.google.android.gms.common.d;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
final class zzdh extends AbstractC1789i implements e {
    int zza;
    final /* synthetic */ zzdt zzb;

    public zzdh(zzdt r12, InterfaceC1690d r22) {
        this.zzb = r12;
        super(2, r22);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r22, InterfaceC1690d r32) {
        return new zzdh(this.zzb, r32);
    }

    @Override // B5.e
    public final /* bridge */ /* synthetic */ Object invoke(Object r12, Object r22) {
        return ((zzdh) create((D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r8) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.zza;
        h.R(r8);
        if (r12 != 0) goto L8;
        int r82 = new zzbs(d.getInstance()).zza(zzdt.zza(this.zzb));
        zzdt r13 = this.zzb;
        String r22 = zzdt.zzp(r13);
        String r14 = zzdt.zza(r13).getPackageName();
        String r32 = zzdt.zze(this.zzb).zzd();
        zzbf r42 = zzdt.zzc(this.zzb);
        int r52 = Build.VERSION.SDK_INT;
        String r43 = r42.zza();
        zztn r6 = zzto.zzf();
        r6.zzt(r22);
        r6.zzq(r14);
        r6.zzu(r82);
        r6.zzr("18.6.1");
        r6.zzs(r32);
        r6.zzf(String.valueOf(r52));
        r6.zze(r43);
        zzto r83 = (zzto) r6.zzi();
        zzdt r15 = this.zzb;
        zzff r23 = zzdt.zzg(r15);
        String r16 = zzdt.zzd(r15).zzb();
        this.zza = 1;
        r8 = r23.zzc(r16, r83, this);
        if (r8 != r02) goto L8;
        return r02;
    L8:
        return r8;
    }
}
