package com.google.android.recaptcha.internal;

import L5.F;
import java.util.TimerTask;

/* loaded from: classes.dex */
public final class zzep extends TimerTask {
    final /* synthetic */ zzes zza;

    public zzep(zzes r12) {
        this.zza = r12;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        zzes r02 = this.zza;
        F.x(zzes.zzd(r02), null, new zzeq(r02, null), 3);
    }
}
