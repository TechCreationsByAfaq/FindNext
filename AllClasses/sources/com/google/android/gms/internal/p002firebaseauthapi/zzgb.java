package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzge;
import f5.f;
import java.security.GeneralSecurityException;

/* loaded from: classes.dex */
public final class zzgb extends zzcw {
    private final zzge zza;
    private final zzaal zzb;
    private final zzaaj zzc;
    private final Integer zzd;

    private zzgb(zzge r12, zzaal r22, zzaaj r32, Integer r42) {
        this.zza = r12;
        this.zzb = r22;
        this.zzc = r32;
        this.zzd = r42;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzcw, com.google.android.gms.internal.p002firebaseauthapi.zzbi
    public final /* synthetic */ zzcb zza() {
        return (zzge) zzc();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbi
    public final Integer zzb() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzcw
    public final /* synthetic */ zzcy zzc() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzcw
    public final zzaaj zzd() {
        return this.zzc;
    }

    public final zzaal zze() {
        return this.zzb;
    }

    public static zzgb zza(zzge.zza r32, zzaal r42, Integer r52) {
        zzge.zza r02 = zzge.zza.zzc;
        if (r32 == r02) goto L8;
        if (r52 != null) goto L8;
        throw new GeneralSecurityException(f.s("For given Variant ", String.valueOf(r32), " the value of idRequirement must be non-null"));
    L8:
        if (r32 != r02) goto L14;
        if (r52 == null) goto L14;
        throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
    L14:
        if (r42.zza() != 32) goto L29;
        zzge r33 = zzge.zza(r32);
        if (r33.zzb() != r02) goto L19;
        zzaaj r03 = zzpe.zza;
    L25:
        return new zzgb(r33, r42, r03, r52);
    L19:
        if (r33.zzb() != zzge.zza.zzb) goto L22;
        r03 = zzpe.zza(r52.intValue());
        goto L25
    L22:
        if (r33.zzb() != zzge.zza.zza) goto L27;
        r03 = zzpe.zzb(r52.intValue());
        goto L25
    L27:
        throw new IllegalStateException("Unknown Variant: ".concat(String.valueOf(r33.zzb())));
    L29:
        throw new GeneralSecurityException(f.q(r42.zza(), "XChaCha20Poly1305 key must be constructed with key of length 32 bytes, not "));
    }
}
