package com.google.android.gms.internal.p002firebaseauthapi;

import android.text.TextUtils;
import com.google.android.gms.common.internal.I;
import com.google.android.gms.tasks.TaskCompletionSource;
import i3.m;
import j3.l;
import j3.u;

/* loaded from: classes.dex */
final class zzacx extends zzaff<m, u> {
    private final String zzv;

    public zzacx(String r22) {
        super(1);
        I.f(r22, "refresh token cannot be null");
        this.zzv = r22;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafq
    public final String zza() {
        return "getAccessToken";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaff
    public final void zzb() {
        if (TextUtils.isEmpty(this.zzj.zzd()) == false) goto L5;
        this.zzj.zzc(this.zzv);
    L5:
        ((u) this.zze).a(this.zzj, this.zzd);
        zzb(l.a(this.zzj.zzc()));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafq
    public final void zza(TaskCompletionSource r22, zzaeo r32) {
        this.zzg = new zzafp(this, r22);
        r32.zzb(this.zzv, this.zzb);
    }
}
