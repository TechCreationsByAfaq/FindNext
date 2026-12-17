package com.mapbox.common;

import com.mapbox.bindgen.CleanerService;

/* loaded from: classes.dex */
public final class ConfigurationService {
    protected long peer;

    public static class ConfigurationServicePeerCleaner implements Runnable {
        private long peer;

        public ConfigurationServicePeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            ConfigurationService.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public ConfigurationService(long r12) {
        setPeer(r12);
    }

    public static native void cleanNativePeer(long r02);

    public static native ConfigurationService getOrCreate(EventsServerOptions r02);

    private void setPeer(long r32) {
        this.peer = r32;
        if (r32 != 0) goto L5;
        return;
    L5:
        CleanerService.register(this, new ConfigurationServicePeerCleaner(r32));
    }

    public native void getConfig(ConfigurationServiceGetConfigCallback r12);

    public native void registerObserver(ConfigurationServiceObserver r12);

    public native void unregisterObserver(ConfigurationServiceObserver r12);
}
