package com.mapbox.common.geofencing;

/* loaded from: classes.dex */
public interface GeofencingObserver {
    void onDwell(GeofencingEvent r12);

    void onEntry(GeofencingEvent r12);

    void onError(GeofencingError r12);

    void onExit(GeofencingEvent r12);

    void onUserConsentChanged(boolean r12);
}
