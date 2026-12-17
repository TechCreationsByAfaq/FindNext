package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.common.internal.I;
import com.google.android.gms.tasks.TaskCompletionSource;
import j3.u;

/* loaded from: classes.dex */
final class zzacr extends zzaff<Void, u> {
    private final zzaic zzv;

    public zzacr(String r22, String r32, String r42) {
        super(4);
        I.f(r22, "code cannot be null or empty");
        I.f(r32, "new password cannot be null or empty");
        this.zzv = new zzaic(r22, r32, r42);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafq
    public final String zza() {
        return "confirmPasswordReset";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaff
    public final void zzb() {
        zzb(null);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafq
    public final void zza(TaskCompletionSource r22, zzaeo r32) {
        this.zzg = new zzafp(this, r22);
        r32.zza(this.zzv, this.zzb);
    }
}
