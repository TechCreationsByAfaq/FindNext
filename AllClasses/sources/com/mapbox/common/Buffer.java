package com.mapbox.common;

import com.mapbox.bindgen.CleanerService;
import com.mapbox.bindgen.DataRef;

/* loaded from: classes.dex */
public class Buffer {
    protected long peer;

    public static class BufferPeerCleaner implements Runnable {
        private long peer;

        public BufferPeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            Buffer.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public Buffer(DataRef r12) {
        initialize(r12);
    }

    public static native void cleanNativePeer(long r02);

    private native void initialize(DataRef r12);

    private native DataRef nativeGetData();

    private void setPeer(long r32) {
        this.peer = r32;
        if (r32 != 0) goto L5;
        return;
    L5:
        CleanerService.register(this, new BufferPeerCleaner(r32));
    }

    public DataRef getData() {
        return nativeGetData();
    }

    public Buffer(long r12) {
        setPeer(r12);
    }
}
