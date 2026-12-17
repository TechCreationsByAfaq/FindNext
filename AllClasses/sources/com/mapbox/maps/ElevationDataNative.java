package com.mapbox.maps;

import com.mapbox.bindgen.CleanerService;
import com.mapbox.geojson.Point;

/* loaded from: classes.dex */
final class ElevationDataNative implements ElevationData {
    protected long peer;

    public static class ElevationDataPeerCleaner implements Runnable {
        private long peer;

        public ElevationDataPeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            ElevationDataNative.cleanNativePeer(this.peer);
        }
    }

    public ElevationDataNative(long r22) {
        this.peer = r22;
        CleanerService.register(this, new ElevationDataPeerCleaner(r22));
    }

    public static native void cleanNativePeer(long r02);

    @Override // com.mapbox.maps.ElevationData
    public native Double getElevation(Point r12);

    @Override // com.mapbox.maps.ElevationData
    public native double getTerrainExaggeration();
}
