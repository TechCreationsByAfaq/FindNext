package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;

/* loaded from: classes.dex */
public final class zzbj {
    private final zzcb zza;

    private zzbj(zzcb r12) {
        this.zza = r12;
    }

    public static zzbj zza(zzcb r12) {
        return new zzbj(r12);
    }

    private final zzxb zzb() {
        zzcb r02 = this.zza;     // Catch: GeneralSecurityException -> L6
        if ((r02 instanceof zzoi) == false) goto L9;
        return ((zzoi) r02).zzb().zza();
    L9:
        return ((zzqe) zzoz.zza().zza(this.zza, zzqe.class)).zza();
    L6:
        e = move-exception;
        throw new zzql("Parsing parameters failed in getProto(). You probably want to call some Tink register function for ".concat(String.valueOf(this.zza)), e);
    }

    public final zzcb zza() {
        zzcb r02 = this.zza;
        if (r02 == null) goto L6;
        return r02;
    L6:
        return zzcj.zza(zzb().zzk());
    }
}
