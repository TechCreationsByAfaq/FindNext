package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.common.internal.I;
import com.google.android.gms.tasks.TaskCompletionSource;
import i3.r;
import j3.e;
import j3.u;
import j3.z;

/* loaded from: classes.dex */
final class zzady extends zzaff<Object, u> {
    private final zzaan zzv;

    public zzady(r r22, String r32) {
        super(2);
        I.g(r22);
        this.zzv = new zzaan(r22, r32);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafq
    public final String zza() {
        return "signInWithPhoneNumber";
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
