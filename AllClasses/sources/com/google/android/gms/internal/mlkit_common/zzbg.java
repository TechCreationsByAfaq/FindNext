package com.google.android.gms.internal.mlkit_common;

import java.util.concurrent.Executor;

/* loaded from: classes.dex */
enum zzbg extends Enum implements Executor {
    public static final zzbg zza = null;
    private static final /* synthetic */ zzbg[] zzb = null;

    static {
        zzbg r02 = new zzbg("INSTANCE", 0);
        zza = r02;
        zzb = new zzbg[]{r02};
    }

    zzbg(String r12, int r22) {
    }

    public static zzbg[] values() {
        return (zzbg[]) zzb.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable r12) {
        r12.run();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "MoreExecutors.directExecutor()";
    }
}
