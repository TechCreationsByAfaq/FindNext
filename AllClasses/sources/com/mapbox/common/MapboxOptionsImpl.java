package com.mapbox.common;

import com.mapbox.bindgen.CleanerService;

/* loaded from: classes.dex */
public final class MapboxOptionsImpl {
    protected long peer;

    public static class MapboxOptionsImplPeerCleaner implements Runnable {
        private long peer;

        public MapboxOptionsImplPeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            MapboxOptionsImpl.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public MapboxOptionsImpl(long r12) {
        setPeer(r12);
    }

    public static native void cleanNativePeer(long r02);

    public static native String getAccessToken();

    public static native String getTokenForService(String r02);

    public static native boolean getUseStaging(String r02);

    public static native void setAccessToken(String r02);

    private void setPeer(long r32) {
        this.peer = r32;
        if (r32 != 0) goto L5;
        return;
    L5:
        CleanerService.register(this, new MapboxOptionsImplPeerCleaner(r32));
    }

    public static native void setStagingAccessToken(String r02);

    public static native void setTokenForService(String r02, String r12);

    public static native void setUseStaging(String r02, boolean r12);
}
