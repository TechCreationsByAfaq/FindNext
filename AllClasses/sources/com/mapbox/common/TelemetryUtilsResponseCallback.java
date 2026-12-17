package com.mapbox.common;

import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.None;

/* loaded from: classes.dex */
public interface TelemetryUtilsResponseCallback {
    void run(Expected<EventsServiceError, None> r12);
}
