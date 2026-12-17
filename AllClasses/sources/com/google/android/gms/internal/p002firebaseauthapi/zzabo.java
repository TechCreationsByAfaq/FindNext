package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Objects;

/* loaded from: classes.dex */
final class zzabo implements zzafv<zzajd> {
    private final /* synthetic */ zzael zza;
    private final /* synthetic */ zzafv zzb;
    private final /* synthetic */ zzabl zzc;

    public zzabo(zzabl r12, zzael r22, zzafv r32) {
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
    public final /* synthetic */ void zza(zzajd r32) {
        zzaar r02 = this.zzc.zza;
        zzaar.zza(r02, r32, this.zza, this);
    }
}
