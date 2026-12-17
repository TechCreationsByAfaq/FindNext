package com.google.android.recaptcha.internal;

import L5.F;
import java.util.TimerTask;

/* loaded from: classes.dex */
public final class zzai extends TimerTask {
    final /* synthetic */ zzan zza;

    public zzai(zzan r12) {
        this.zza = r12;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        zzan r02 = this.zza;
        F.x(zzan.zzg(r02), null, new zzaj(r02, null), 3);
    }
}
