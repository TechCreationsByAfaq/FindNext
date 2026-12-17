package com.mapbox.maps;

import com.mapbox.bindgen.CleanerService;
import com.mapbox.bindgen.DataRef;
import com.mapbox.bindgen.Expected;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;

/* loaded from: classes.dex */
final class MapRecorder {
    protected long peer;

    public static class MapRecorderPeerCleaner implements Runnable {
        private long peer;

        public MapRecorderPeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            MapRecorder.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public MapRecorder(long r12) {
        setPeer(r12);
    }

    public static native void cleanNativePeer(long r02);

    public static native Expected<String, MapRecorder> createInstance(Map r02);

    private void setPeer(long r32) {
        this.peer = r32;
        if (r32 != 0) goto L5;
        return;
    L5:
        CleanerService.register(this, new MapRecorderPeerCleaner(r32));
    }

    public native String getPlaybackState();

    public native void replay(DataRef r12, MapPlayerOptions r22, PlaybackFinished r32);

    public native void startRecording(MapRecorderOptions r12);

    public native DataRef stopRecording();

    public native void togglePauseReplay();
}
