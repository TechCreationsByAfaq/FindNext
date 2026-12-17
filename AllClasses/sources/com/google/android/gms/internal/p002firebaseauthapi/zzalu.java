package com.google.android.gms.internal.p002firebaseauthapi;

/* loaded from: classes.dex */
public class zzalu {
    private volatile zzamm zza;
    private volatile zzajv zzb;
    private volatile boolean zzc;

    public zzalu() {
    }

    public boolean equals(Object r32) {
        if (this != r32) goto L6;
        return true;
    L6:
        if ((r32 instanceof zzalu) == true) goto L9;
        return false;
    L9:
        zzalu r33 = (zzalu) r32;
        zzamm r02 = this.zza;
        zzamm r12 = r33.zza;
        if (r02 != null) goto L14;
        if (r12 != null) goto L14;
        return zzb().equals(r33.zzb());
    L14:
        if (r02 == null) goto L18;
        if (r12 == null) goto L18;
        return r02.equals(r12);
    L18:
        if (r02 == null) goto L22;
        return r02.equals(r33.zzb(r02.zzs()));
    L22:
        return zzb(r12.zzs()).equals(r12);
    }

    public int hashCode() {
        return 1;
    }

    public final int zza() {
        if (this.zzb == null) goto L7;
        return this.zzb.zzb();
    L7:
        if (this.zza != null) goto L9;
        return 0;
    L9:
        return this.zza.zzl();
    }

    public final zzajv zzb() {
        if (this.zzb != null) goto L5;
        monitor-enter(this);
    L12:
        th = move-exception;
        throw th;
    L8:
        if (this.zzb == null) goto L15;
        zzajv r02 = this.zzb;     // Catch: Throwable -> L12
        monitor-exit(this);     // Catch: Throwable -> L12
        return r02;
    L15:
        if (this.zza != null) goto L17;
        this.zzb = zzajv.zza;     // Catch: Throwable -> L12
    L18:
        zzajv r03 = this.zzb;     // Catch: Throwable -> L12
        monitor-exit(this);     // Catch: Throwable -> L12
        return r03;
    L17:
        this.zzb = this.zza.zzj();     // Catch: Throwable -> L12
        goto L18
    L5:
        return this.zzb;
    }

    public final zzamm zza(zzamm r32) {
        zzamm r02 = this.zza;
        this.zzb = null;
        this.zza = r32;
        return r02;
    }

    private final zzamm zzb(zzamm r22) {
        if (this.zza != null) goto L20;
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L6:
        if (this.zza == null) goto L21;
        monitor-exit(this);     // Catch: Throwable -> L9
        goto L20
    L21:
        this.zza = r22;     // Catch: Throwable -> L9 zzall -> L13
        this.zzb = zzajv.zza;     // Catch: Throwable -> L9 zzall -> L13
    L15:
        monitor-exit(this);     // Catch: Throwable -> L9
        goto L20
    L14:
        this.zzc = true;     // Catch: Throwable -> L9
        this.zza = r22;     // Catch: Throwable -> L9
        this.zzb = zzajv.zza;     // Catch: Throwable -> L9
    L20:
        return this.zza;
    }
}
