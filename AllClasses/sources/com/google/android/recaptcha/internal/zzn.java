package com.google.android.recaptcha.internal;

import android.os.Build;
import o5.C1514n;
import p5.AbstractC1544j;
import p5.AbstractC1546l;
import s5.InterfaceC1690d;

/* loaded from: classes.dex */
public final class zzn implements zzy {
    private final zzek zza;

    public zzn(zzek r12) {
        this.zza = r12;
    }

    private static final zzth zzg(String r12) {
        zztg r02 = zzth.zzf();
        r02.zzw(r12);
        return (zzth) r02.zzi();
    }

    @Override // com.google.android.recaptcha.internal.zzy
    public final int zza() {
        return 11;
    }

    @Override // com.google.android.recaptcha.internal.zzy
    public final zzek zzb() {
        return this.zza;
    }

    @Override // com.google.android.recaptcha.internal.zzy
    public final Object zzc(String r19, InterfaceC1690d r20) {
        zzen r02 = zzz.zzb(this, r19);
        zztf r12 = zzti.zzf();
        zzth r22 = zzg(Build.MANUFACTURER);
        zzth r32 = zzg(Build.MODEL);
        zzth r42 = zzg(Build.DEVICE);
        zzth r52 = zzg(Build.HARDWARE);
        zzth r6 = zzg(Build.FINGERPRINT);
        zzth r7 = zzg(Build.PRODUCT);
        zzth r8 = zzg(Build.BOARD);
        zzth r9 = zzg(Build.BRAND);
        zzth r10 = zzg(AbstractC1544j.h0(56, Build.SUPPORTED_ABIS));
        long r11 = Build.TIME;
        zztg r13 = zzth.zzf();
        r13.zzv(r11);
        r12.zze(AbstractC1546l.e0(new zzth[]{r22, r32, r42, r52, r6, r7, r8, r9, r10, (zzth) r13.zzi(), zzg(Build.ID), zzg(Build.BOOTLOADER), zzg(Build.DISPLAY), zzg(Build.TYPE), zzg(Build.TAGS)}));
        r02.zza();
        return zzz.zza(this, (zzti) r12.zzi());
    }

    @Override // com.google.android.recaptcha.internal.zzy
    public final Object zzd(zzse r12, InterfaceC1690d r22) {
        zzz.zzc(this).zza();
        return C1514n.f14137a;
    }

    @Override // com.google.android.recaptcha.internal.zzy
    public final void zze(zzsr r12) {
    }

    @Override // com.google.android.recaptcha.internal.zzy
    public final boolean zzf() {
        return true;
    }
}
