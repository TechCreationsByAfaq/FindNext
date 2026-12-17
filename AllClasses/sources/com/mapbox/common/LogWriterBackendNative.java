package com.mapbox.common;

import com.mapbox.bindgen.CleanerService;

/* loaded from: classes.dex */
final class LogWriterBackendNative implements LogWriterBackend {
    protected long peer;

    public static class LogWriterBackendPeerCleaner implements Runnable {
        private long peer;

        public LogWriterBackendPeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            LogWriterBackendNative.cleanNativePeer(this.peer);
        }
    }

    public LogWriterBackendNative(long r22) {
        this.peer = r22;
        CleanerService.register(this, new LogWriterBackendPeerCleaner(r22));
    }

    public static native void cleanNativePeer(long r02);

    @Override // com.mapbox.common.LogWriterBackend
    public native void writeLog(LoggingLevel r12, String r22);
}
