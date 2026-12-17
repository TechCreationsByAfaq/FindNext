package com.google.android.gms.tasks;

import java.util.concurrent.Executor;

/* loaded from: classes.dex */
final class zzh implements zzq {
    private final Executor zza;
    private final Object zzb;
    private OnCanceledListener zzc;

    public zzh(Executor r22, OnCanceledListener r32) {
        this.zzb = new Object();
        this.zza = r22;
        this.zzc = r32;
    }

    public static /* bridge */ /* synthetic */ OnCanceledListener zza(zzh r02) {
        return r02.zzc;
    }

    public static /* bridge */ /* synthetic */ Object zzb(zzh r02) {
        return r02.zzb;
    }

    @Override // com.google.android.gms.tasks.zzq
    public final void zzc() {
        Object r02 = this.zzb;
        monitor-enter(r02);
        this.zzc = null;     // Catch: Throwable -> L8
        monitor-exit(r02);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.tasks.zzq
    public final void zzd(Task r22) {
        if (r22.isCanceled() == false) goto L17;
        Object r23 = this.zzb;
        monitor-enter(r23);
    L10:
        th = move-exception;
        throw th;
    L7:
        if (this.zzc != null) goto L12;
        monitor-exit(r23);     // Catch: Throwable -> L10
        return;
    L12:
        monitor-exit(r23);     // Catch: Throwable -> L10
        this.zza.execute(new zzg(this));
        return;
    }
}
