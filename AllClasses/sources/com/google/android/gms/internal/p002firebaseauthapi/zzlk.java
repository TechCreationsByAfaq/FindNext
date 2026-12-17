package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.InvalidAlgorithmParameterException;
import java.util.Arrays;

/* loaded from: classes.dex */
final class zzlk implements zzly {
    public zzlk() {
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzly
    public final int zza() {
        return 32;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzly
    public final int zzb() {
        return 12;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzly
    public final byte[] zzc() {
        return zzmk.zzk;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzly
    public final byte[] zza(byte[] r32, byte[] r42, byte[] r52, int r6, byte[] r7) {
        if (r32.length != 32) goto L11;
        if (zzhv.zza() == true) goto L7;
        byte[] r53 = Arrays.copyOfRange(r52, r6, r52.length);
        return new zzht(r32).zza(r42, r53, r7);
    L7:
        return zzhv.zza(r32).zza(r42, r52, r6, r7);
    L11:
        throw new InvalidAlgorithmParameterException("Unexpected key length: 32");
    }
}
