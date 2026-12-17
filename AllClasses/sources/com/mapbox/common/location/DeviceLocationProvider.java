package com.mapbox.common.location;

import android.app.PendingIntent;

/* loaded from: classes.dex */
public interface DeviceLocationProvider extends LocationProvider {

    public static final class DefaultImpls {
        public static String getName(DeviceLocationProvider r02) {
            return "mapbox-user-defined";
        }
    }

    String getName();

    void removeLocationUpdates(PendingIntent r12);

    void requestLocationUpdates(PendingIntent r12);
}
