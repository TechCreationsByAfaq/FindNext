package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.common.internal.I;
import com.google.android.gms.tasks.TaskCompletionSource;
import i3.C1200a;
import j3.u;

/* loaded from: classes.dex */
final class zzadq extends zzaff<Void, u> {
    private final zzahm zzv;

    public zzadq(String r32, C1200a r42) {
        super(6);
        I.f(r32, "token cannot be null or empty");
        zzahm r02 = new zzahm(4);
        this.zzv = r02;
        r02.zzd(r32);
        if (r42 == null) goto L6;
        r02.zza(r42);
        return;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafq
    public final String zza() {
        return "sendEmailVerification";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaff
    public final void zzb() {
        zzb(null);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafq
    public final void zza(TaskCompletionSource r22, zzaeo r32) {
        this.zzg = new zzafp(this, r22);
        r32.zza(this.zzv, this.zzb);
    }
}
