package com.mapbox.common;

/* loaded from: classes.dex */
public interface BatteryMonitorInterface {
    void getBatteryChargingStatus(BatteryChargingStatusCallback r12);

    void registerObserver(BatteryMonitorObserver r12);

    void unregisterObserver(BatteryMonitorObserver r12);
}
