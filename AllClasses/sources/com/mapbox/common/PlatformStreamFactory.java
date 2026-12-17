package com.mapbox.common;

import com.mapbox.bindgen.CleanerService;

/* loaded from: classes.dex */
public class PlatformStreamFactory {
    protected long peer;

    public static class PlatformStreamFactoryPeerCleaner implements Runnable {
        private long peer;

        public PlatformStreamFactoryPeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            PlatformStreamFactory.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public PlatformStreamFactory(long r12) {
        setPeer(r12);
    }

    public static native void cleanNativePeer(long r02);

    public static native ReadStream fileReadStream(String r02);

    public static native ReadStream memoryReadStream(String r02);

    private void setPeer(long r32) {
        this.peer = r32;
        if (r32 != 0) goto L5;
        return;
    L5:
        CleanerService.register(this, new PlatformStreamFactoryPeerCleaner(r32));
    }
}
