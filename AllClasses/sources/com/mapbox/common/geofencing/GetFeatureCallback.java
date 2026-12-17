package com.mapbox.common.geofencing;

import com.mapbox.bindgen.Expected;

/* loaded from: classes.dex */
public interface GetFeatureCallback {
    void run(Expected<GeofencingError, GeofenceState> r12);
}
