package com.google.android.gms.internal.p002firebaseauthapi;

import K2.h;
import com.google.android.gms.common.api.Status;
import java.util.Objects;

/* loaded from: classes.dex */
final class zzabe implements zzafv<zzaif> {
    private final /* synthetic */ zzael zza;

    public zzabe(zzaar r12, zzael r22) {
        this.zza = r22;
        Objects.requireNonNull(r12);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafs
    public final void zza(String r22) {
        Status r23 = h.V(r22);
        this.zza.zza(r23);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafv
    public final /* synthetic */ void zza(zzaif r22) {
        zzael r02 = this.zza;
        r02.zza(r22);
    }
}
