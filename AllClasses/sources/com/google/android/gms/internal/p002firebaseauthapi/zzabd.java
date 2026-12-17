package com.google.android.gms.internal.p002firebaseauthapi;

import K2.h;
import com.google.android.gms.common.api.Status;
import java.util.Objects;

/* loaded from: classes.dex */
final class zzabd implements zzafv<zzajf> {
    private final /* synthetic */ zzael zza;
    private final /* synthetic */ zzaar zzb;

    public zzabd(zzaar r12, zzael r22) {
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
    public final /* synthetic */ void zza(zzajf r9) {
        zzajf r92 = r9;
        zzahv r12 = new zzahv(r92.zzc(), r92.zzb(), Long.valueOf(r92.zza()), "Bearer");
        zzaar.zza(this.zzb, r12, null, null, Boolean.valueOf(r92.zzd()), null, this.zza, this);
    }
}
