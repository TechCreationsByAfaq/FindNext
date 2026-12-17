package com.mapbox.maps;

import com.mapbox.bindgen.CleanerService;

/* loaded from: classes.dex */
final class CameraChangedCoalescedCallbackNative implements CameraChangedCoalescedCallback {
    private long peer;

    public static class CameraChangedCoalescedCallbackPeerCleaner implements Runnable {
        private long peer;

        public CameraChangedCoalescedCallbackPeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            CameraChangedCoalescedCallbackNative.cleanNativePeer(this.peer);
        }
    }

    private CameraChangedCoalescedCallbackNative(long r22) {
        this.peer = r22;
        CleanerService.register(this, new CameraChangedCoalescedCallbackPeerCleaner(r22));
    }

    public static native void cleanNativePeer(long r02);

    @Override // com.mapbox.maps.CameraChangedCoalescedCallback
    public native void run(CameraChangedCoalesced r12);
}
