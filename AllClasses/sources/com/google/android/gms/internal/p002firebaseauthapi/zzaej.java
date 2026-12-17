package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.common.internal.I;
import com.google.android.gms.tasks.TaskCompletionSource;
import i3.t;

/* loaded from: classes.dex */
final class zzaej extends zzaff<Void, t> {
    private final zzaij zzv;

    public zzaej(zzaij r22) {
        super(8);
        I.g(r22);
        this.zzv = r22;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafq
    public final String zza() {
        return "verifyPhoneNumber";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaff
    public final void zzb() {
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafq
    public final void zza(TaskCompletionSource r22, zzaeo r32) {
        this.zzg = new zzafp(this, r22);
        r32.zza(this.zzv, this.zzb);
    }
}
