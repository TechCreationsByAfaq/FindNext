package com.google.android.gms.tasks;

import java.util.concurrent.ExecutionException;

/* loaded from: classes.dex */
final class zzaf<T> implements zzae<T> {
    private final Object zza;
    private final int zzb;
    private final zzw zzc;
    private int zzd;
    private int zze;
    private int zzf;
    private Exception zzg;
    private boolean zzh;

    public zzaf(int r22, zzw r32) {
        this.zza = new Object();
        this.zzb = r22;
        this.zzc = r32;
    }

    private final void zza() {
        if (((this.zzd + this.zze) + this.zzf) == this.zzb) goto L5;
        return;
    L5:
        if (this.zzg == null) goto L9;
        this.zzc.zza(new ExecutionException(this.zze + " out of " + this.zzb + " underlying tasks failed", this.zzg));
        return;
    L9:
        if (this.zzh == false) goto L12;
        this.zzc.zzc();
        return;
    L12:
        this.zzc.zzb(null);
    }

    @Override // com.google.android.gms.tasks.OnCanceledListener
    public final void onCanceled() {
        Object r02 = this.zza;
        monitor-enter(r02);
        this.zzf++;
        this.zzh = true;     // Catch: Throwable -> L7
        zza();     // Catch: Throwable -> L7
        monitor-exit(r02);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception r32) {
        Object r02 = this.zza;
        monitor-enter(r02);
        this.zze++;
        this.zzg = r32;     // Catch: Throwable -> L7
        zza();     // Catch: Throwable -> L7
        monitor-exit(r02);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(T r22) {
        Object r23 = this.zza;
        monitor-enter(r23);
        this.zzd++;
        zza();     // Catch: Throwable -> L7
        monitor-exit(r23);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
