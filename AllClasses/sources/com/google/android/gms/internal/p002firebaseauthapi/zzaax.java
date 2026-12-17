package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
final class zzaax implements zzafv<zzahl> {
    private final /* synthetic */ zzafs zza;
    private final /* synthetic */ zzael zzb;
    private final /* synthetic */ zzahv zzc;
    private final /* synthetic */ zzail zzd;
    private final /* synthetic */ zzaar zze;

    public zzaax(zzaar r12, zzafs r22, zzael r32, zzahv r42, zzail r52) {
        this.zza = r22;
        this.zzb = r32;
        this.zzc = r42;
        this.zzd = r52;
        Objects.requireNonNull(r12);
        this.zze = r12;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafs
    public final void zza(String r22) {
        this.zza.zza(r22);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafv
    public final /* synthetic */ void zza(zzahl r8) {
        List<zzahk> r82 = r8.zza();
        if (r82 != null) goto L5;
    L9:
        this.zza.zza("No users");
        return;
    L5:
        if (r82.isEmpty() == true) goto L9;
        zzaar.zza(this.zze, this.zzb, this.zzc, r82.get(0), this.zzd, this.zza);
    }
}
