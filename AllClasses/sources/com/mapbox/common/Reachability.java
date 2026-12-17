package com.mapbox.common;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.os.Handler;
import android.os.Looper;
import g1.AbstractC1126h;
import java.io.IOException;
import java.net.InetAddress;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public class Reachability implements ReachabilityInterface {
    public final String TAG;
    private ConnectionChangeCallback callback;
    private final ConnectivityManager connectivityManager;
    private final Context context;
    private NetworkStatus currentStatus;
    private final String hostname;
    private final Map<Long, ReachabilityChanged> listeners;
    private boolean networkConnected;
    private final ReachabilityOfflineSwitchObserver offlineObserver;
    public int peer;
    private boolean publish;
    public int timeoutInMs;

    /* renamed from: com.mapbox.common.Reachability$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
    }

    public class ReachabilityOfflineSwitchObserver implements OfflineSwitchObserver {
        final /* synthetic */ Reachability this$0;

        private ReachabilityOfflineSwitchObserver(Reachability r12) {
            this.this$0 = r12;
        }

        public static /* synthetic */ void a(ReachabilityOfflineSwitchObserver r02, boolean r12) {
            r02.lambda$statusChanged$0(r12);
        }

        private /* synthetic */ void lambda$statusChanged$0(boolean r22) {
            Reachability.access$100(this.this$0, r22);
            this.this$0.onNetworkChanged();
        }

        @Override // com.mapbox.common.OfflineSwitchObserver
        public void statusChanged(boolean r42) {
            if (Looper.myLooper() != Looper.getMainLooper()) goto L5;
            boolean r02 = true;
        L6:
            e r12 = new e(0, this, r42);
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

        public /* synthetic */ ReachabilityOfflineSwitchObserver(Reachability r12, AnonymousClass1 r22) {
            this(r12);
        }
    }

    public Reachability(String r52) {
        this.TAG = "MapboxReachability";
        this.timeoutInMs = 200;
        this.listeners = new ConcurrentHashMap();
        this.currentStatus = NetworkStatus.NOT_REACHABLE;
        this.networkConnected = true;
        this.publish = false;
        Context r12 = MapboxSDKCommon.INSTANCE.getContext();
        this.context = r12;
        ConnectivityManager r22 = (ConnectivityManager) r12.getSystemService("connectivity");
        this.connectivityManager = r22;
        AnonymousClass1 r32 = null;
        this.callback = null;
        if (r22 == null) goto L15;
        this.hostname = r52;
        if (AbstractC1126h.checkSelfPermission(r12, "android.permission.ACCESS_NETWORK_STATE") != 0) goto L11;
        NetworkRequest r53 = new NetworkRequest.Builder().addCapability(12).addCapability(16).build();
        Log.info("Application permission for ACCESS_NETWORK_STATE granted", "MapboxReachability");
        ConnectionChangeCallback r13 = new ConnectionChangeCallback(this);
        r22.registerNetworkCallback(r53, r13);     // Catch: RuntimeException -> L9
        this.callback = r13;     // Catch: RuntimeException -> L9
    L12:
        ReachabilityOfflineSwitchObserver r54 = new ReachabilityOfflineSwitchObserver(this, r32);
        this.offlineObserver = r54;
        OfflineSwitch.getInstance().registerObserver(r54);
        onNetworkChanged();
        return;
    L9:
        e = move-exception;
        Log.error("Failed to subscribe to network connectivity changes: " + e.getMessage(), "MapboxReachability");
        goto L12
    L11:
        Log.warning("Couldn't get application permission for ACCESS_NETWORK_STATE", "MapboxReachability");
        goto L12
    L15:
        throw new AssertionError("This Android platform doesn't have Connectivity Service");
    }

    public static /* synthetic */ void access$100(Reachability r02, boolean r12) {
        r02.setNetworkConnected(r12);
    }

    public static ReachabilityInterface createPlatformReachability(String r12) {
        return new Reachability(r12);
    }

    private synchronized void setNetworkConnected(boolean r12) {
        monitor-enter(this);
        this.networkConnected = r12;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.mapbox.common.ReachabilityInterface
    public synchronized long addListener(ReachabilityChanged r52) {
        monitor-enter(this);
        long r02 = IdGenerator.getNewId();     // Catch: Throwable -> L6
        this.listeners.put(Long.valueOf(r02), r52);     // Catch: Throwable -> L6
        r52.run(this.currentStatus);     // Catch: Throwable -> L6
        this.publish = true;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r02;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.mapbox.common.ReachabilityInterface
    public synchronized NetworkStatus currentNetworkStatus() {
        monitor-enter(this);
        NetworkStatus r02 = this.currentStatus;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r02;
    L6:
        th = move-exception;
        throw th;
    }

    public void finalize() {
        OfflineSwitch.getInstance().unregisterObserver(this.offlineObserver);
        ConnectionChangeCallback r02 = this.callback;     // Catch: Throwable -> L6
        if (r02 == null) goto L8;
        this.connectivityManager.unregisterNetworkCallback(r02);     // Catch: Throwable -> L6
    L8:
        super.finalize();     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        Log.error(th.toString(), "MapboxReachability");
    }

    @Override // com.mapbox.common.ReachabilityInterface
    public synchronized boolean isReachable() {
        monitor-enter(this);
    L16:
        th = move-exception;
        throw th;
    L5:
        boolean r42 = false;
        if (this.networkConnected == true) goto L9;
        monitor-exit(this);
        return false;
    L9:
        String r32 = this.hostname;     // Catch: Throwable -> L16
        if (r32 == null) goto L29;
        if (r32.isEmpty() == true) goto L29;
        boolean r02 = InetAddress.getByName(this.hostname).isReachable(this.timeoutInMs);     // Catch: Throwable -> L16 IllegalArgumentException -> L18 IOException -> L20
        monitor-exit(this);
        return r02;
    L20:
        e = move-exception;
        Log.warning("Network error. " + e.getMessage(), "MapboxReachability");     // Catch: Throwable -> L16
        return false;
    L18:
        e = move-exception;
        Log.warning("Bad timeout. " + e.getMessage(), "MapboxReachability");     // Catch: Throwable -> L16
        return false;
    L29:
        if (AbstractC1126h.checkSelfPermission(this.context, "android.permission.ACCESS_NETWORK_STATE") == 0) goto L45;
    L40:
        monitor-exit(this);
        return false;
    L45:
        ConnectivityManager r12 = this.connectivityManager;     // Catch: Throwable -> L16 RuntimeException -> L35
        NetworkCapabilities r13 = r12.getNetworkCapabilities(r12.getActiveNetwork());     // Catch: Throwable -> L16 RuntimeException -> L35
        if (r13 == null) goto L37;
        if (r13.hasCapability(12) == false) goto L37;
        r42 = true;
        goto L37
    L37:
        monitor-exit(this);
        return r42;
    L35:
        e = move-exception;
        Log.error("ConnectivityManager interaction failed with exception: " + e.getMessage(), "MapboxReachability");     // Catch: Throwable -> L16
        goto L40
    }

    public synchronized void onNetworkChanged() {
        monitor-enter(this);
        NetworkStatus r12 = this.currentStatus;     // Catch: Throwable -> L11
        this.currentStatus = NetworkStatus.NOT_REACHABLE;     // Catch: Throwable -> L11
        if (this.networkConnected == false) goto L30;
        if (AbstractC1126h.checkSelfPermission(this.context, "android.permission.ACCESS_NETWORK_STATE") != (-1)) goto L43;
        Log.warning("Unable to get application permission for ACCESS_NETWORK_STATE", "MapboxReachability");     // Catch: Throwable -> L11
        monitor-exit(this);
        return;
    L43:
        ConnectivityManager r22 = this.connectivityManager;     // Catch: Throwable -> L11 RuntimeException -> L25
        NetworkCapabilities r02 = r22.getNetworkCapabilities(r22.getActiveNetwork());     // Catch: Throwable -> L11 RuntimeException -> L25
        if (r02 == null) goto L30;
        if (r02.hasTransport(1) == false) goto L20;
        this.currentStatus = NetworkStatus.REACHABLE_VIA_WI_FI;     // Catch: Throwable -> L11
        goto L30
    L20:
        if (r02.hasTransport(0) == false) goto L23;
        this.currentStatus = NetworkStatus.REACHABLE_VIA_WWAN;     // Catch: Throwable -> L11
        goto L30
    L23:
        if (r02.hasTransport(3) == false) goto L30;
        this.currentStatus = NetworkStatus.REACHABLE_VIA_ETHERNET;     // Catch: Throwable -> L11
        goto L30
    L25:
        e = move-exception;
        Log.error("ConnectivityManager interaction failed with exception: " + e.getMessage(), "MapboxReachability");     // Catch: Throwable -> L11
        return;
    L30:
        if (this.publish == true) goto L32;
    L38:
        monitor-exit(this);
        return;
    L32:
        if (r12 == this.currentStatus) goto L38;
        Iterator<ReachabilityChanged> r03 = this.listeners.values().iterator();     // Catch: Throwable -> L11
    L35:
        if (r03.hasNext() == false) goto L38;
        r03.next().run(this.currentStatus);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    }

    @Override // com.mapbox.common.ReachabilityInterface
    public synchronized boolean removeListener(long r32) {
        monitor-enter(this);
        this.listeners.remove(Long.valueOf(r32));     // Catch: Throwable -> L8 Exception -> L15
        if (this.listeners.isEmpty() == false) goto L10;
        this.publish = false;     // Catch: Throwable -> L8 Exception -> L15
    L10:
        monitor-exit(this);
        return true;
    L8:
        th = move-exception;
        throw th;
    L16:
        return false;
    }
}
