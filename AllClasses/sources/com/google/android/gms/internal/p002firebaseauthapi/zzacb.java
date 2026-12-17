package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
final class zzacb implements zzafv<zzahl> {
    private final /* synthetic */ zzafv zza;
    private final /* synthetic */ zzael zzb;
    private final /* synthetic */ zzahv zzc;

    public zzacb(zzacc r12, zzafv r22, zzael r32, zzahv r42) {
        this.zza = r22;
        this.zzb = r32;
        this.zzc = r42;
        Objects.requireNonNull(r12);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafs
    public final void zza(String r22) {
        this.zza.zza(r22);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafv
    public final /* synthetic */ void zza(zzahl r42) {
        List<zzahk> r43 = r42.zza();
        if (r43 != null) goto L5;
    L9:
        this.zza.zza("No users");
        return;
    L5:
        if (r43.isEmpty() == true) goto L9;
        this.zzb.zza(this.zzc, r43.get(0));
    }
}
