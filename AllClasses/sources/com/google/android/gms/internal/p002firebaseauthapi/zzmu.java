package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Arrays;

/* loaded from: classes.dex */
final class zzmu implements zzmf {
    private final zzlz zza;
    private final zzmt zzb;

    public zzmu(zzlz r22) {
        this.zza = r22;
        zzmt r23 = zzmv.zzb();     // Catch: GeneralSecurityException -> L5
    L6:
        this.zzb = r23;
        return;
    L5:
        r23 = new zzmx(null);
        goto L6
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzmf
    public final byte[] zza(byte[] r11, zzme r12) {
        byte[] r42 = this.zzb.zza(r12.zza().zzb(), r11);
        byte[] r6 = zzyz.zza(new byte[][]{r11, r12.zzb().zzb()});
        byte[] r8 = zzmk.zza(zzmk.zzb);
        zzlz r22 = this.zza;
        return r22.zza(null, r42, "eae_prk", r6, "shared_secret", r8, r22.zza());
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzmf
    public final byte[] zza() {
        if (Arrays.equals(this.zza.zzb(), zzmk.zzf) == false) goto L7;
        return zzmk.zzb;
    L7:
        throw new GeneralSecurityException("Could not determine HPKE KEM ID");
    }
}
