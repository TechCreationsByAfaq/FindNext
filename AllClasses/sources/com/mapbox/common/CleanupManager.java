package com.mapbox.common;

import com.mapbox.bindgen.CleanerService;

/* loaded from: classes.dex */
public final class CleanupManager {
    protected long peer;

    public static class CleanupManagerPeerCleaner implements Runnable {
        private long peer;

        public CleanupManagerPeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            CleanupManager.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public CleanupManager(long r12) {
        setPeer(r12);
    }

    public static native void cleanNativePeer(long r02);

    public static native void cleanup();

    private void setPeer(long r32) {
        this.peer = r32;
        if (r32 != 0) goto L5;
        return;
    L5:
        CleanerService.register(this, new CleanupManagerPeerCleaner(r32));
    }
}
