package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.common.internal.I;
import com.google.android.gms.tasks.TaskCompletionSource;
import j3.g;
import j3.u;

/* loaded from: classes.dex */
final class zzadx extends zzaff<Void, u> {
    private final boolean zzaa;
    private final String zzab;
    private final String zzac;
    private final String zzad;
    private final boolean zzae;
    private final String zzv;
    private final String zzw;
    private final String zzx;
    private final long zzy;
    private final boolean zzz;

    public zzadx(g r22, String r32, String r42, long r52, boolean r7, boolean r8, String r9, String r10, String r11, boolean r12) {
        super(8);
        I.g(r22);
        I.e(r32);
        String r23 = r22.f12747a;
        I.e(r23);
        this.zzv = r23;
        this.zzw = r32;
        this.zzx = r42;
        this.zzy = r52;
        this.zzz = r7;
        this.zzaa = r8;
        this.zzab = r9;
        this.zzac = r10;
        this.zzad = r11;
        this.zzae = r12;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafq
    public final String zza() {
        return "startMfaEnrollment";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaff
    public final void zzb() {
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafq
    public final void zza(TaskCompletionSource r16, zzaeo r17) {
        this.zzg = new zzafp(this, r16);
        r17.zza(this.zzv, this.zzw, this.zzx, this.zzy, this.zzz, this.zzaa, this.zzab, this.zzac, this.zzad, this.zzae, this.zzb);
    }
}
