package com.google.android.gms.internal.p002firebaseauthapi;

import android.content.Context;
import com.google.android.gms.common.d;

/* loaded from: classes.dex */
public final class zzaeu {
    private static Boolean zza;

    public static boolean zza(Context r22) {
        if (zza != null) goto L13;
        int r23 = d.getInstance().isGooglePlayServicesAvailable(r22, 12451000);
        if (r23 != 0) goto L7;
    L10:
        boolean r24 = true;
    L11:
        zza = Boolean.valueOf(r24);
        goto L13
    L7:
        if (r23 == 2) goto L10;
        r24 = false;
    L13:
        return zza.booleanValue();
    }
}
