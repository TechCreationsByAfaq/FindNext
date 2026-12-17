package com.mapbox.common.location;

import com.mapbox.bindgen.CleanerService;

/* loaded from: classes.dex */
final class GetLocationCallbackNative implements GetLocationCallback {
    private long peer;

    public static class GetLocationCallbackPeerCleaner implements Runnable {
        private long peer;

        public GetLocationCallbackPeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            GetLocationCallbackNative.cleanNativePeer(this.peer);
        }
    }

    private GetLocationCallbackNative(long r22) {
        this.peer = r22;
        CleanerService.register(this, new GetLocationCallbackPeerCleaner(r22));
    }

    public static native void cleanNativePeer(long r02);

    @Override // com.mapbox.common.location.GetLocationCallback
    public native void run(Location r12);
}
