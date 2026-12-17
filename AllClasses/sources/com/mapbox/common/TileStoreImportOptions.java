package com.mapbox.common;

import com.mapbox.bindgen.CleanerService;
import com.mapbox.geojson.Point;
import java.util.List;

/* loaded from: classes.dex */
public class TileStoreImportOptions {
    protected long peer;

    public static class TileStoreImportOptionsPeerCleaner implements Runnable {
        private long peer;

        public TileStoreImportOptionsPeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            TileStoreImportOptions.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public TileStoreImportOptions(long r12) {
        setPeer(r12);
    }

    public static native void cleanNativePeer(long r02);

    public static native TileStoreImportOptions make();

    private void setPeer(long r32) {
        this.peer = r32;
        if (r32 != 0) goto L5;
        return;
    L5:
        CleanerService.register(this, new TileStoreImportOptionsPeerCleaner(r32));
    }

    public native List<Long> getArchiveFileDescriptors();

    public native TileStoreFilter getFilter();

    public native long getMaxImportChunkSize();

    public native Point getStartLocation();

    public native TileStoreImportOptions setArchiveFileDescriptors(List<Long> r12);

    public native TileStoreImportOptions setFilter(TileStoreFilter r12);

    public native TileStoreImportOptions setMaxImportChunkSize(long r12);

    public native TileStoreImportOptions startLocation(Point r12);
}
