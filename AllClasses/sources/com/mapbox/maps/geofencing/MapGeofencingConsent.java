package com.mapbox.maps.geofencing;

import com.mapbox.common.geofencing.GeofencingUtilsUserConsentResponseCallback;

/* loaded from: classes.dex */
public interface MapGeofencingConsent {
    boolean getUserConsent();

    void setUserConsent(boolean r12, GeofencingUtilsUserConsentResponseCallback r22);

    boolean shouldShowConsent();
}
