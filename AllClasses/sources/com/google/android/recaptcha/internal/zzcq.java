package com.google.android.recaptcha.internal;

import L5.F;
import android.app.Application;
import com.google.android.gms.tasks.Task;
import s5.InterfaceC1690d;

/* loaded from: classes.dex */
public final class zzcq {
    private static zzcv zza;

    public static final zzcv zza(Application r12) {
        zzcv r02 = zza;
        if (r02 != null) goto L6;
        r02 = new zzcv(r12);
    L6:
        if (zza != null) goto L8;
        zza = r02;
    L8:
        return r02;
    }

    public static final Object zzb(Application r10, String r11, long r12, InterfaceC1690d r14) {
        return zzcv.zzh(zza(r10), r11, r12, null, null, null, r14, 28, null);
    }

    public static final Task zzc(Application r8, String r9, long r10) {
        return zzas.zza(F.d(zza(r8).zzd().zza(), new zzco(r8, r9, r10, null)));
    }

    public static final Object zzd(Application r7, String r8, InterfaceC1690d r9) {
        return zzcv.zzf(zza(r7), r8, null, null, r9, 6, null);
    }

    public static final Task zze(Application r32, String r42) {
        return zzas.zza(F.d(zza(r32).zzd().zza(), new zzcp(r32, r42, null)));
    }
}
