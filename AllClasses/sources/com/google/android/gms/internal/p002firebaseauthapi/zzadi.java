package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.I;
import com.google.android.gms.tasks.TaskCompletionSource;
import i3.C1203d;
import j3.e;
import j3.u;

/* loaded from: classes.dex */
final class zzadi extends zzaff<Void, u> {
    private final zzagx zzv;

    public zzadi(C1203d r32, String r42) {
        super(2);
        I.h(r32, "Credential cannot be null");
        this.zzv = new zzagx(r32, null, r42);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafq
    public final String zza() {
        return "reauthenticateWithEmailLink";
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
    public final void zza(TaskCompletionSource r22, zzaeo r32) {
        this.zzg = new zzafp(this, r22);
        r32.zza(this.zzv, this.zzb);
    }
}
