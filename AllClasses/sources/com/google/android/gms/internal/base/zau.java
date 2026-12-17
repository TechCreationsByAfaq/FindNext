package com.google.android.gms.internal.base;

import android.os.Handler;
import android.os.Looper;

/* loaded from: classes.dex */
public class zau extends Handler {
    private final Looper zaa;

    public zau() {
        this.zaa = Looper.getMainLooper();
    }

    public zau(Looper r12) {
        super(r12);
        this.zaa = Looper.getMainLooper();
    }

    public zau(Looper r12, Handler.Callback r22) {
        super(r12, r22);
        this.zaa = Looper.getMainLooper();
    }
}
