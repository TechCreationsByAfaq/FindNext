package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.common.internal.I;
import com.google.android.gms.tasks.TaskCompletionSource;
import i3.C1203d;
import i3.l;
import j3.e;
import j3.u;
import j3.z;

/* loaded from: classes.dex */
final class zzadd extends zzaff<Object, u> {
    private final C1203d zzv;

    public zzadd(C1203d r22) {
        super(2);
        I.h(r22, "credential cannot be null");
        this.zzv = r22;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafq
    public final String zza() {
        return "linkEmailAuthCredential";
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
        C1203d r02 = this.zzv;
        l r12 = this.zzd;
        r02.getClass();
        r02.f12584d = ((e) r12).f12732a.zzf();
        r02.f12585e = true;
        r42.zza(new zzagx(r02, null, null), this.zzb);
    }
}
