package com.mapbox.maps;

import com.mapbox.bindgen.CleanerService;
import java.util.List;

/* loaded from: classes.dex */
final class CustomLayerMapProjectionNative implements CustomLayerMapProjection {
    protected long peer;

    public static class CustomLayerMapProjectionPeerCleaner implements Runnable {
        private long peer;

        public CustomLayerMapProjectionPeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            CustomLayerMapProjectionNative.cleanNativePeer(this.peer);
        }
    }

    public CustomLayerMapProjectionNative(long r22) {
        this.peer = r22;
        CleanerService.register(this, new CustomLayerMapProjectionPeerCleaner(r22));
    }

    public static native void cleanNativePeer(long r02);

    @Override // com.mapbox.maps.CustomLayerMapProjection
    public native List<Double> convertMercatorModelMatrix(List<Double> r12, boolean r22);

    @Override // com.mapbox.maps.CustomLayerMapProjection
    public native List<Double> getModelMatrix();

    @Override // com.mapbox.maps.CustomLayerMapProjection
    public native List<Double> getTransitionMatrix();

    @Override // com.mapbox.maps.CustomLayerMapProjection
    public native float getTransitionPhase();
}
