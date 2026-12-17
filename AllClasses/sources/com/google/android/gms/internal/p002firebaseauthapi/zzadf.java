package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.I;
import com.google.android.gms.tasks.TaskCompletionSource;
import d4.AbstractC0984a;
import i3.AbstractC1202c;
import j3.e;
import j3.u;
import j3.z;

/* loaded from: classes.dex */
final class zzadf extends zzaff<Object, u> {
    private final zzajb zzv;

    public zzadf(AbstractC1202c r22, String r32) {
        super(2);
        I.h(r22, "credential cannot be null");
        this.zzv = AbstractC0984a.Z(r22, r32).zza(false);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafq
    public final String zza() {
        return "reauthenticateWithCredentialWithData";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaff
    public final void zzb() {
        e r02 = zzacq.zza(this.zzc, this.zzk);
        if (((e) this.zzd).f12733b.f12724a.equalsIgnoreCase(r02.f12733b.f12724a) == false) goto L6;
        ((u) this.zze).a(this.zzj, r02);
        zzb(new z(r02));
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
