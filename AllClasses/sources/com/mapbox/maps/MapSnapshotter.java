package com.mapbox.maps;

import com.mapbox.bindgen.CleanerService;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.geojson.Point;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;

/* loaded from: classes.dex */
final class MapSnapshotter extends CameraManager {

    public static class MapSnapshotterPeerCleaner implements Runnable {
        private long peer;

        public MapSnapshotterPeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            MapSnapshotter.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public MapSnapshotter(MapSnapshotOptions r32) {
        super(0);
        initialize(r32);
    }

    public static native void cleanNativePeer(long r02);

    private native void initialize(MapSnapshotOptions r12);

    private void setPeer(long r32) {
        this.peer = r32;
        if (r32 != 0) goto L5;
        return;
    L5:
        CleanerService.register(this, new MapSnapshotterPeerCleaner(r32));
    }

    public native void cancel();

    public native Double getElevation(Point r12);

    public native Size getSize();

    public native void reduceMemoryUse();

    public native void setSize(Size r12);

    public native void start(SnapshotCompleteCallback r12);

    public MapSnapshotter(long r32) {
        super(0);
        setPeer(r32);
    }
}
