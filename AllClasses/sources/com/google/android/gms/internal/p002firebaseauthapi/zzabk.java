package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Objects;

/* loaded from: classes.dex */
final class zzabk implements zzafv<zzaip> {
    private final /* synthetic */ zzael zza;
    private final /* synthetic */ zzafs zzb;
    private final /* synthetic */ zzaar zzc;

    public zzabk(zzaar r12, zzael r22, zzafs r32) {
        this.zza = r22;
        this.zzb = r32;
        Objects.requireNonNull(r12);
        this.zzc = r12;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafs
    public final void zza(String r22) {
        this.zzb.zza(r22);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafv
    public final /* synthetic */ void zza(zzaip r9) {
        zzaip r92 = r9;
        zzahv r12 = new zzahv(r92.zzc(), r92.zzb(), Long.valueOf(r92.zza()), "Bearer");
        zzaar.zza(this.zzc, r12, null, "password", Boolean.FALSE, null, this.zza, this);
    }
}
