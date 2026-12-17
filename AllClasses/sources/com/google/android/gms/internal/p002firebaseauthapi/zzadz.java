package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.common.internal.I;
import com.google.android.gms.tasks.TaskCompletionSource;
import i3.t;
import i3.v;

/* loaded from: classes.dex */
final class zzadz extends zzaff<Void, t> {
    private final zzaaq zzv;

    public zzadz(v r15, String r16, String r17, long r18, boolean r20, boolean r21, String r22, String r23, String r24, boolean r25) {
        super(8);
        I.g(r15);
        I.e(r16);
        this.zzv = new zzaaq(r15, r16, r17, r18, r20, r21, r22, r23, r24, r25);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafq
    public final String zza() {
        return "startMfaSignInWithPhoneNumber";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaff
    public final void zzb() {
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafq
    public final void zza(TaskCompletionSource r22, zzaeo r32) {
        this.zzg = new zzafp(this, r22);
        r32.zza(this.zzv, this.zzb);
    }
}
