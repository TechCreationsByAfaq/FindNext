package com.google.android.gms.internal.mlkit_common;

import android.os.Handler;
import android.os.Looper;

/* loaded from: classes.dex */
public final class zza extends Handler {
    private final Looper zza;

    public zza() {
        this.zza = Looper.getMainLooper();
    }

    public zza(Looper r12) {
        super(r12);
        this.zza = Looper.getMainLooper();
    }
}
