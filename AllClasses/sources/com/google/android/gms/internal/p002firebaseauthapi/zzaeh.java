package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.common.internal.I;
import com.google.android.gms.tasks.TaskCompletionSource;
import i3.C1200a;

/* loaded from: classes.dex */
final class zzaeh extends zzaff<Void, Void> {
    private final zzahm zzv;

    public zzaeh(String r22, String r32, C1200a r42) {
        super(6);
        I.e(r22);
        I.e(r32);
        I.g(r42);
        this.zzv = zzahm.zza(r42, r22, r32);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafq
    public final String zza() {
        return "verifyBeforeUpdateEmail";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaff
    public final void zzb() {
        zzb(null);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafq
    public final void zza(TaskCompletionSource r22, zzaeo r32) {
        this.zzg = new zzafp(this, r22);
        r32.zzc(this.zzv, this.zzb);
    }
}
