package com.mapbox.common.location;

import com.mapbox.bindgen.CleanerService;
import com.mapbox.bindgen.Expected;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class LocationServiceNative implements LocationService {
    public static final Companion Companion = null;
    private long peer;

    public static final class Companion {
        public /* synthetic */ Companion(f r12) {
            this();
        }

        public final void cleanNativePeer(long r12) {
            LocationServiceNative.cleanNativePeer(r12);
        }

        private Companion() {
        }
    }

    public static final class LocationServicePeerCleaner implements Runnable {
        private final long peer;

        public LocationServicePeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            LocationServiceNative.Companion.cleanNativePeer(this.peer);
        }
    }

    static {
        Companion = new Companion(null);
    }

    public LocationServiceNative(long r22) {
        this.peer = r22;
        CleanerService.register(this, new LocationServicePeerCleaner(r22));
    }

    public static final native void cleanNativePeer(long r02);

    @Override // com.mapbox.common.location.LocationService
    public native AccuracyAuthorization getAccuracyAuthorization();

    @Override // com.mapbox.common.location.LocationService
    public Expected<LocationError, DeviceLocationProvider> getDeviceLocationProvider(DeviceLocationProviderType r12, LocationProviderRequest r22, boolean r32) {
        l.g(r12, "type");
        throw new RuntimeException("There should be no native LocationService");
    }

    @Override // com.mapbox.common.location.LocationService
    public native Expected<LocationError, DeviceLocationProvider> getDeviceLocationProvider(LocationProviderRequest r12);

    public final long getPeer() {
        return this.peer;
    }

    @Override // com.mapbox.common.location.LocationService
    public native PermissionStatus getPermissionStatus();

    @Override // com.mapbox.common.location.LocationService
    public native boolean isAvailable();

    @Override // com.mapbox.common.location.LocationService
    public native void registerObserver(LocationServiceObserver r12);

    public final void setPeer(long r12) {
        this.peer = r12;
    }

    @Override // com.mapbox.common.location.LocationService
    public native void setUserDefinedDeviceLocationProviderFactory(DeviceLocationProviderFactory r12);

    @Override // com.mapbox.common.location.LocationService
    public native void unregisterObserver(LocationServiceObserver r12);

    @Override // com.mapbox.common.location.LocationService
    public Expected<LocationError, DeviceLocationProvider> getDeviceLocationProvider(ExtendedLocationProviderParameters r12, LocationProviderRequest r22) {
        l.g(r12, "extendedParameters");
        throw new RuntimeException("There should be no native LocationService");
    }
}
