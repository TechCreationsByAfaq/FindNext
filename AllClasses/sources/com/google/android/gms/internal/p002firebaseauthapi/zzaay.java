package com.google.android.gms.internal.p002firebaseauthapi;

import K2.h;
import com.google.android.gms.common.api.Status;
import java.util.Objects;

/* loaded from: classes.dex */
final class zzaay implements zzafv<zzagw> {
    private final /* synthetic */ zzael zza;
    private final /* synthetic */ zzaar zzb;

    public zzaay(zzaar r12, zzael r22) {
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
    public final /* synthetic */ void zza(zzagw r13) {
        zzagw r132 = r13;
        if (r132.zzf() == false) goto L6;
        this.zza.zza(new zzaas(r132.zzc(), r132.zze(), null));
        return;
    L6:
        zzahv r52 = new zzahv(r132.zzd(), r132.zzb(), Long.valueOf(r132.zza()), "Bearer");
        zzaar.zza(this.zzb, r52, null, null, Boolean.valueOf(r132.zzg()), null, this.zza, this);
    }
}
