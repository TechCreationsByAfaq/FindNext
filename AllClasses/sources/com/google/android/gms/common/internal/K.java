package com.google.android.gms.common.internal;

import android.app.PendingIntent;
import android.content.ContentProviderClient;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.Log;

/* loaded from: classes.dex */
public abstract class K {

    /* renamed from: a, reason: collision with root package name */
    public static final Uri f10358a = null;

    static {
        f10358a = new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").build();
    }

    public static Intent a(Context r52, S r6) {
        String r12 = r6.f10369a;
        Intent r22 = null;
        if (r12 != null) goto L7;
        return new Intent().setComponent(null);
    L7:
        if (r6.f10371c == false) goto L34;
        Bundle r32 = new Bundle();
        r32.putString("serviceActionBundleKey", r12);
        ContentProviderClient r53 = r52.getContentResolver().acquireUnstableContentProviderClient(f10358a);     // Catch: IllegalArgumentException -> L13 RemoteException -> L15
        if (r53 == null) goto L21;
        Bundle r33 = r53.call("serviceIntentCall", null, r32);     // Catch: Throwable -> L17
        r53.release();     // Catch: IllegalArgumentException -> L13 RemoteException -> L15
    L23:
        if (r33 == null) goto L30;
        Intent r54 = (Intent) r33.getParcelable("serviceResponseIntentKey");
        if (r54 == null) goto L28;
        r22 = r54;
        goto L30
    L28:
        PendingIntent r55 = (PendingIntent) r33.getParcelable("serviceMissingResolutionIntentKey");
        if (r55 == null) goto L30;
        StringBuilder r23 = new StringBuilder(r12.length() + 72);
        r23.append("Dynamic lookup for intent failed for action ");
        r23.append(r12);
        r23.append(" but has possible resolution");
        Log.w("ServiceBindIntentUtils", r23.toString());
        throw new J(new com.google.android.gms.common.a(25, r55));
    L30:
        if (r22 != null) goto L34;
        Log.w("ServiceBindIntentUtils", "Dynamic lookup for intent failed for action: ".concat(r12));
        goto L34
    L17:
        th = move-exception;
        r53.release();     // Catch: IllegalArgumentException -> L13 RemoteException -> L15
        throw th;     // Catch: IllegalArgumentException -> L13 RemoteException -> L15
    L21:
        throw new RemoteException("Failed to acquire ContentProviderClient");     // Catch: IllegalArgumentException -> L13 RemoteException -> L15
    L15:
        e = e;
    L22:
        Log.w("ServiceBindIntentUtils", "Dynamic intent resolution failed: ".concat(e.toString()));
        r33 = null;
    L13:
        e = e;
    L34:
        if (r22 == null) goto L36;
        return r22;
    L36:
        return new Intent(r12).setPackage(r6.f10370b);
    }
}
