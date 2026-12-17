package com.mapbox.maps.renderer.gl;

import B3.AbstractC0083h;
import android.opengl.GLES20;
import android.opengl.GLES30;
import android.os.Build;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.IntBuffer;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class PixelReader {
    private static final Companion Companion = null;

    @Deprecated
    private static final int channelNum = 4;
    private ByteBuffer buffer;
    private final int bufferSize;
    private final int height;
    private final int[] idsPbo;
    private final boolean legacyMode;
    private final boolean supportsPbo;
    private final int width;

    public static final class Companion {
        public /* synthetic */ Companion(f r12) {
            this();
        }

        private Companion() {
        }
    }

    static {
        Companion = new Companion(null);
    }

    public PixelReader(int r32, int r42, boolean r52) {
        this.width = r32;
        this.height = r42;
        this.legacyMode = r52;
        if (r52 == false) goto L6;
    L4:
        boolean r53 = false;
    L8:
        this.supportsPbo = r53;
        int r33 = (r32 * r42) * 4;
        this.bufferSize = r33;
        this.buffer = ByteBuffer.allocateDirect(r33).order(ByteOrder.nativeOrder());
        int[] r43 = {0};
        this.idsPbo = r43;
        if (r53 == false) goto L12;
        GLES20.glGenBuffers(r43.length, r43, 0);
        GLES20.glBindBuffer(35051, r43[0]);
        GLES20.glBufferData(35051, r33, null, 35041);
        GLES20.glBindBuffer(35051, 0);
        return;
    L12:
        return;
    L6:
        if (Build.VERSION.SDK_INT < 24) goto L4;
        r53 = true;
        goto L8
    }

    private final void readPixelsWithPBO() {
        GLES30.glReadBuffer(1028);
        GLES20.glBindBuffer(35051, this.idsPbo[0]);
        AbstractC0083h.r(this.width, this.height);
        Buffer r02 = GLES30.glMapBufferRange(35051, 0, this.bufferSize, 1);
        if (r02 == null) goto L5;
        this.buffer = ((ByteBuffer) r02).order(ByteOrder.nativeOrder());
        GLES30.glUnmapBuffer(35051);
    L5:
        GLES20.glBindBuffer(35051, 0);
    }

    public final int getHeight() {
        return this.height;
    }

    public final boolean getLegacyMode() {
        return this.legacyMode;
    }

    public final int getWidth() {
        return this.width;
    }

    public final ByteBuffer readPixels() {
        this.buffer.rewind();
        if (this.supportsPbo == false) goto L5;
        readPixelsWithPBO();
    L6:
        ByteBuffer r02 = this.buffer;
        l.f(r02, "buffer");
        return r02;
    L5:
        GLES20.glReadPixels(0, 0, this.width, this.height, 6408, 5121, this.buffer);
        goto L6
    }

    public final void release() {
        if (this.supportsPbo == false) goto L6;
        int[] r02 = this.idsPbo;
        GLES20.glDeleteBuffers(r02.length, IntBuffer.wrap(r02));
        return;
    }
}
