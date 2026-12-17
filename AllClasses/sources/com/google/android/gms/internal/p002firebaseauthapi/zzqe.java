package com.google.android.gms.internal.p002firebaseauthapi;

/* loaded from: classes.dex */
public final class zzqe implements zzqf {
    private final zzaaj zza;
    private final zzxb zzb;

    private zzqe(zzxb r12, zzaaj r22) {
        this.zzb = r12;
        this.zza = r22;
    }

    public static zzqe zza(zzxb r22) {
        return new zzqe(r22, zzqn.zza(r22.zzf()));
    }

    public static zzqe zzb(zzxb r22) {
        return new zzqe(r22, zzqn.zzb(r22.zzf()));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzqf
    public final zzaaj zzc() {
        return this.zza;
    }

    public final zzxb zza() {
        return this.zzb;
    }
}
