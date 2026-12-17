package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.common.internal.I;
import com.google.android.gms.tasks.TaskCompletionSource;
import i3.C1203d;
import j3.e;
import j3.u;
import j3.z;

/* loaded from: classes.dex */
final class zzadc extends zzaff<Object, u> {
    private final C1203d zzv;
    private final String zzw;

    public zzadc(C1203d r32, String r42) {
        super(2);
        I.h(r32, "credential cannot be null");
        this.zzv = r32;
        I.f(r32.f12581a, "email cannot be null");
        I.f(r32.f12582b, "password cannot be null");
        this.zzw = r42;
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
    public final void zza(TaskCompletionSource r8, zzaeo r9) {
        this.zzg = new zzafp(this, r8);
        C1203d r82 = this.zzv;
        String r12 = r82.f12581a;
        String r22 = r82.f12582b;
        I.e(r22);
        r9.zza(r12, r22, ((e) this.zzd).f12732a.zzf(), this.zzd.b(), this.zzw, this.zzb);
    }
}
