package com.google.android.gms.internal.p002firebaseauthapi;

import K2.h;
import com.google.android.gms.common.api.Status;
import java.util.Objects;

/* loaded from: classes.dex */
final class zzabs implements zzafv<zzahv> {
    final /* synthetic */ zzaar zza;
    private final /* synthetic */ String zzb;
    private final /* synthetic */ String zzc;
    private final /* synthetic */ zzael zzd;

    public zzabs(zzaar r12, String r22, String r32, zzael r42) {
        this.zzb = r22;
        this.zzc = r32;
        this.zzd = r42;
        Objects.requireNonNull(r12);
        this.zza = r12;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafs
    public final void zza(String r22) {
        Status r23 = h.V(r22);
        this.zzd.zza(r23);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafv
    public final /* synthetic */ void zza(zzahv r42) {
        zzaji r02 = new zzaji(r42.zzc(), this.zzb, this.zzc);
        zzaar.zza(this.zza).zza(r02, new zzabr(this, this.zzd));
    }
}
