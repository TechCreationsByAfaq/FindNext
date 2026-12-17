package com.google.android.gms.internal.location;

import java.util.concurrent.Executor;

/* loaded from: classes.dex */
enum zzfb extends Enum implements Executor {
    public static final zzfb zza = null;
    private static final /* synthetic */ zzfb[] zzb = null;

    static {
        zzfb r02 = new zzfb("INSTANCE", 0);
        zza = r02;
        zzb = new zzfb[]{r02};
    }

    zzfb(String r12, int r22) {
    }

    public static zzfb[] values() {
        return (zzfb[]) zzb.clone();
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
