package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.common.internal.I;
import com.google.android.gms.tasks.TaskCompletionSource;
import j3.e;
import j3.u;
import j3.z;

/* loaded from: classes.dex */
final class zzadt extends zzaff<Object, u> {
    private final zzajc zzv;

    public zzadt(String r22, String r32) {
        super(2);
        I.f(r22, "token cannot be null or empty");
        this.zzv = new zzajc(r22, r32);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafq
    public final String zza() {
        return "signInWithCustomToken";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaff
    public final void zzb() {
        e r02 = zzacq.zza(this.zzc, this.zzk);
        ((u) this.zze).a(this.zzj, r02);
        zzb(new z(r02));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafq
    public final void zza(TaskCompletionSource r22, zzaeo r32) {
        this.zzg = new zzafp(this, r22);
        r32.zza(this.zzv, this.zzb);
    }
}
