package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.I;
import com.google.android.gms.tasks.TaskCompletionSource;
import i3.l;
import i3.p;
import j3.e;
import j3.u;
import j3.z;

/* loaded from: classes.dex */
final class zzacy extends zzaff<Object, u> {
    private final p zzv;
    private final String zzw;
    private final String zzx;

    public zzacy(p r12, String r22, String r32) {
        super(2);
        I.g(r12);
        throw null;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafq
    public final String zza() {
        return "finalizeMfaSignIn";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaff
    public final void zzb() {
        e r02 = zzacq.zza(this.zzc, this.zzk);
        l r12 = this.zzd;
        if (r12 != null) goto L5;
    L9:
        ((u) this.zze).a(this.zzj, r02);
        zzb(new z(r02));
        return;
    L5:
        if (((e) r12).f12733b.f12724a.equalsIgnoreCase(r02.f12733b.f12724a) == true) goto L9;
        zza(new Status(17024, null, null, null));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafq
    public final void zza(TaskCompletionSource r42, zzaeo r52) {
        this.zzg = new zzafp(this, r42);
        r52.zza(this.zzw, null, this.zzx, this.zzb);
    }
}
