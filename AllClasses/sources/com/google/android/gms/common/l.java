package com.google.android.gms.common;

import android.content.Context;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.internal.base.zau;

/* loaded from: classes.dex */
public final class l extends zau {

    /* renamed from: a, reason: collision with root package name */
    public final Context f10460a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ GoogleApiAvailability f10461b;

    public l(GoogleApiAvailability r12, Context r22) {
        this.f10461b = r12;
        if (Looper.myLooper() != null) goto L5;
        Looper r13 = Looper.getMainLooper();
    L6:
        super(r13);
        this.f10460a = r22.getApplicationContext();
        return;
    L5:
        r13 = Looper.myLooper();
        goto L6
    }

    @Override // android.os.Handler
    public final void handleMessage(Message r42) {
        int r43 = r42.what;
        if (r43 == 1) goto L6;
        Log.w("GoogleApiAvailability", "Don't know how to handle this message: " + r43);
        return;
    L6:
        GoogleApiAvailability r44 = this.f10461b;
        Context r02 = this.f10460a;
        int r12 = r44.isGooglePlayServicesAvailable(r02);
        if (r44.isUserResolvableError(r12) == false) goto L10;
        r44.showErrorNotification(r02, r12);
        return;
    }
}
