package com.google.android.gms.internal.common;

import android.os.Handler;
import android.os.Looper;

/* loaded from: classes.dex */
public class zzg extends Handler {
    private final Looper zza;

    public zzg() {
        this.zza = Looper.getMainLooper();
    }

    public zzg(Looper r12) {
        super(r12);
        this.zza = Looper.getMainLooper();
    }

    public zzg(Looper r12, Handler.Callback r22) {
        super(r12, r22);
        this.zza = Looper.getMainLooper();
    }
}
