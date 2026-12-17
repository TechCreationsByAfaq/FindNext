package com.google.android.gms.internal.p002firebaseauthapi;

import K2.h;
import com.google.android.gms.common.api.Status;
import java.util.Objects;

/* loaded from: classes.dex */
final class zzacm implements zzafv<zzahv> {
    private final /* synthetic */ String zza;
    private final /* synthetic */ zzael zzb;
    private final /* synthetic */ zzaar zzc;

    public zzacm(zzaar r12, String r22, zzael r32) {
        this.zza = r22;
        this.zzb = r32;
        Objects.requireNonNull(r12);
        this.zzc = r12;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafs
    public final void zza(String r22) {
        Status r23 = h.V(r22);
        this.zzb.zza(r23);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafv
    public final /* synthetic */ void zza(zzahv r42) {
        zzahv r43 = r42;
        String r02 = r43.zzc();
        zzail r12 = new zzail();
        r12.zzd(r02).zzf(this.zza);
        zzaar.zza(this.zzc, this.zzb, r43, r12, this);
    }
}
