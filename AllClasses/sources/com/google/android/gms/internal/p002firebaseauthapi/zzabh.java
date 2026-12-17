package com.google.android.gms.internal.p002firebaseauthapi;

import K2.h;
import com.google.android.gms.common.api.Status;
import java.util.Objects;

/* loaded from: classes.dex */
final class zzabh implements zzafv<zzahv> {
    private final /* synthetic */ String zza;
    private final /* synthetic */ String zzb;
    private final /* synthetic */ String zzc;
    private final /* synthetic */ String zzd;
    private final /* synthetic */ zzael zze;
    private final /* synthetic */ zzaar zzf;

    public zzabh(zzaar r12, String r22, String r32, String r42, String r52, zzael r6) {
        this.zza = r22;
        this.zzb = r32;
        this.zzc = r42;
        this.zzd = r52;
        this.zze = r6;
        Objects.requireNonNull(r12);
        this.zzf = r12;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafs
    public final void zza(String r22) {
        Status r23 = h.V(r22);
        this.zze.zza(r23);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafv
    public final /* synthetic */ void zza(zzahv r9) {
        zzaim r7 = new zzaim(this.zza, this.zzb, null, this.zzc, this.zzd, r9.zzc());
        zzaar.zza(this.zzf, this.zze, r7, this);
    }
}
