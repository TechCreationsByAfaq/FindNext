package com.mapbox.common;

import com.mapbox.bindgen.CleanerService;

/* loaded from: classes.dex */
final class SchedulerNative implements Scheduler {
    protected long peer;

    public static class SchedulerPeerCleaner implements Runnable {
        private long peer;

        public SchedulerPeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            SchedulerNative.cleanNativePeer(this.peer);
        }
    }

    public SchedulerNative(long r22) {
        this.peer = r22;
        CleanerService.register(this, new SchedulerPeerCleaner(r22));
    }

    public static native void cleanNativePeer(long r02);

    @Override // com.mapbox.common.Scheduler
    public native SchedulerType getType();

    @Override // com.mapbox.common.Scheduler
    public native void schedule(Task r12, TaskOptions r22);
}
