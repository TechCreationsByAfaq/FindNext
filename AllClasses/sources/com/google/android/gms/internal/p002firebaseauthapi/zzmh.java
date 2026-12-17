package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzkg;

/* loaded from: classes.dex */
public final class zzmh {
    public static zzly zza(zzkg.zzb r12) {
        if (r12 != zzkg.zzb.zza) goto L7;
        return new zzll(16);
    L7:
        if (r12 != zzkg.zzb.zzb) goto L11;
        return new zzll(32);
    L11:
        if (r12 != zzkg.zzb.zzc) goto L15;
        return new zzlk();
    L15:
        throw new IllegalArgumentException("Unrecognized HPKE AEAD identifier");
    }

    public static zzmc zza(zzkg.zzc r12) {
        if (r12 != zzkg.zzc.zza) goto L7;
        return new zzlz("HmacSha256");
    L7:
        if (r12 != zzkg.zzc.zzb) goto L11;
        return new zzlz("HmacSha384");
    L11:
        if (r12 != zzkg.zzc.zzc) goto L15;
        return new zzlz("HmacSha512");
    L15:
        throw new IllegalArgumentException("Unrecognized HPKE KDF identifier");
    }

    public static zzmf zza(zzkg.zzf r22) {
        if (r22 != zzkg.zzf.zzd) goto L7;
        return new zzmu(new zzlz("HmacSha256"));
    L7:
        if (r22 != zzkg.zzf.zza) goto L11;
        return zzmr.zza(zzzi.zza);
    L11:
        if (r22 != zzkg.zzf.zzb) goto L15;
        return zzmr.zza(zzzi.zzb);
    L15:
        if (r22 != zzkg.zzf.zzc) goto L19;
        return zzmr.zza(zzzi.zzc);
    L19:
        throw new IllegalArgumentException("Unrecognized HPKE KEM identifier");
    }
}
