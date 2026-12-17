package com.mapbox.maps;

import com.mapbox.bindgen.CleanerService;

/* loaded from: classes.dex */
final class InteractionHandlerNative implements InteractionHandler {
    protected long peer;

    public static class InteractionHandlerPeerCleaner implements Runnable {
        private long peer;

        public InteractionHandlerPeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            InteractionHandlerNative.cleanNativePeer(this.peer);
        }
    }

    public InteractionHandlerNative(long r22) {
        this.peer = r22;
        CleanerService.register(this, new InteractionHandlerPeerCleaner(r22));
    }

    public static native void cleanNativePeer(long r02);

    @Override // com.mapbox.maps.InteractionHandler
    public native boolean handleBegin(QueriedFeature r12, InteractionContext r22);

    @Override // com.mapbox.maps.InteractionHandler
    public native void handleChange(InteractionContext r12);

    @Override // com.mapbox.maps.InteractionHandler
    public native void handleEnd(InteractionContext r12);
}
