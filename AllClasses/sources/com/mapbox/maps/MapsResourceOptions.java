package com.mapbox.maps;

import com.mapbox.bindgen.CleanerService;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.common.TileStore;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;

/* loaded from: classes.dex */
public final class MapsResourceOptions {
    protected long peer;

    public static class MapsResourceOptionsPeerCleaner implements Runnable {
        private long peer;

        public MapsResourceOptionsPeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            MapsResourceOptions.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public MapsResourceOptions(long r12) {
        setPeer(r12);
    }

    public static native void cleanNativePeer(long r02);

    public static native void clearData(AsyncOperationResultCallback r02);

    public static native String getAssetPath();

    public static native String getBaseURL();

    public static native String getDataPath();

    public static native TileStore getTileStore();

    public static native TileStoreUsageMode getTileStoreUsageMode();

    public static native void setAssetPath(String r02);

    public static native void setBaseURL(String r02);

    public static native void setDataPath(String r02);

    private void setPeer(long r32) {
        this.peer = r32;
        if (r32 != 0) goto L5;
        return;
    L5:
        CleanerService.register(this, new MapsResourceOptionsPeerCleaner(r32));
    }

    public static native void setTileStore(TileStore r02);

    public static native void setTileStoreUsageMode(TileStoreUsageMode r02);
}
