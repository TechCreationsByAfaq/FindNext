package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.common.internal.I;
import com.google.android.gms.tasks.TaskCompletionSource;
import j3.u;

/* loaded from: classes.dex */
final class zzacp extends zzaff<Void, u> {
    private final String zzv;
    private final String zzw;

    public zzacp(String r22, String r32) {
        super(7);
        I.f(r22, "code cannot be null or empty");
        this.zzv = r22;
        this.zzw = r32;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafq
    public final String zza() {
        return "applyActionCode";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaff
    public final void zzb() {
        zzb(null);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafq
    public final void zza(TaskCompletionSource r32, zzaeo r42) {
        this.zzg = new zzafp(this, r32);
        r42.zza(this.zzv, this.zzw, this.zzb);
    }
}
