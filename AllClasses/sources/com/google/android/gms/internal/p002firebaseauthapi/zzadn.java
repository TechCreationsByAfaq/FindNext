package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
final class zzadn extends zzaff<Void, Void> {
    private final zzaie zzv;

    public zzadn(String r22, String r32, String r42, String r52) {
        super(15);
        this.zzv = zzaie.zzg().zzd(r22).zza(r32).zzc(r52).zzb(r42).zza(zzahg.zza).zza();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafq
    public final String zza() {
        return "revokeAccessToken";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaff
    public final void zzb() {
        zzb(null);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafq
    public final void zza(TaskCompletionSource<Void> r22, zzaeo r32) {
        this.zzg = new zzafp(this, r22);
        r32.zza(this.zzv, this.zzb);
    }
}
