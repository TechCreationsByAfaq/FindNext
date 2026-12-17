package com.mapbox.common;

/* loaded from: classes.dex */
public interface MovementMonitorInterface {
    void getMovementInfo(MovementInfoCallback r12);

    void registerObserver(MovementModeObserver r12);

    void setMovementInfo(MovementInfo r12);

    void unregisterObserver(MovementModeObserver r12);
}
