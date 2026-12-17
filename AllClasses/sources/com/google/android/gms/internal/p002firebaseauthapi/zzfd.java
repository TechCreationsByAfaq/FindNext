package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzfc;
import java.security.GeneralSecurityException;

/* loaded from: classes.dex */
public final class zzfd extends zzcw {
    private final zzfc zza;
    private final zzaaj zzb;
    private final Integer zzc;

    private zzfd(zzfc r12, zzaaj r22, Integer r32) {
        this.zza = r12;
        this.zzb = r22;
        this.zzc = r32;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzcw, com.google.android.gms.internal.p002firebaseauthapi.zzbi
    public final /* synthetic */ zzcb zza() {
        return (zzfc) zzc();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbi
    public final Integer zzb() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzcw
    public final /* synthetic */ zzcy zzc() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzcw
    public final zzaaj zzd() {
        return this.zzb;
    }

    public static zzfd zza(zzfc r22, Integer r32) {
        if (r22.zzc() != zzfc.zzc.zzb) goto L9;
        if (r32 != null) goto L7;
        zzaaj r02 = zzpe.zza;
    L13:
        return new zzfd(r22, r02, r32);
    L7:
        throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
    L9:
        if (r22.zzc() != zzfc.zzc.zza) goto L17;
        if (r32 == null) goto L15;
        r02 = zzpe.zzb(r32.intValue());
        goto L13
    L15:
        throw new GeneralSecurityException("For given Variant TINK the value of idRequirement must be non-null");
    L17:
        throw new GeneralSecurityException("Unknown Variant: ".concat(String.valueOf(r22.zzc())));
    }
}
