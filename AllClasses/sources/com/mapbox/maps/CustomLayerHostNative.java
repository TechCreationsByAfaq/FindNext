package com.mapbox.maps;

import com.mapbox.bindgen.CleanerService;

/* loaded from: classes.dex */
final class CustomLayerHostNative implements CustomLayerHost {
    protected long peer;

    public static class CustomLayerHostPeerCleaner implements Runnable {
        private long peer;

        public CustomLayerHostPeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            CustomLayerHostNative.cleanNativePeer(this.peer);
        }
    }

    public CustomLayerHostNative(long r22) {
        this.peer = r22;
        CleanerService.register(this, new CustomLayerHostPeerCleaner(r22));
    }

    public static native void cleanNativePeer(long r02);

    @Override // com.mapbox.maps.CustomLayerHost
    public native void contextLost();

    @Override // com.mapbox.maps.CustomLayerHost
    public native void deinitialize();

    @Override // com.mapbox.maps.CustomLayerHost
    public native void initialize();

    @Override // com.mapbox.maps.CustomLayerHost
    public native CustomLayerRenderConfiguration prerender(CustomLayerRenderParameters r12);

    @Override // com.mapbox.maps.CustomLayerHost
    public native void render(CustomLayerRenderParameters r12);

    @Override // com.mapbox.maps.CustomLayerHost
    public native void renderToTile(CanonicalTileID r12);
}
