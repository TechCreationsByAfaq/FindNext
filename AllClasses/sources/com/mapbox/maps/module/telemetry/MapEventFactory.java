package com.mapbox.maps.module.telemetry;

import android.os.Bundle;
import com.mapbox.common.TelemetrySystemUtils;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class MapEventFactory {
    public static final MapEventFactory INSTANCE = null;

    static {
        INSTANCE = new MapEventFactory();
    }

    private MapEventFactory() {
    }

    public final MapLoadEvent buildMapLoadEvent(PhoneState r32) {
        l.g(r32, "phoneState");
        return new MapLoadEvent(TelemetrySystemUtils.obtainUniversalUniqueIdentifier(), r32);
    }

    public final PerformanceEvent buildPerformanceEvent(PhoneState r22, String r32, Bundle r42) {
        l.g(r22, "phoneState");
        l.g(r32, "sessionId");
        l.g(r42, "data");
        return new PerformanceEvent(r22, r32, r42);
    }
}
