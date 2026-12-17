package com.google.android.gms.auth.api.signin;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.util.Log;
import x2.l;

/* loaded from: classes.dex */
public final class RevocationBoundService extends Service {
    public RevocationBoundService() {
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent r42) {
        if ("com.google.android.gms.auth.api.signin.RevocationBoundService.disconnect".equals(r42.getAction()) == true) goto L10;
        if ("com.google.android.gms.auth.api.signin.RevocationBoundService.clearClientState".equals(r42.getAction()) == true) goto L10;
        Log.w("RevocationService", "Unknown action sent to RevocationBoundService: ".concat(String.valueOf(r42.getAction())));
        return null;
    L10:
        if (Log.isLoggable("RevocationService", 2) == false) goto L13;
        Log.v("RevocationService", "RevocationBoundService handling ".concat(String.valueOf(r42.getAction())));
    L13:
        return new l(this);
    }
}
