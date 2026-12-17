package com.mapbox.common;

import com.mapbox.bindgen.CleanerService;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.Value;

/* loaded from: classes.dex */
public final class ValueConverter {
    protected long peer;

    public static class ValueConverterPeerCleaner implements Runnable {
        private long peer;

        public ValueConverterPeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            ValueConverter.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public ValueConverter(long r12) {
        setPeer(r12);
    }

    public static native void cleanNativePeer(long r02);

    public static native Expected<String, Value> fromJson(String r02);

    private void setPeer(long r32) {
        this.peer = r32;
        if (r32 != 0) goto L5;
        return;
    L5:
        CleanerService.register(this, new ValueConverterPeerCleaner(r32));
    }

    public static native String toJson(Value r02);

    public static native String toJson(Value r02, int r12);
}
