package com.mapbox.common.geofencing;

import com.mapbox.bindgen.CleanerService;
import kotlin.jvm.internal.f;

/* loaded from: classes.dex */
public final class GeofencingObserverNative implements GeofencingObserver {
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
            GeofencingObserverNative.access$cleanNativePeer(r12);
        }

        private Companion() {
        }
    }

    static {
        Companion = new Companion(null);
    }

    private GeofencingObserverNative(long r32) {
        this.peer = r32;
        CleanerService.register(this, new a(10, r32));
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

    @Override // com.mapbox.common.geofencing.GeofencingObserver
    public native void onDwell(GeofencingEvent r12);

    @Override // com.mapbox.common.geofencing.GeofencingObserver
    public native void onEntry(GeofencingEvent r12);

    @Override // com.mapbox.common.geofencing.GeofencingObserver
    public native void onError(GeofencingError r12);

    @Override // com.mapbox.common.geofencing.GeofencingObserver
    public native void onExit(GeofencingEvent r12);

    @Override // com.mapbox.common.geofencing.GeofencingObserver
    public native void onUserConsentChanged(boolean r12);
}
