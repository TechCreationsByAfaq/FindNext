package com.mapbox.common;

import android.os.Handler;
import android.os.Looper;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
final class RunloopErrorHandler {
    public static final RunloopErrorHandler INSTANCE = null;
    public static final String TAG = "run_loop";

    static {
        INSTANCE = new RunloopErrorHandler();
    }

    private RunloopErrorHandler() {
    }

    public static /* synthetic */ void a(Throwable r02) {
        postErrorToMainLooper$lambda$0(r02);
    }

    public static final void postErrorToMainLooper(Throwable r32) {
        l.g(r32, "error");
        Log.error("Please check the following Java stacktrace for more information related to the exception: " + r32.getMessage(), TAG);
        new Handler(Looper.getMainLooper()).postAtFrontOfQueue(new a(r32, 1));
    }

    private static final void postErrorToMainLooper$lambda$0(Throwable r12) {
        l.g(r12, "$error");
        throw r12;
    }
}
