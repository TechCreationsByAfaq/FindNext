package com.mapbox.common.geofencing;

import com.mapbox.bindgen.CleanerService;
import com.mapbox.geojson.Feature;
import kotlin.jvm.internal.f;

/* loaded from: classes.dex */
public final class GeofencingServiceNative implements GeofencingService {
    public static final Companion Companion = null;
    private long peer;

    public static final class Companion {
        public /* synthetic */ Companion(f r12) {
            this();
        }

        public static final /* synthetic */ void access$cleanNativePeer(Companion r02, long r12) {
            r02.cleanNativePeer(r12);
        }

        private final void cleanNativePeer(long r12) {
            GeofencingServiceNative.access$cleanNativePeer(r12);
        }

        private Companion() {
        }
    }

    static {
        Companion = new Companion(null);
    }

    private GeofencingServiceNative(long r32) {
        this.peer = r32;
        CleanerService.register(this, new a(11, r32));
    }

    private static final void _init_$lambda$0(long r12) {
        Companion.access$cleanNativePeer(Companion, r12);
    }

    public static /* synthetic */ void a(long r02) {
        _init_$lambda$0(r02);
    }

    public static final /* synthetic */ void access$cleanNativePeer(long r02) {
        cleanNativePeer(r02);
    }

    private static final native void cleanNativePeer(long r02);

    @Override // com.mapbox.common.geofencing.GeofencingService
    public native void addFeature(Feature r12, AddFeatureCallback r22);

    @Override // com.mapbox.common.geofencing.GeofencingService
    public native void addObserver(GeofencingObserver r12, AddObserverCallback r22);

    @Override // com.mapbox.common.geofencing.GeofencingService
    public native void clearFeatures(ClearFeaturesCallback r12);

    @Override // com.mapbox.common.geofencing.GeofencingService
    public native void configure(GeofencingOptions r12, ConfigureCallback r22);

    @Override // com.mapbox.common.geofencing.GeofencingService
    public native void getFeature(String r12, GetFeatureCallback r22);

    @Override // com.mapbox.common.geofencing.GeofencingService
    public native void getOptions(GetOptionsCallback r12);

    @Override // com.mapbox.common.geofencing.GeofencingService
    public native void removeFeature(String r12, RemoveFeatureCallback r22);

    @Override // com.mapbox.common.geofencing.GeofencingService
    public native void removeObserver(GeofencingObserver r12, RemoveObserverCallback r22);
}
