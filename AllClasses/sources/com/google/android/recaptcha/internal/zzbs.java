package com.google.android.recaptcha.internal;

import android.content.Context;
import com.google.android.gms.common.d;

/* loaded from: classes.dex */
public final class zzbs {
    private final d zza;

    public zzbs(d r12) {
        this.zza = r12;
    }

    public final int zza(Context r32) {
        int r33 = this.zza.isGooglePlayServicesAvailable(r32);
        if (r33 != 1) goto L5;
        return 4;
    L5:
        if (r33 != 3) goto L7;
        return 4;
    L7:
        if (r33 == 9) goto L12;
        return 3;
    L12:
        return 4;
    }

    public zzbs() {
        this.zza = d.getInstance();
    }
}
