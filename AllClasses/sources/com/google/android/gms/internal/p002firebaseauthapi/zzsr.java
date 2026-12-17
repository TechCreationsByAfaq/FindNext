package com.google.android.gms.internal.p002firebaseauthapi;

import A.AbstractC0028w;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* loaded from: classes.dex */
public final class zzsr extends zzss {
    private final int zza;

    private zzsr(int r12) {
        this.zza = r12;
    }

    public final boolean equals(Object r32) {
        if ((r32 instanceof zzsr) == true) goto L6;
        return false;
    L6:
        if (((zzsr) r32).zza != this.zza) goto L9;
        return true;
    L9:
        return false;
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{zzsr.class, Integer.valueOf(this.zza)});
    }

    public final String toString() {
        return AbstractC0028w.o("AesCmac PRF Parameters (", this.zza, "-byte key)");
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzcb
    public final boolean zza() {
        return false;
    }

    public final int zzb() {
        return this.zza;
    }

    public static zzsr zza(int r32) {
        if (r32 == 16) goto L10;
        if (r32 == 32) goto L10;
        throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 128-bit and 256-bit are supported", new Object[]{Integer.valueOf(r32 << 3)}));
    L10:
        return new zzsr(r32);
    }
}
