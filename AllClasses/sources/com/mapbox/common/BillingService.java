package com.mapbox.common;

import com.mapbox.bindgen.CleanerService;

/* loaded from: classes.dex */
public class BillingService {
    protected long peer;

    public static class BillingServicePeerCleaner implements Runnable {
        private long peer;

        public BillingServicePeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            BillingService.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public BillingService(long r12) {
        setPeer(r12);
    }

    public static native void cleanNativePeer(long r02);

    private void setPeer(long r32) {
        this.peer = r32;
        if (r32 != 0) goto L5;
        return;
    L5:
        CleanerService.register(this, new BillingServicePeerCleaner(r32));
    }

    public native void beginBillingSession(SdkInformation r12, SessionSKUIdentifier r22, OnBillingServiceError r32, long r42);

    public native String getSessionSKUTokenIfValid(SessionSKUIdentifier r12);

    public native BillingSessionStatus getSessionStatus(SessionSKUIdentifier r12);

    public native String getUserSKUToken(UserSKUIdentifier r12);

    public native void pauseBillingSession(SessionSKUIdentifier r12);

    public native void resumeBillingSession(SessionSKUIdentifier r12, OnBillingServiceError r22);

    public native void stopBillingSession(SessionSKUIdentifier r12);

    public native void triggerMaploadBillingEvent(MaploadSKUIdentifier r12, OnBillingServiceError r22);

    public native void triggerUserBillingEvent(SdkInformation r12, UserSKUIdentifier r22, OnBillingServiceError r32);
}
