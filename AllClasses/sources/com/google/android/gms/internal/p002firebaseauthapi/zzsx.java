package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zziv;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.Key;
import java.security.Provider;
import java.util.Arrays;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes.dex */
public final class zzsx implements zzsq {
    private static final zziv.zza zza = null;
    private final Key zzb;
    private final Provider zzc;

    static {
        zza = zziv.zza.zza;
    }

    private zzsx(byte[] r32, Provider r42) {
        if (zza.zza() == false) goto L7;
        this.zzb = new SecretKeySpec(r32, "AES");
        this.zzc = r42;
        return;
    L7:
        throw new GeneralSecurityException("Cannot use AES-CMAC in FIPS-mode, as BoringCrypto module is not available");
    }

    public static zzsq zza(zzso r32) {
        Provider r02 = zznh.zza();
        if (r02 == null) goto L7;
        Mac.getInstance("AESCMAC", r02);
        return new zzsx(r32.zzd().zza(zzbf.zza()), r02);
    L7:
        throw new GeneralSecurityException("Conscrypt not available");
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzsq
    public final byte[] zza(byte[] r32, int r42) {
        if (r42 > 16) goto L10;
        Mac r02 = Mac.getInstance("AESCMAC", this.zzc);
        r02.init(this.zzb);
        byte[] r33 = r02.doFinal(r32);
        if (r42 != r33.length) goto L8;
        return r33;
    L8:
        return Arrays.copyOf(r33, r42);
    L10:
        throw new InvalidAlgorithmParameterException("outputLength must not be larger than 16");
    }
}
