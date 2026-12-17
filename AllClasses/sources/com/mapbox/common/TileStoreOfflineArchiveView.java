package com.mapbox.common;

import com.mapbox.bindgen.CleanerService;
import com.mapbox.bindgen.Expected;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes.dex */
public class TileStoreOfflineArchiveView {
    protected long peer;

    public static class TileStoreOfflineArchiveViewPeerCleaner implements Runnable {
        private long peer;

        public TileStoreOfflineArchiveViewPeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            TileStoreOfflineArchiveView.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public TileStoreOfflineArchiveView(long r12) {
        setPeer(r12);
    }

    public static native void cleanNativePeer(long r02);

    public static native Expected<TileStoreImportError, TileStoreOfflineArchiveView> make(List<Long> r02);

    private void setPeer(long r32) {
        this.peer = r32;
        if (r32 != 0) goto L5;
        return;
    L5:
        CleanerService.register(this, new TileStoreOfflineArchiveViewPeerCleaner(r32));
    }

    public native HashMap<String, TileRegion> getRegions();

    public native long getRequiredResourceBytes();

    public native long getRequiredResourceCount();

    public native List<String> getStylePackURIs();
}
