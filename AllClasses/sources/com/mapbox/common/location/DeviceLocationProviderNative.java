package com.mapbox.common.location;

import android.app.PendingIntent;
import android.os.Looper;
import com.google.android.gms.common.internal.AbstractC0871f;
import com.mapbox.bindgen.CleanerService;
import com.mapbox.common.Cancelable;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class DeviceLocationProviderNative implements DeviceLocationProvider {
    public static final Companion Companion = null;
    private long peer;

    public static final class Companion {
        public /* synthetic */ Companion(f r12) {
            this();
        }

        public final void cleanNativePeer(long r12) {
            DeviceLocationProviderNative.cleanNativePeer(r12);
        }

        private Companion() {
        }
    }

    public static final class DeviceLocationProviderPeerCleaner implements Runnable {
        private final long peer;

        public DeviceLocationProviderPeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            DeviceLocationProviderNative.Companion.cleanNativePeer(this.peer);
        }
    }

    static {
        Companion = new Companion(null);
    }

    public DeviceLocationProviderNative(long r22) {
        this.peer = r22;
        CleanerService.register(this, new DeviceLocationProviderPeerCleaner(r22));
    }

    public static final native void cleanNativePeer(long r02);

    @Override // com.mapbox.common.location.LocationProvider
    public native void addLocationObserver(LocationObserver r12);

    @Override // com.mapbox.common.location.LocationProvider
    public void addLocationObserver(LocationObserver r22, Looper r32) {
        l.g(r22, "observer");
        l.g(r32, "looper");
        throw new RuntimeException("There should be no native DeviceLocationProvider");
    }

    @Override // com.mapbox.common.location.LocationProvider
    public native Cancelable getLastLocation(GetLocationCallback r12);

    @Override // com.mapbox.common.location.DeviceLocationProvider
    public native String getName();

    public final long getPeer() {
        return this.peer;
    }

    @Override // com.mapbox.common.location.LocationProvider
    public native void removeLocationObserver(LocationObserver r12);

    @Override // com.mapbox.common.location.DeviceLocationProvider
    public void removeLocationUpdates(PendingIntent r22) {
        l.g(r22, AbstractC0871f.KEY_PENDING_INTENT);
        throw new RuntimeException("There should be no native DeviceLocationProvider");
    }

    @Override // com.mapbox.common.location.DeviceLocationProvider
    public void requestLocationUpdates(PendingIntent r22) {
        l.g(r22, AbstractC0871f.KEY_PENDING_INTENT);
        throw new RuntimeException("There should be no native DeviceLocationProvider");
    }

    public final void setPeer(long r12) {
        this.peer = r12;
    }
}
