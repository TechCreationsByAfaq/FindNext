package com.mapbox.bindgen;

import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public class DataRef {
    private ByteBuffer buffer;
    private long peer;

    public static class DataRefPeerCleaner implements Runnable {
        private long peer;

        public DataRefPeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            DataRef.cleanNativePeer(this.peer);
        }
    }

    public DataRef(ByteBuffer r22) {
        if (r22.isDirect() == false) goto L7;
        this.buffer = r22;
        return;
    L7:
        throw new IllegalArgumentException("Buffer must be an instance of class java.nio.DirectByteBuffer(created by ByteBuffer#allocateDirect() or JNI#NewDirectByteBuffer()).");
    }

    public static DataRef allocateNative(int r12) {
        if (r12 < 0) goto L6;
        return allocateNativeMemory(r12);
    L6:
        throw new IllegalArgumentException("Buffer size must be a non-negative integer");
    }

    public static native DataRef allocateNativeMemory(int r02);

    public static native void cleanNativePeer(long r02);

    private void setPeer(long r32) {
        this.peer = r32;
        CleanerService.register(this.buffer, new DataRefPeerCleaner(r32));
    }

    public ByteBuffer getBuffer() {
        return this.buffer.duplicate();
    }

    private DataRef(long r12, ByteBuffer r32) {
        this.buffer = r32;
        setPeer(r12);
    }
}
