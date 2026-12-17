package com.google.android.gms.internal.p002firebaseauthapi;

import K2.h;
import com.google.android.gms.common.api.Status;
import java.util.Objects;

/* loaded from: classes.dex */
final class zzacc implements zzafv<zzahv> {
    private final /* synthetic */ zzael zza;
    private final /* synthetic */ zzaar zzb;

    public zzacc(zzaar r12, zzael r22) {
        this.zza = r22;
        Objects.requireNonNull(r12);
        this.zzb = r12;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafs
    public final void zza(String r22) {
        Status r23 = h.V(r22);
        this.zza.zza(r23);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafv
    public final /* synthetic */ void zza(zzahv r52) {
        zzahv r53 = r52;
        zzahi r12 = new zzahi(r53.zzc());
        zzaar.zza(this.zzb).zza(r12, new zzacb(this, this, this.zza, r53));
    }
}
