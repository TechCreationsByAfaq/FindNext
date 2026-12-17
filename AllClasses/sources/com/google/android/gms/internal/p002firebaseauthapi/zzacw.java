package com.google.android.gms.internal.p002firebaseauthapi;

import C.y;
import com.google.android.gms.common.internal.I;
import com.google.android.gms.tasks.TaskCompletionSource;
import j3.u;
import java.util.List;

/* loaded from: classes.dex */
final class zzacw extends zzaff<Object, u> {
    private final String zzv;
    private final String zzw;

    public zzacw(String r22, String r32) {
        super(3);
        I.f(r22, "email cannot be null or empty");
        this.zzv = r22;
        this.zzw = r32;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafq
    public final String zza() {
        return "fetchSignInMethodsForEmail";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaff
    public final void zzb() {
        if (this.zzl.zza() != null) goto L5;
        List<String> r12 = zzah.zzg();
    L6:
        zzb(new y(r12, 17));
        return;
    L5:
        r12 = this.zzl.zza();
        I.g(r12);
        goto L6
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafq
    public final void zza(TaskCompletionSource r32, zzaeo r42) {
        this.zzg = new zzafp(this, r32);
        r42.zze(this.zzv, this.zzw, this.zzb);
    }
}
