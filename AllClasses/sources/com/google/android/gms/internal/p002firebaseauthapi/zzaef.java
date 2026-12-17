package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.common.internal.I;
import com.google.android.gms.tasks.TaskCompletionSource;
import i3.r;
import j3.e;
import j3.u;

/* loaded from: classes.dex */
final class zzaef extends zzaff<Void, u> {
    private final r zzv;

    public zzaef(r r22) {
        super(2);
        I.g(r22);
        this.zzv = r22;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafq
    public final String zza() {
        return "updatePhoneNumber";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaff
    public final void zzb() {
        ((u) this.zze).a(this.zzj, zzacq.zza(this.zzc, this.zzk));
        zzb(null);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafq
    public final void zza(TaskCompletionSource r32, zzaeo r42) {
        this.zzg = new zzafp(this, r32);
        r42.zza(new zzahz(((e) this.zzd).f12732a.zzf(), zzafw.zza(this.zzv)), this.zzb);
    }
}
