package com.mapbox.common;

/* loaded from: classes.dex */
public interface MemoryMonitorInterface {
    void getMemoryMonitorStatus(MemoryMonitorObserverConfig r12, MemoryMonitorStatusCallback r22);

    void notifySystemMemoryWarningReceived();

    void registerObserver(MemoryMonitorObserver r12);

    void registerObserverWithConfig(MemoryMonitorObserverConfig r12, MemoryMonitorObserver r22);

    void unregisterObserver(MemoryMonitorObserver r12);
}
