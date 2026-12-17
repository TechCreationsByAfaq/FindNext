package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzfz;
import f5.f;
import java.security.GeneralSecurityException;

/* loaded from: classes.dex */
public final class zzfw extends zzcw {
    private final zzfz zza;
    private final zzaal zzb;
    private final zzaaj zzc;
    private final Integer zzd;

    private zzfw(zzfz r12, zzaal r22, zzaaj r32, Integer r42) {
        this.zza = r12;
        this.zzb = r22;
        this.zzc = r32;
        this.zzd = r42;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzcw, com.google.android.gms.internal.p002firebaseauthapi.zzbi
    public final /* synthetic */ zzcb zza() {
        return (zzfz) zzc();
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

    public static zzfw zza(zzfz r32, zzaal r42, Integer r52) {
        zzfz.zza r02 = r32.zzc();
        zzfz.zza r12 = zzfz.zza.zzb;
        if (r02 == r12) goto L9;
        if (r52 != null) goto L9;
        throw new GeneralSecurityException(f.s("For given Variant ", String.valueOf(r32.zzc()), " the value of idRequirement must be non-null"));
    L9:
        if (r32.zzc() != r12) goto L15;
        if (r52 == null) goto L15;
        throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
    L15:
        if (r42.zza() != 32) goto L27;
        if (r32.zzc() != r12) goto L20;
        zzaaj r13 = zzpe.zza;
    L23:
        return new zzfw(r32, r42, r13, r52);
    L20:
        if (r32.zzc() != zzfz.zza.zza) goto L25;
        r13 = zzpe.zzb(r52.intValue());
        goto L23
    L25:
        throw new IllegalStateException("Unknown Variant: ".concat(String.valueOf(r32.zzc())));
    L27:
        throw new GeneralSecurityException(f.q(r42.zza(), "XAesGcmKey key must be constructed with key of length 32 bytes, not "));
    }
}
