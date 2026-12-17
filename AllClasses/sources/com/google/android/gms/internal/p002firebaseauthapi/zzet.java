package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzev;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;

/* loaded from: classes.dex */
public final class zzet extends zzcw {
    private final zzev zza;
    private final zzaaj zzb;
    private final Integer zzc;

    private zzet(zzev r12, zzaaj r22, Integer r32) {
        this.zza = r12;
        this.zzb = r22;
        this.zzc = r32;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzcw, com.google.android.gms.internal.p002firebaseauthapi.zzbi
    public final /* synthetic */ zzcb zza() {
        return (zzev) zzc();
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

    public static zzet zza(zzev r22, Integer r32) {
        if (r22.zzb() != zzev.zza.zza) goto L9;
        if (r32 == null) goto L7;
        zzaaj r02 = zzaaj.zza(ByteBuffer.allocate(5).put((byte) 1).putInt(r32.intValue()).array());
    L13:
        return new zzet(r22, r02, r32);
    L7:
        throw new GeneralSecurityException("For given Variant TINK the value of idRequirement must be non-null");
    L9:
        if (r22.zzb() != zzev.zza.zzb) goto L17;
        if (r32 != null) goto L15;
        r02 = zzaaj.zza(new byte[0]);
        goto L13
    L15:
        throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
    L17:
        throw new GeneralSecurityException("Unknown Variant: ".concat(String.valueOf(r22.zzb())));
    }
}
