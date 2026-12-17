package com.google.android.gms.internal.p002firebaseauthapi;

import K2.h;
import com.google.android.gms.common.api.Status;
import i3.C1203d;
import java.util.Objects;

/* loaded from: classes.dex */
final class zzaav implements zzafv<zzahv> {
    private final /* synthetic */ C1203d zza;
    private final /* synthetic */ String zzb;
    private final /* synthetic */ zzael zzc;
    private final /* synthetic */ zzaar zzd;

    public zzaav(zzaar r12, C1203d r22, String r32, zzael r42) {
        this.zza = r22;
        this.zzb = r32;
        this.zzc = r42;
        Objects.requireNonNull(r12);
        this.zzd = r12;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafs
    public final void zza(String r22) {
        Status r23 = h.V(r22);
        this.zzc.zza(r23);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafv
    public final /* synthetic */ void zza(zzahv r42) {
        zzagx r02 = new zzagx(this.zza, r42.zzc(), this.zzb);
        zzaar.zza(this.zzd, r02, this.zzc);
    }
}
