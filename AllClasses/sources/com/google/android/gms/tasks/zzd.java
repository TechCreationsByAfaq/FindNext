package com.google.android.gms.tasks;

import java.util.concurrent.Executor;

/* loaded from: classes.dex */
final class zzd implements zzq {
    private final Executor zza;
    private final Continuation zzb;
    private final zzw zzc;

    public zzd(Executor r12, Continuation r22, zzw r32) {
        this.zza = r12;
        this.zzb = r22;
        this.zzc = r32;
    }

    public static /* bridge */ /* synthetic */ Continuation zza(zzd r02) {
        return r02.zzb;
    }

    public static /* bridge */ /* synthetic */ zzw zzb(zzd r02) {
        return r02.zzc;
    }

    @Override // com.google.android.gms.tasks.zzq
    public final void zzc() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.tasks.zzq
    public final void zzd(Task r22) {
        zzc r02 = new zzc(this, r22);
        this.zza.execute(r02);
    }
}
