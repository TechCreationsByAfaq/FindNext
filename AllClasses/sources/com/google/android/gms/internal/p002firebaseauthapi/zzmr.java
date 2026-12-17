package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.security.interfaces.ECPrivateKey;

/* loaded from: classes.dex */
final class zzmr implements zzmf {
    private final zzzi zza;
    private final zzlz zzb;

    private zzmr(zzlz r12, zzzi r22) {
        this.zzb = r12;
        this.zza = r22;
    }

    public static zzmr zza(zzzi r22) {
        int r02 = zzmq.zza[r22.ordinal()];
        if (r02 == 1) goto L15;
        if (r02 == 2) goto L13;
        if (r02 != 3) goto L11;
        return new zzmr(new zzlz("HmacSha512"), zzzi.zzc);
    L11:
        throw new GeneralSecurityException("invalid curve type: ".concat(String.valueOf(r22)));
    L13:
        return new zzmr(new zzlz("HmacSha384"), zzzi.zzb);
    L15:
        return new zzmr(new zzlz("HmacSha256"), zzzi.zza);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzmf
    public final byte[] zza(byte[] r11, zzme r12) {
        ECPrivateKey r02 = zzzf.zza(this.zza, r12.zza().zzb());
        zzzi r13 = this.zza;
        byte[] r42 = zzzf.zza(r02, zzzf.zza(zzzf.zza(r13), zzzh.zza, r11));
        byte[] r6 = zzyz.zza(new byte[][]{r11, r12.zzb().zzb()});
        byte[] r8 = zzmk.zza(zza());
        zzlz r22 = this.zzb;
        return r22.zza(null, r42, "eae_prk", r6, "shared_secret", r8, r22.zza());
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzmf
    public final byte[] zza() {
        int r02 = zzmq.zza[this.zza.ordinal()];
        if (r02 == 1) goto L15;
        if (r02 == 2) goto L13;
        if (r02 != 3) goto L11;
        return zzmk.zze;
    L11:
        throw new GeneralSecurityException("Could not determine HPKE KEM ID");
    L13:
        return zzmk.zzd;
    L15:
        return zzmk.zzc;
    }
}
