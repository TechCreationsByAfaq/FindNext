package com.google.android.gms.internal.p002firebaseauthapi;

import f5.f;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;

/* loaded from: classes.dex */
final class zzll implements zzly {
    private final int zza;

    public zzll(int r32) {
        if (r32 != 16) goto L5;
    L9:
        this.zza = r32;
        return;
    L5:
        if (r32 == 32) goto L9;
        throw new InvalidAlgorithmParameterException(f.q(r32, "Unsupported key length: "));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzly
    public final int zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzly
    public final int zzb() {
        return 12;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzly
    public final byte[] zzc() {
        int r02 = this.zza;
        if (r02 == 16) goto L11;
        if (r02 != 32) goto L9;
        return zzmk.zzj;
    L9:
        throw new GeneralSecurityException("Could not determine HPKE AEAD ID");
    L11:
        return zzmk.zzi;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzly
    public final byte[] zza(byte[] r32, byte[] r42, byte[] r52, int r6, byte[] r7) {
        if (r32.length != this.zza) goto L7;
        return new zzhs(r32).zza(r42, r52, r6, r7);
    L7:
        throw new InvalidAlgorithmParameterException(f.q(r32.length, "Unexpected key length: "));
    }
}
