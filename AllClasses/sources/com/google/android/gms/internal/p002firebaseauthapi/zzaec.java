package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.common.internal.I;
import com.google.android.gms.tasks.TaskCompletionSource;
import j3.u;

/* loaded from: classes.dex */
final class zzaec extends zzaff<Void, u> {
    private final String zzv;
    private final String zzw;
    private final String zzx;

    public zzaec(String r22, String r32, String r42) {
        super(2);
        I.e(r22);
        this.zzv = r22;
        I.e(r32);
        this.zzw = r32;
        this.zzx = r42;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafq
    public final String zza() {
        return "unenrollMfa";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaff
    public final void zzb() {
        ((u) this.zze).a(this.zzj, zzacq.zza(this.zzc, this.zzk));
        zzb(null);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafq
    public final void zza(TaskCompletionSource r42, zzaeo r52) {
        this.zzg = new zzafp(this, r42);
        r52.zza(this.zzv, this.zzw, this.zzx, this.zzb);
    }
}
