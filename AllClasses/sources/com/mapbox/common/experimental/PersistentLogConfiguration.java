package com.mapbox.common.experimental;

import com.mapbox.bindgen.CleanerService;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.common.LoggingLevel;
import com.mapbox.common.MapboxSDKCommonInitializerImpl;

/* loaded from: classes.dex */
public final class PersistentLogConfiguration {
    protected long peer;

    public static class PersistentLogConfigurationPeerCleaner implements Runnable {
        private long peer;

        public PersistentLogConfigurationPeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            PersistentLogConfiguration.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public PersistentLogConfiguration(long r12) {
        setPeer(r12);
    }

    public static native void cleanNativePeer(long r02);

    public static native boolean getFileAllowHeader();

    public static native Long getFileFlushBufferSize();

    public static native LoggingLevel getFileFlushImmediateFromLogLevel();

    public static native Long getFileFlushLines();

    public static native Long getFileFlushSeconds();

    public static native LoggingLevel getFileLoggingLevel();

    public static native LoggingLevel getFileLoggingLevelForCategory(String r02);

    public static native long getFileMaxSize();

    public static native String getFilePath();

    public static native boolean getFilePerCategory();

    public static native long getFileRotateCount();

    public static native void resetFileLoggingLevelForCategory(String r02);

    public static native void setFileAllowHeader(boolean r02);

    public static native void setFileFlushConfig(Long r02, Long r12, Long r22, LoggingLevel r32);

    public static native void setFileLoggingLevel(LoggingLevel r02);

    public static native void setFileLoggingLevelForCategory(String r02, LoggingLevel r12);

    public static native void setFileMaxSize(long r02);

    public static native void setFilePath(String r02);

    public static native void setFilePerCategory(boolean r02);

    public static native void setFileRotateCount(long r02);

    private void setPeer(long r32) {
        this.peer = r32;
        if (r32 != 0) goto L5;
        return;
    L5:
        CleanerService.register(this, new PersistentLogConfigurationPeerCleaner(r32));
    }
}
