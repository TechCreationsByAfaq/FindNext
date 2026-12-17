package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.common.internal.I;
import com.google.android.gms.tasks.TaskCompletionSource;
import j3.e;
import j3.u;

/* loaded from: classes.dex */
final class zzaeg extends zzaff<Void, u> {
    private final String zzv;

    public zzaeg(String r22) {
        super(2);
        I.f(r22, "password cannot be null or empty");
        this.zzv = r22;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafq
    public final String zza() {
        return "updatePassword";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaff
    public final void zzb() {
        ((u) this.zze).a(this.zzj, zzacq.zza(this.zzc, this.zzk));
        zzb(null);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafq
    public final void zza(TaskCompletionSource r32, zzaeo r42) {
        this.zzg = new zzafp(this, r32);
        r42.zzc(((e) this.zzd).f12732a.zzf(), this.zzv, this.zzb);
    }
}
