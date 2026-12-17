package com.mapbox.common;

import com.mapbox.bindgen.CleanerService;
import com.mapbox.bindgen.Value;
import java.util.List;

/* loaded from: classes.dex */
public class TileStore {
    protected long peer;

    public static class TileStorePeerCleaner implements Runnable {
        private long peer;

        public TileStorePeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            TileStore.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public TileStore(long r12) {
        setPeer(r12);
    }

    public static native void cleanNativePeer(long r02);

    public static native TileStore create();

    public static native TileStore create(String r02);

    private void setPeer(long r32) {
        this.peer = r32;
        if (r32 != 0) goto L5;
        return;
    L5:
        CleanerService.register(this, new TileStorePeerCleaner(r32));
    }

    public native void addObserver(TileStoreObserver r12);

    public native Cancelable applyTileRegionUpdate(String r12, TileRegionApplyUpdateOptions r22, TileRegionLoadProgressCallback r32, TileRegionCallback r42);

    public native void clearAmbientCache(AmbientCacheClearingCallback r12);

    public native void clearAmbientCache(AmbientCacheClearingCallback r12, TileStoreAmbientCacheFilterOptions r22);

    public native void computeCoveredArea(List<TilesetDescriptor> r12, TileRegionGeometryCallback r22);

    public native Cancelable estimateTileRegion(String r12, TileRegionLoadOptions r22, TileRegionEstimateOptions r32, TileRegionEstimateProgressCallback r42, TileRegionEstimateResultCallback r52);

    public native Cancelable estimateTileRegion(String r12, TileRegionLoadOptions r22, TileRegionEstimateProgressCallback r32, TileRegionEstimateResultCallback r42);

    public native void getAllTileRegions(TileRegionsCallback r12);

    public native void getTileRegion(String r12, TileRegionCallback r22);

    public native void getTileRegionGeometry(String r12, TileRegionGeometryCallback r22);

    public native void getTileRegionMetadata(String r12, TileRegionMetadataCallback r22);

    public native void getTileRegionTilesets(String r12, TileRegionTilesetsCallback r22);

    public native Cancelable importArchive(TileStoreImportOptions r12, TileStoreImportProgressCallback r22, TileStoreImportCompleteCallback r32);

    public native Cancelable loadResource(ResourceDescription r12, ResourceLoadOptions r22, ResourceLoadProgressCallback r32, ResourceLoadResultCallback r42);

    public native Cancelable loadTileRegion(String r12, TileRegionLoadOptions r22);

    public native Cancelable loadTileRegion(String r12, TileRegionLoadOptions r22, TileRegionCallback r32);

    public native Cancelable loadTileRegion(String r12, TileRegionLoadOptions r22, TileRegionLoadProgressCallback r32, TileRegionCallback r42);

    public native Cancelable prepareTileRegionUpdate(String r12, TileRegionLoadOptions r22, TileRegionLoadProgressCallback r32, TileRegionCallback r42);

    public native void removeObserver(TileStoreObserver r12);

    public native void removeTileRegion(String r12);

    public native void removeTileRegion(String r12, TileRegionCallback r22);

    public native void removeTileRegionUpdate(String r12, TileRegionCallback r22);

    public native void setOption(String r12, Value r22);

    public native void setOption(String r12, TileDataDomain r22, Value r32);

    public native void tileRegionContainsDescriptors(String r12, List<TilesetDescriptor> r22, TileRegionBooleanCallback r32);
}
