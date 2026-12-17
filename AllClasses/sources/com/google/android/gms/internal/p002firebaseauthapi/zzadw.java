package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.common.internal.I;
import com.google.android.gms.tasks.TaskCompletionSource;
import j3.e;
import j3.u;
import j3.z;

/* loaded from: classes.dex */
final class zzadw extends zzaff<Object, u> {
    private final String zzv;
    private final String zzw;
    private final String zzx;
    private final String zzy;

    public zzadw(String r22, String r32, String r42, String r52) {
        super(2);
        I.f(r22, "email cannot be null or empty");
        I.f(r32, "password cannot be null or empty");
        this.zzv = r22;
        this.zzw = r32;
        this.zzx = r42;
        this.zzy = r52;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafq
    public final String zza() {
        return "signInWithEmailAndPassword";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaff
    public final void zzb() {
        e r02 = zzacq.zza(this.zzc, this.zzk);
        ((u) this.zze).a(this.zzj, r02);
        zzb(new z(r02));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafq
    public final void zza(TaskCompletionSource r8, zzaeo r9) {
        this.zzg = new zzafp(this, r8);
        r9.zzb(this.zzv, this.zzw, this.zzx, this.zzy, this.zzb);
    }
}
