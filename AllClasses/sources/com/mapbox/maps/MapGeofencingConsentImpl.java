package com.mapbox.maps;

import com.mapbox.common.geofencing.GeofencingUtils;
import com.mapbox.common.geofencing.GeofencingUtilsUserConsentResponseCallback;
import com.mapbox.maps.geofencing.MapGeofencingConsent;

/* loaded from: classes.dex */
public final class MapGeofencingConsentImpl implements MapGeofencingConsent {
    public MapGeofencingConsentImpl() {
    }

    @Override // com.mapbox.maps.geofencing.MapGeofencingConsent
    public boolean getUserConsent() {
        return GeofencingUtils.Companion.getUserConsent();
    }

    @Override // com.mapbox.maps.geofencing.MapGeofencingConsent
    public void setUserConsent(boolean r22, GeofencingUtilsUserConsentResponseCallback r32) {
        kotlin.jvm.internal.l.g(r32, "callback");
        GeofencingUtils.Companion.setUserConsent(r22, r32);
    }

    @Override // com.mapbox.maps.geofencing.MapGeofencingConsent
    public boolean shouldShowConsent() {
        GeofencingUtils.Companion r02 = GeofencingUtils.Companion;
        if (r02.getUserConsent() == true) goto L5;
    L8:
        return true;
    L5:
        if (r02.isActive() == true) goto L8;
        return false;
    }
}
