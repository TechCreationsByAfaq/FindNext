package com.google.android.gms.internal.p002firebaseauthapi;

import K2.h;
import com.google.android.gms.common.api.Status;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
final class zzabp implements zzafv<zzahl> {
    private final /* synthetic */ zzafv zza;
    private final /* synthetic */ zzahv zzb;
    private final /* synthetic */ String zzc;
    private final /* synthetic */ zzael zzd;
    private final /* synthetic */ zzabq zze;

    public zzabp(zzabq r12, zzafv r22, zzahv r32, String r42, zzael r52) {
        this.zza = r22;
        this.zzb = r32;
        this.zzc = r42;
        this.zzd = r52;
        Objects.requireNonNull(r12);
        this.zze = r12;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafs
    public final void zza(String r22) {
        Status r23 = h.V(r22);
        this.zzd.zza(r23);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafv
    public final /* synthetic */ void zza(zzahl r7) {
        List<zzahk> r72 = r7.zza();
        if (r72 != null) goto L5;
    L9:
        this.zza.zza("No users.");
        return;
    L5:
        if (r72.isEmpty() == true) goto L9;
        zzahk r32 = r72.get(0);
        zzail r42 = new zzail();
        r42.zzd(this.zzb.zzc()).zza(this.zzc);
        zzaar.zza(this.zze.zza, this.zzd, this.zzb, r32, r42, this.zza);
    }
}
