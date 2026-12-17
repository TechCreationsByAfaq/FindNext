package com.mapbox.common;

import com.mapbox.bindgen.CleanerService;

/* loaded from: classes.dex */
public final class LifecycleMonitorFactory {
    protected long peer;

    public static class LifecycleMonitorFactoryPeerCleaner implements Runnable {
        private long peer;

        public LifecycleMonitorFactoryPeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            LifecycleMonitorFactory.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public LifecycleMonitorFactory(long r12) {
        setPeer(r12);
    }

    public static native void cleanNativePeer(long r02);

    public static native LifecycleMonitorInterface getOrCreate();

    private void setPeer(long r32) {
        this.peer = r32;
        if (r32 != 0) goto L5;
        return;
    L5:
        CleanerService.register(this, new LifecycleMonitorFactoryPeerCleaner(r32));
    }
}
