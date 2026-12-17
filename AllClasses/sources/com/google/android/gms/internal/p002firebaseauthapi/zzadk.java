package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.I;
import com.google.android.gms.tasks.TaskCompletionSource;
import j3.e;
import j3.u;

/* loaded from: classes.dex */
final class zzadk extends zzaff<Void, u> {
    private final String zzv;
    private final String zzw;
    private final String zzx;
    private final String zzy;

    public zzadk(String r22, String r32, String r42, String r52) {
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
        return "reauthenticateWithEmailPassword";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaff
    public final void zzb() {
        e r02 = zzacq.zza(this.zzc, this.zzk);
        if (((e) this.zzd).f12733b.f12724a.equalsIgnoreCase(r02.f12733b.f12724a) == false) goto L6;
        ((u) this.zze).a(this.zzj, r02);
        zzb(null);
        return;
    L6:
        zza(new Status(17024, null, null, null));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafq
    public final void zza(TaskCompletionSource r8, zzaeo r9) {
        this.zzg = new zzafp(this, r8);
        r9.zzb(this.zzv, this.zzw, this.zzx, this.zzy, this.zzb);
    }
}
