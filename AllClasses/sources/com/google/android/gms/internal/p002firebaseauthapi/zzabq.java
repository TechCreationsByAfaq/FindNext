package com.google.android.gms.internal.p002firebaseauthapi;

import K2.h;
import com.google.android.gms.common.api.Status;
import java.util.Objects;

/* loaded from: classes.dex */
final class zzabq implements zzafv<zzahv> {
    final /* synthetic */ zzaar zza;
    private final /* synthetic */ String zzb;
    private final /* synthetic */ zzael zzc;

    public zzabq(zzaar r12, String r22, zzael r32) {
        this.zzb = r22;
        this.zzc = r32;
        Objects.requireNonNull(r12);
        this.zza = r12;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafs
    public final void zza(String r22) {
        Status r23 = h.V(r22);
        this.zzc.zza(r23);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafv
    public final /* synthetic */ void zza(zzahv r9) {
        zzahv r32 = r9;
        zzahi r92 = new zzahi(r32.zzc());
        zzaar.zza(this.zza).zza(r92, new zzabp(this, this, r32, this.zzb, this.zzc));
    }
}
