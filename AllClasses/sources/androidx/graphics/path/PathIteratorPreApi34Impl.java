package androidx.graphics.path;

import android.graphics.Path;
import dalvik.annotation.optimization.FastNative;

/* loaded from: classes.dex */
public final class PathIteratorPreApi34Impl {
    static {
        System.loadLibrary("androidx.graphics.path");
    }

    private final native long createInternalPathIterator(Path r12, int r22, float r32);

    private final native void destroyInternalPathIterator(long r12);

    @FastNative
    private final native boolean internalPathIteratorHasNext(long r12);

    @FastNative
    private final native int internalPathIteratorNext(long r12, float[] r32, int r42);

    @FastNative
    private final native int internalPathIteratorPeek(long r12);

    @FastNative
    private final native int internalPathIteratorRawSize(long r12);

    @FastNative
    private final native int internalPathIteratorSize(long r12);

    public final void finalize() {
        destroyInternalPathIterator(0);
    }
}
