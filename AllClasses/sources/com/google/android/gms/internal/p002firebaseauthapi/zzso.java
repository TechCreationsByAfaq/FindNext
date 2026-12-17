package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;

/* loaded from: classes.dex */
public final class zzso extends zzst {
    private final zzsr zza;
    private final zzaal zzb;

    private zzso(zzsr r12, zzaal r22) {
        this.zza = r12;
        this.zzb = r22;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzst, com.google.android.gms.internal.p002firebaseauthapi.zzbi
    public final /* synthetic */ zzcb zza() {
        return (zzsr) zzc();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbi
    public final Integer zzb() {
        return null;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzst
    public final /* synthetic */ zzss zzc() {
        return this.zza;
    }

    public final zzaal zzd() {
        return this.zzb;
    }

    public static zzso zza(zzsr r22, zzaal r32) {
        if (r22.zzb() != r32.zza()) goto L7;
        return new zzso(r22, r32);
    L7:
        throw new GeneralSecurityException("Key size mismatch");
    }
}
