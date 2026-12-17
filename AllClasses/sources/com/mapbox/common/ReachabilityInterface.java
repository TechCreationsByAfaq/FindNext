package com.mapbox.common;

/* loaded from: classes.dex */
public interface ReachabilityInterface {
    long addListener(ReachabilityChanged r12);

    NetworkStatus currentNetworkStatus();

    boolean isReachable();

    boolean removeListener(long r12);
}
