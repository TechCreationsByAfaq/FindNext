package com.mapbox.common;

import com.mapbox.bindgen.CleanerService;
import com.mapbox.bindgen.Value;

/* loaded from: classes.dex */
final class EventsServiceObserverNative implements EventsServiceObserver {
    protected long peer;

    public static class EventsServiceObserverPeerCleaner implements Runnable {
        private long peer;

        public EventsServiceObserverPeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            EventsServiceObserverNative.cleanNativePeer(this.peer);
        }
    }

    public EventsServiceObserverNative(long r22) {
        this.peer = r22;
        CleanerService.register(this, new EventsServiceObserverPeerCleaner(r22));
    }

    public static native void cleanNativePeer(long r02);

    @Override // com.mapbox.common.EventsServiceObserver
    public native void didEncounterError(EventsServiceError r12, Value r22);

    @Override // com.mapbox.common.EventsServiceObserver
    public native void didSendEvents(Value r12);
}
