package com.google.android.recaptcha.internal;

import java.util.concurrent.Executor;

/* loaded from: classes.dex */
final class zzbv implements Executor {
    public static final zzbv zza = null;

    static {
        zza = new zzbv();
    }

    private zzbv() {
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable r12) {
        r12.run();
    }
}
