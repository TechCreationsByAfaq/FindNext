package com.mapbox.common;

import com.mapbox.bindgen.CleanerService;

/* loaded from: classes.dex */
public final class LogConfiguration {
    protected long peer;

    public static class LogConfigurationPeerCleaner implements Runnable {
        private long peer;

        public LogConfigurationPeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            LogConfiguration.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public LogConfiguration(long r12) {
        setPeer(r12);
    }

    public static native void cleanNativePeer(long r02);

    public static native LoggingLevel getLoggingLevel();

    public static native LoggingLevel getLoggingLevel(String r02);

    public static native void registerLogWriterBackend(LogWriterBackend r02);

    public static native void resetLoggingLevel(String r02);

    public static native void setLoggingLevel(LoggingLevel r02);

    public static native void setLoggingLevel(String r02, LoggingLevel r12);

    private void setPeer(long r32) {
        this.peer = r32;
        if (r32 != 0) goto L5;
        return;
    L5:
        CleanerService.register(this, new LogConfigurationPeerCleaner(r32));
    }
}
