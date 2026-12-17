package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.common.internal.I;
import com.google.android.gms.tasks.TaskCompletionSource;
import i3.p;
import j3.e;
import j3.u;

/* loaded from: classes.dex */
final class zzacv extends zzaff<Void, u> {
    private final p zzv;
    private final String zzw;
    private final String zzx;
    private final String zzy;

    public zzacv(p r12, String r22, String r32, String r42) {
        super(2);
        I.g(r12);
        throw null;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafq
    public final String zza() {
        return "finalizeMfaEnrollment";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaff
    public final void zzb() {
        e r02 = zzacq.zza(this.zzc, this.zzk);
        ((u) this.zze).a(this.zzj, r02);
        zzb(null);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafq
    public final void zza(TaskCompletionSource r8, zzaeo r9) {
        this.zzg = new zzafp(this, r8);
        r9.zza(null, this.zzw, this.zzx, this.zzy, this.zzb);
    }
}
