package com.mapbox.maps;

import com.mapbox.bindgen.CleanerService;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.common.Cancelable;
import com.mapbox.common.TilesetDescriptor;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;

/* loaded from: classes.dex */
public final class OfflineManager {
    protected long peer;

    public static class OfflineManagerPeerCleaner implements Runnable {
        private long peer;

        public OfflineManagerPeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            OfflineManager.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public OfflineManager() {
        initialize();
    }

    public static native void cleanNativePeer(long r02);

    private native void initialize();

    private void setPeer(long r32) {
        this.peer = r32;
        if (r32 != 0) goto L5;
        return;
    L5:
        CleanerService.register(this, new OfflineManagerPeerCleaner(r32));
    }

    public native TilesetDescriptor createTilesetDescriptor(TilesetDescriptorOptions r12);

    public native void getAllStylePacks(StylePacksCallback r12);

    public native void getStylePack(String r12, StylePackCallback r22);

    public native void getStylePackMetadata(String r12, StylePackMetadataCallback r22);

    public native Cancelable loadStylePack(String r12, StylePackLoadOptions r22, StylePackCallback r32);

    public native Cancelable loadStylePack(String r12, StylePackLoadOptions r22, StylePackLoadProgressCallback r32, StylePackCallback r42);

    public native void removeStylePack(String r12);

    public native void removeStylePack(String r12, StylePackCallback r22);

    public OfflineManager(long r12) {
        setPeer(r12);
    }
}
