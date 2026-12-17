package com.mapbox.common;

/* loaded from: classes.dex */
public interface BatteryMonitorObserver {
    void onBatteryChargingStatusChanged(boolean r12);

    void onBatteryStatusError(String r12);
}
