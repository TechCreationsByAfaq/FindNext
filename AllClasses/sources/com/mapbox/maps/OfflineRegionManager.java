package com.mapbox.maps;

import com.mapbox.bindgen.CleanerService;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;

@Deprecated
/* loaded from: classes.dex */
public final class OfflineRegionManager {
    protected long peer;

    public static class OfflineRegionManagerPeerCleaner implements Runnable {
        private long peer;

        public OfflineRegionManagerPeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            OfflineRegionManager.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public OfflineRegionManager() {
        initialize();
    }

    public static native void cleanNativePeer(long r02);

    private native void initialize();

    private void setPeer(long r32) {
        this.peer = r32;
        if (r32 != 0) goto L5;
        return;
    L5:
        CleanerService.register(this, new OfflineRegionManagerPeerCleaner(r32));
    }

    public native void createOfflineRegion(OfflineRegionGeometryDefinition r12, OfflineRegionCreateCallback r22);

    public native void createOfflineRegion(OfflineRegionTilePyramidDefinition r12, OfflineRegionCreateCallback r22);

    public native void getOfflineRegions(OfflineRegionCallback r12);

    public native void mergeOfflineDatabase(String r12, OfflineDatabaseMergeCallback r22);

    public native void setOfflineMapboxTileCountLimit(long r12);

    public OfflineRegionManager(long r12) {
        setPeer(r12);
    }
}
