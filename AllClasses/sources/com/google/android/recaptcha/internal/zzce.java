package com.google.android.recaptcha.internal;

/* loaded from: classes.dex */
public final class zzce extends Exception {
    private final Throwable zza;
    private final zztd zzb;
    private final int zzc;
    private final int zzd;

    public zzce(int r12, int r22, Throwable r32) {
        this.zzc = r12;
        this.zzd = r22;
        this.zza = r32;
        zztd r33 = zzte.zzf();
        r33.zzq(r22);
        r33.zzr(r12);
        this.zzb = r33;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.zza;
    }

    public final zztd zza() {
        return this.zzb;
    }

    public final int zzb() {
        return this.zzd;
    }
}
