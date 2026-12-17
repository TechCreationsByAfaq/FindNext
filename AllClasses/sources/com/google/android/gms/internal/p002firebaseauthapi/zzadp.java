package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.common.internal.I;
import com.google.android.gms.tasks.TaskCompletionSource;
import i3.C1200a;
import j3.u;

/* loaded from: classes.dex */
final class zzadp extends zzaff<Void, u> {
    private final zzahm zzv;
    private final String zzw;

    public zzadp(String r32, C1200a r42, String r52, String r6, String r7) {
        super(4);
        I.f(r32, "email cannot be null or empty");
        zzahm r02 = new zzahm(r42.f12575n);
        this.zzv = r02;
        r02.zzb(r32);
        r02.zza(r42);
        r02.zzc(r52);
        r02.zza(r6);
        this.zzw = r7;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafq
    public final String zza() {
        return this.zzw;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaff
    public final void zzb() {
        zzb(null);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafq
    public final void zza(TaskCompletionSource r22, zzaeo r32) {
        this.zzg = new zzafp(this, r22);
        r32.zzb(this.zzv, this.zzb);
    }
}
