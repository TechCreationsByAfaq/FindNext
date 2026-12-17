package com.google.android.recaptcha.internal;

import B5.e;
import K2.h;
import com.google.android.recaptcha.RecaptchaAction;
import o5.C1510j;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
final class zzcz extends AbstractC1789i implements e {
    int zza;
    final /* synthetic */ zzdc zzb;
    final /* synthetic */ long zzc;
    final /* synthetic */ RecaptchaAction zzd;
    final /* synthetic */ String zze;

    public zzcz(zzdc r12, long r22, RecaptchaAction r42, String r52, InterfaceC1690d r6) {
        this.zzb = r12;
        this.zzc = r22;
        this.zzd = r42;
        this.zze = r52;
        super(2, r6);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r8, InterfaceC1690d r9) {
        return new zzcz(this.zzb, this.zzc, this.zzd, this.zze, r9);
    }

    @Override // B5.e
    public final /* bridge */ /* synthetic */ Object invoke(Object r12, Object r22) {
        return ((zzcz) create((zzek) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r8) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.zza;
        h.R(r8);
        if (r12 != 0) goto L9;
        zzdc.zze(this.zzb, this.zzc, this.zzd);
        zzdc r82 = this.zzb;
        String r22 = this.zze;
        RecaptchaAction r32 = this.zzd;
        long r42 = this.zzc;
        zzcn r13 = zzdc.zza(r82);
        this.zza = 1;
        r8 = r13.zza(r22, r32, r42, this);
        if (r8 != r02) goto L9;
        return r02;
    L9:
        return new C1510j((String) r8);
    }
}
