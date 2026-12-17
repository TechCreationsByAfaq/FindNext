package com.mapbox.common;

import com.mapbox.bindgen.CleanerService;

/* loaded from: classes.dex */
final class TaskNative implements Task {
    private long peer;

    public static class TaskPeerCleaner implements Runnable {
        private long peer;

        public TaskPeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            TaskNative.cleanNativePeer(this.peer);
        }
    }

    private TaskNative(long r22) {
        this.peer = r22;
        CleanerService.register(this, new TaskPeerCleaner(r22));
    }

    public static native void cleanNativePeer(long r02);

    @Override // com.mapbox.common.Task
    public native void run();
}
