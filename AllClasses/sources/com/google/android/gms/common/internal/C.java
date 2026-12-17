package com.google.android.gms.common.internal;

import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.os.Build;
import android.util.Log;

/* loaded from: classes.dex */
public abstract class C implements DialogInterface.OnClickListener {
    public abstract void a();

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface r52, int r6) {
        a();     // Catch: Throwable -> L4 ActivityNotFoundException -> L6
    L11:
        r52.dismiss();
        return;
    L6:
        e = move-exception;
        String r02 = "Failed to start resolution intent.";
        if (true != Build.FINGERPRINT.contains("generic")) goto L10;
        r02 = "Failed to start resolution intent. This may occur when resolving Google Play services connection issues on emulators with Google APIs but not Google Play Store.";
    L10:
        Log.e("DialogRedirect", r02, e);     // Catch: Throwable -> L4
    L4:
        th = move-exception;
        r52.dismiss();
        throw th;
    }
}
