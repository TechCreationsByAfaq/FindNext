package com.mapbox.common;

import com.mapbox.bindgen.CleanerService;

/* loaded from: classes.dex */
final class OnBillingServiceErrorNative implements OnBillingServiceError {
    private long peer;

    public static class OnBillingServiceErrorPeerCleaner implements Runnable {
        private long peer;

        public OnBillingServiceErrorPeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            OnBillingServiceErrorNative.cleanNativePeer(this.peer);
        }
    }

    private OnBillingServiceErrorNative(long r22) {
        this.peer = r22;
        CleanerService.register(this, new OnBillingServiceErrorPeerCleaner(r22));
    }

    public static native void cleanNativePeer(long r02);

    @Override // com.mapbox.common.OnBillingServiceError
    public native void run(BillingServiceError r12);
}
