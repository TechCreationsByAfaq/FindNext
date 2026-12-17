package com.mapbox.common.location;

import com.mapbox.bindgen.Expected;

/* loaded from: classes.dex */
public interface LocationService {

    public static final class DefaultImpls {
        public static /* synthetic */ Expected getDeviceLocationProvider$default(LocationService r02, LocationProviderRequest r12, int r22, Object r32) {
            if (r32 != null) goto L9;
            if ((r22 & 1) == 0) goto L7;
            r12 = null;
        L7:
            return r02.getDeviceLocationProvider(r12);
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getDeviceLocationProvider");
        }

        public static /* synthetic */ Expected getDeviceLocationProvider$default(LocationService r02, DeviceLocationProviderType r12, LocationProviderRequest r22, boolean r32, int r42, Object r52) {
            if (r52 != null) goto L12;
            if ((r42 & 2) == 0) goto L7;
            r22 = null;
        L7:
            if ((r42 & 4) == 0) goto L10;
            r32 = true;
        L10:
            return r02.getDeviceLocationProvider(r12, r22, r32);
        L12:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getDeviceLocationProvider");
        }

        public static /* synthetic */ Expected getDeviceLocationProvider$default(LocationService r02, ExtendedLocationProviderParameters r12, LocationProviderRequest r22, int r32, Object r42) {
            if (r42 != null) goto L9;
            if ((r32 & 2) == 0) goto L7;
            r22 = null;
        L7:
            return r02.getDeviceLocationProvider(r12, r22);
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getDeviceLocationProvider");
        }
    }

    AccuracyAuthorization getAccuracyAuthorization();

    Expected<LocationError, DeviceLocationProvider> getDeviceLocationProvider(DeviceLocationProviderType r12, LocationProviderRequest r22, boolean r32);

    Expected<LocationError, DeviceLocationProvider> getDeviceLocationProvider(ExtendedLocationProviderParameters r12, LocationProviderRequest r22);

    Expected<LocationError, DeviceLocationProvider> getDeviceLocationProvider(LocationProviderRequest r12);

    PermissionStatus getPermissionStatus();

    boolean isAvailable();

    void registerObserver(LocationServiceObserver r12);

    void setUserDefinedDeviceLocationProviderFactory(DeviceLocationProviderFactory r12);

    void unregisterObserver(LocationServiceObserver r12);
}
