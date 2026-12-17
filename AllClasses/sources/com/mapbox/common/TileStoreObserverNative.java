package com.mapbox.common;

import com.mapbox.bindgen.CleanerService;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.Value;
import com.mapbox.geojson.Geometry;

/* loaded from: classes.dex */
final class TileStoreObserverNative implements TileStoreObserver {
    protected long peer;

    public static class TileStoreObserverPeerCleaner implements Runnable {
        private long peer;

        public TileStoreObserverPeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            TileStoreObserverNative.cleanNativePeer(this.peer);
        }
    }

    public TileStoreObserverNative(long r22) {
        this.peer = r22;
        CleanerService.register(this, new TileStoreObserverPeerCleaner(r22));
    }

    public static native void cleanNativePeer(long r02);

    @Override // com.mapbox.common.TileStoreObserver
    public native void onRegionGeometryChanged(String r12, Geometry r22);

    @Override // com.mapbox.common.TileStoreObserver
    public native void onRegionLoadFinished(String r12, Expected<TileRegionError, TileRegion> r22);

    @Override // com.mapbox.common.TileStoreObserver
    public native void onRegionLoadProgress(String r12, TileRegionLoadProgress r22);

    @Override // com.mapbox.common.TileStoreObserver
    public native void onRegionMetadataChanged(String r12, Value r22);

    @Override // com.mapbox.common.TileStoreObserver
    public native void onRegionRemoved(String r12);
}
