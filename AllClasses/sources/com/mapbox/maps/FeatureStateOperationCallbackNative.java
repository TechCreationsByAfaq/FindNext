package com.mapbox.maps;

import com.mapbox.bindgen.CleanerService;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.None;

/* loaded from: classes.dex */
final class FeatureStateOperationCallbackNative implements FeatureStateOperationCallback {
    private long peer;

    public static class FeatureStateOperationCallbackPeerCleaner implements Runnable {
        private long peer;

        public FeatureStateOperationCallbackPeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            FeatureStateOperationCallbackNative.cleanNativePeer(this.peer);
        }
    }

    private FeatureStateOperationCallbackNative(long r22) {
        this.peer = r22;
        CleanerService.register(this, new FeatureStateOperationCallbackPeerCleaner(r22));
    }

    public static native void cleanNativePeer(long r02);

    @Override // com.mapbox.maps.FeatureStateOperationCallback
    public native void run(Expected<String, None> r12);
}
