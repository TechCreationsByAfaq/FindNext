package com.mapbox.common;

/* loaded from: classes.dex */
public interface LifecycleMonitorInterface {
    void getLifecycleState(GetLifecycleStateCallback r12);

    void getMonitoringState(GetLifecycleMonitoringStateCallback r12);

    void registerObserver(LifecycleObserver r12);

    void unregisterObserver(LifecycleObserver r12);
}
