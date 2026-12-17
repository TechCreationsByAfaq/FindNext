package com.mapbox.maps.module;

import android.os.Bundle;

/* loaded from: classes.dex */
public interface MapTelemetry {
    void disableTelemetrySession();

    boolean getUserTelemetryRequestState();

    void onAppUserTurnstileEvent();

    void onPerformanceEvent(Bundle r12);

    void setUserTelemetryRequestState(boolean r12);
}
