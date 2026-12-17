package com.mapbox.common;

import com.mapbox.bindgen.CleanerService;

/* loaded from: classes.dex */
public final class TelemetryUtils {
    protected long peer;

    public static class TelemetryUtilsPeerCleaner implements Runnable {
        private long peer;

        public TelemetryUtilsPeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            TelemetryUtils.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public TelemetryUtils() {
        initialize();
    }

    public static native void cleanNativePeer(long r02);

    public static native TelemetryCollectionState getClientServerEventsCollectionState();

    public static native boolean getEventsCollectionState();

    public static native String getUserID();

    private native void initialize();

    public static native void setEventsCollectionState(boolean r02, TelemetryUtilsResponseCallback r12);

    private void setPeer(long r32) {
        this.peer = r32;
        if (r32 != 0) goto L5;
        return;
    L5:
        CleanerService.register(this, new TelemetryUtilsPeerCleaner(r32));
    }

    public native void registerTelemetryCollectionStateObserver(TelemetryCollectionStateObserver r12);

    public native void unregisterTelemetryCollectionStateObserver(TelemetryCollectionStateObserver r12);

    public TelemetryUtils(long r12) {
        setPeer(r12);
    }
}
