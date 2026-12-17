package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.common.internal.I;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
final class zzacz extends zzaff<zzahs, Void> {
    private final zzaht zzv;

    public zzacz(String r22, String r32) {
        super(10);
        I.e(r32);
        this.zzv = zzaht.zza(r22, r32);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafq
    public final String zza() {
        return "getRecaptchaConfig";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaff
    public final void zzb() {
        zzb(this.zzr);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafq
    public final void zza(TaskCompletionSource r22, zzaeo r32) {
        this.zzg = new zzafp(this, r22);
        r32.zza(this.zzv, this.zzb);
    }
}
