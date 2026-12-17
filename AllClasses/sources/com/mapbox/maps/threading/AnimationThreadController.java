package com.mapbox.maps.threading;

import B5.a;
import E0.RunnableC0225z;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.mapbox.maps.MapboxLogger;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class AnimationThreadController {
    private static final String BACKGROUND_ANIMATION_THREAD_NAME = "MapboxAnimThread";
    public static final AnimationThreadController INSTANCE = null;
    private static final String TAG = "AnimThreadController";
    private static Handler backgroundAnimationHandler;
    private static HandlerThread backgroundAnimationThread;
    private static final Handler mainHandler = null;
    private static volatile boolean usingBackgroundThread;

    static {
        INSTANCE = new AnimationThreadController();
        mainHandler = new Handler(Looper.getMainLooper());
    }

    private AnimationThreadController() {
    }

    public static /* synthetic */ void a(a r02) {
        postOnMainThread$lambda$1(r02);
    }

    public static /* synthetic */ void b(a r02) {
        postOnAnimatorThread$lambda$3$lambda$2(r02);
    }

    private static final void postOnAnimatorThread$lambda$3$lambda$2(a r12) {
        l.g(r12, "$function");
        r12.invoke();
    }

    private static final void postOnMainThread$lambda$1(a r12) {
        l.g(r12, "$function");
        r12.invoke();
    }

    public final boolean getUsingBackgroundThread() {
        return usingBackgroundThread;
    }

    public final void postOnAnimatorThread(a r42) {
        l.g(r42, "function");
        if (usingBackgroundThread == false) goto L15;
        Looper r02 = Looper.myLooper();
        HandlerThread r12 = backgroundAnimationThread;
        if (r12 == null) goto L7;
        Looper r13 = r12.getLooper();
    L9:
        if (l.c(r02, r13) == false) goto L11;
        r42.invoke();
        return;
    L11:
        Handler r03 = backgroundAnimationHandler;
        if (r03 == null) goto L14;
        r03.post(new RunnableC0225z(r42, 1));
        return;
    L14:
        MapboxLogger.logW(TAG, "useBackgroundThread was called but handler is null, animator event is skipped!");
        return;
    L7:
        r13 = null;
        goto L9
    L15:
        postOnMainThread(r42);
    }

    public final void postOnMainThread(a r42) {
        l.g(r42, "function");
        if (l.c(Looper.myLooper(), Looper.getMainLooper()) == false) goto L5;
        r42.invoke();
        return;
    L5:
        mainHandler.post(new RunnableC0225z(r42, 2));
    }

    public final void useBackgroundThread() {
        if (usingBackgroundThread == false) goto L5;
        return;
    L5:
        usingBackgroundThread = true;
        HandlerThread r02 = backgroundAnimationThread;
        if (r02 == null) goto L8;
        r02.quit();
    L8:
        HandlerThread r03 = new HandlerThread(BACKGROUND_ANIMATION_THREAD_NAME);
        r03.start();
        backgroundAnimationHandler = new Handler(r03.getLooper());
        backgroundAnimationThread = r03;
    }

    public final void useMainThread() {
        if (usingBackgroundThread == false) goto L12;
        Handler r02 = backgroundAnimationHandler;
        if (r02 == null) goto L7;
        r02.removeCallbacksAndMessages(null);
    L7:
        HandlerThread r03 = backgroundAnimationThread;
        if (r03 == null) goto L10;
        r03.quit();
    L10:
        usingBackgroundThread = false;
        backgroundAnimationThread = null;
        backgroundAnimationHandler = null;
        return;
    }
}
