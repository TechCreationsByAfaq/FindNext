package com.mapbox.common;

import com.mapbox.bindgen.CleanerService;

/* loaded from: classes.dex */
class Log {
    protected long peer;

    public static class LogPeerCleaner implements Runnable {
        private long peer;

        public LogPeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            Log.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public Log(long r12) {
        setPeer(r12);
    }

    public static native void cleanNativePeer(long r02);

    public static native void debug(String r02, String r12);

    public static native void error(String r02, String r12);

    public static native void info(String r02, String r12);

    private void setPeer(long r32) {
        this.peer = r32;
        if (r32 != 0) goto L5;
        return;
    L5:
        CleanerService.register(this, new LogPeerCleaner(r32));
    }

    public static native void warning(String r02, String r12);
}
