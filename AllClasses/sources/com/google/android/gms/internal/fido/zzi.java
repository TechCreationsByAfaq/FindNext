package com.google.android.gms.internal.fido;

import android.app.Activity;
import android.app.PendingIntent;

@Deprecated
/* loaded from: classes.dex */
public final class zzi {
    private final PendingIntent zza;

    public zzi(PendingIntent r12) {
        this.zza = r12;
    }

    public final boolean hasPendingIntent() {
        if (this.zza == null) goto L6;
        return true;
    L6:
        return false;
    }

    public final void launchPendingIntent(Activity r9, int r10) {
        PendingIntent r02 = this.zza;
        if (r02 == null) goto L7;
        r9.startIntentSenderForResult(r02.getIntentSender(), r10, null, 0, 0, 0);
        return;
    L7:
        throw new IllegalStateException("No PendingIntent available");
    }
}
