package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.common.internal.I;
import com.google.android.gms.tasks.TaskCompletionSource;
import d4.AbstractC0984a;
import i3.AbstractC1202c;
import j3.e;
import j3.u;
import j3.z;

/* loaded from: classes.dex */
final class zzadb extends zzaff<Object, u> {
    private final zzajb zzv;

    public zzadb(AbstractC1202c r22) {
        super(2);
        I.h(r22, "credential cannot be null");
        this.zzv = AbstractC0984a.Z(r22, null);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafq
    public final String zza() {
        return "linkFederatedCredential";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaff
    public final void zzb() {
        e r02 = zzacq.zza(this.zzc, this.zzk);
        ((u) this.zze).a(this.zzj, r02);
        zzb(new z(r02));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafq
    public final void zza(TaskCompletionSource r32, zzaeo r42) {
        this.zzg = new zzafp(this, r32);
        r42.zza(((e) this.zzd).f12732a.zzf(), this.zzv, this.zzb);
    }
}
