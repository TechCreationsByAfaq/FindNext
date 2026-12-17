package com.mapbox.common;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Handler;
import android.os.Looper;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
class ConnectionChangeCallback extends ConnectivityManager.NetworkCallback {
    private final WeakReference<Reachability> reachability;

    public ConnectionChangeCallback(Reachability r22) {
        this.reachability = new WeakReference(r22);
    }

    public static /* synthetic */ void a(ConnectionChangeCallback r02) {
        r02.lambda$notifyReachability$0();
    }

    private /* synthetic */ void lambda$notifyReachability$0() {
        Reachability r02 = this.reachability.get();
        if (r02 == null) goto L6;
        r02.onNetworkChanged();
        return;
    }

    private void notifyReachability() {
        if (Looper.myLooper() != Looper.getMainLooper()) goto L5;
        boolean r02 = true;
    L6:
        a r12 = new a(this, 0);
        if (r02 == false) goto L9;
        r12.run();
        return;
    L9:
        new Handler(Looper.getMainLooper()).post(r12);
        return;
    L5:
        r02 = false;
        goto L6
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onAvailable(Network r12) {
        notifyReachability();
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onCapabilitiesChanged(Network r12, NetworkCapabilities r22) {
        notifyReachability();
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLost(Network r12) {
        notifyReachability();
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onUnavailable() {
        notifyReachability();
    }
}
