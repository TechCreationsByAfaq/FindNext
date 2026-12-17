package com.mapbox.common;

import com.mapbox.bindgen.CleanerService;

/* loaded from: classes.dex */
public class TileStoreFilter {
    protected long peer;

    public static class TileStoreFilterPeerCleaner implements Runnable {
        private long peer;

        public TileStoreFilterPeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            TileStoreFilter.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public TileStoreFilter(long r12) {
        setPeer(r12);
    }

    public static native void cleanNativePeer(long r02);

    public static native TileStoreFilter make();

    private void setPeer(long r32) {
        this.peer = r32;
        if (r32 != 0) goto L5;
        return;
    L5:
        CleanerService.register(this, new TileStoreFilterPeerCleaner(r32));
    }

    public native TileStoreFilter byDomain(TileDataDomain r12);

    public native TileStoreFilter byStylePack(String r12);

    public native TileStoreFilter byTileDataset(String r12);

    public native TileStoreFilter byTileRegion(String r12);

    public native TileStoreFilter byTileVersion(String r12);

    public native TileStoreFilter excludeResources();

    public native TileStoreFilter excludeTiles();
}
