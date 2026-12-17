package com.mapbox.maps.renderer;

import B3.RunnableC0079d;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import com.mapbox.maps.MapboxLogger;
import d4.AbstractC0984a;
import java.util.Arrays;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class FpsManager {
    public static final Companion Companion = null;
    private static final boolean LOG_STATISTICS = false;
    private static final long ONE_MILLISECOND_NS = 0;
    private static final long ONE_SECOND_NS = 0;
    private static final int SCREEN_METRICS_NOT_DEFINED = -1;
    private static final int USER_DEFINED_REFRESH_RATE_NOT_SET = -1;
    public static final int VSYNC_COUNT_TILL_IDLE = 3;
    private static final Object fpsManagerToken = null;
    private final String TAG;
    private int choreographerSkips;
    private int choreographerTicks;
    private OnFpsChangedListener fpsChangedListener;
    private long frameRenderTimeAccumulatedNs;
    private final Handler handler;
    private final Runnable onRenderingPausedRunnable;
    private long preRenderTimeNs;
    private int previousDrawnFrameIndex;
    private long previousFrameTimeNs;
    private long screenRefreshPeriodNs;
    private int screenRefreshRate;
    private int skippedNow;
    private int userRefreshRate;
    private Double userToScreenRefreshRateRatio;

    public static final class Companion {
        public /* synthetic */ Companion(f r12) {
            this();
        }

        private Companion() {
        }
    }

    static {
        Companion = new Companion(null);
        fpsManagerToken = new Object();
        ONE_SECOND_NS = (long) Math.pow(10.0d, 9.0d);
        ONE_MILLISECOND_NS = (long) Math.pow(10.0d, 6.0d);
    }

    public FpsManager(Handler r32, String r42) {
        l.g(r32, "handler");
        l.g(r42, "mapName");
        this.handler = r32;
        this.userRefreshRate = -1;
        this.screenRefreshRate = -1;
        this.screenRefreshPeriodNs = -1;
        this.previousFrameTimeNs = -1;
        this.preRenderTimeNs = -1;
        StringBuilder r33 = new StringBuilder("Mbgl-FpsManager");
        if (K5.f.t0(r42) == true) goto L5;
        String r43 = "\\".concat(r42);
    L6:
        r33.append(r43);
        this.TAG = r33.toString();
        this.onRenderingPausedRunnable = new RunnableC0079d(this, 19);
        return;
    L5:
        r43 = "";
        goto L6
    }

    public static /* synthetic */ void a(FpsManager r02) {
        onRenderingPausedRunnable$lambda$1(r02);
    }

    private final void calculateFpsAndReset() {
        int r22 = this.choreographerTicks;
        if (r22 != 0) goto L5;
        return;
    L5:
        OnFpsChangedListener r32 = this.fpsChangedListener;
        if (r32 == null) goto L11;
        double r6 = (1.0d - (this.choreographerSkips / r22)) * this.screenRefreshRate;
        r32.onFpsChanged(r6);
        if (this.choreographerTicks != this.choreographerSkips) goto L10;
        MapboxLogger.logI(this.TAG, "VSYNC based FPS is " + r6 + ", missed " + this.choreographerSkips + " out of " + this.choreographerTicks + " VSYNC pulses");
        goto L11
    L10:
        double r9 = this.frameRenderTimeAccumulatedNs / (r2 - r3);
        MapboxLogger.logI(this.TAG, "VSYNC based FPS is " + r6 + ", average core rendering time is " + (r9 / ONE_MILLISECOND_NS) + " ms (or " + String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf((this.screenRefreshPeriodNs / r9) * this.screenRefreshRate)}, 1)) + " FPS), missed " + this.choreographerSkips + " out of " + this.choreographerTicks + " VSYNC pulses");
    L11:
        this.previousDrawnFrameIndex = 0;
        this.frameRenderTimeAccumulatedNs = 0;
        this.choreographerTicks = 0;
        this.choreographerSkips = 0;
    }

    private static /* synthetic */ void getTAG$annotations() {
    }

    private final void onRenderingPaused() {
        this.handler.removeCallbacksAndMessages(fpsManagerToken);
        calculateFpsAndReset();
        this.previousFrameTimeNs = -1;
    }

    private static final void onRenderingPausedRunnable$lambda$1(FpsManager r12) {
        l.g(r12, "this$0");
        r12.onRenderingPaused();
    }

    private final boolean performPacing(double r32) {
        int r33 = (int) (this.choreographerTicks * r32);
        if (r33 <= this.previousDrawnFrameIndex) goto L6;
        this.previousDrawnFrameIndex = r33;
        return true;
    L6:
        this.choreographerSkips++;
        return false;
    }

    public static /* synthetic */ boolean preRender$default(FpsManager r02, long r12, boolean r32, int r42, Object r52) {
        if ((r42 & 2) == 0) goto L6;
        r32 = false;
    L6:
        return r02.preRender(r12, r32);
    }

    private final void updateFrameStats(long r11) {
        this.preRenderTimeNs = System.nanoTime();
        this.skippedNow = 0;
        long r02 = this.previousFrameTimeNs;
        if (r02 == (-1)) goto L7;
        long r22 = r11 - r02;
        long r42 = this.screenRefreshPeriodNs;
        long r6 = ONE_MILLISECOND_NS;
        if (r22 <= (r42 + r6)) goto L7;
        int r03 = (int) ((r11 - r02) / (r42 + r6));
        this.skippedNow = r03;
        this.choreographerSkips += r03;
    L7:
        this.previousFrameTimeNs = r11;
        this.choreographerTicks = (this.skippedNow + 1) + this.choreographerTicks;
    }

    private final void updateUserToScreenRefreshRatio() {
        int r02 = this.userRefreshRate;
        if (r02 == (-1)) goto L9;
        int r22 = this.screenRefreshRate;
        if (r22 == (-1)) goto L9;
        this.userToScreenRefreshRateRatio = Double.valueOf(AbstractC0984a.u(r02 / r22, 0.0d, 1.0d));
        MapboxLogger.logI(this.TAG, "User defined ratio is " + this.userToScreenRefreshRateRatio);
        calculateFpsAndReset();
        return;
    L9:
        MapboxLogger.logI(this.TAG, "userToScreenRefreshRateRatio is not set (userRefreshRate=" + this.userRefreshRate + ", screenRefreshRate=" + this.screenRefreshRate + ')');
    }

    public final void destroy() {
        this.handler.removeCallbacksAndMessages(fpsManagerToken);
        this.fpsChangedListener = null;
    }

    public final OnFpsChangedListener getFpsChangedListener$maps_sdk_release() {
        return this.fpsChangedListener;
    }

    public final int getSkippedNow() {
        return this.skippedNow;
    }

    public final void onSurfaceDestroyed() {
        onRenderingPaused();
    }

    public final void postRender() {
        this.frameRenderTimeAccumulatedNs += System.nanoTime() - this.preRenderTimeNs;
        if (this.choreographerTicks < this.screenRefreshRate) goto L5;
        calculateFpsAndReset();
    L9:
        this.preRenderTimeNs = -1;
        return;
    L5:
        Handler r02 = this.handler;
        Runnable r12 = this.onRenderingPausedRunnable;
        Object r22 = fpsManagerToken;
        long r52 = (this.screenRefreshPeriodNs / ONE_MILLISECOND_NS) * 3;
        if (Build.VERSION.SDK_INT < 28) goto L8;
        n1.f.c(r02, r12, r22, r52);
        goto L9
    L8:
        Message r13 = Message.obtain(r02, r12);
        r13.obj = r22;
        r02.sendMessageDelayed(r13, r52);
        goto L9
    }

    public final boolean preRender(long r32, boolean r52) {
        if (this.userToScreenRefreshRateRatio == null) goto L5;
    L8:
        this.handler.removeCallbacksAndMessages(fpsManagerToken);
        updateFrameStats(r32);
        Double r33 = this.userToScreenRefreshRateRatio;
        if (r33 != null) goto L11;
        return true;
    L11:
        return performPacing(r33.doubleValue());
    L5:
        if (this.fpsChangedListener != null) goto L8;
        if (r52 == true) goto L8;
        return true;
    }

    public final void setFpsChangedListener$maps_sdk_release(OnFpsChangedListener r12) {
        this.fpsChangedListener = r12;
    }

    public final void setScreenRefreshRate(int r52) {
        if (this.screenRefreshRate != r52) goto L5;
        return;
    L5:
        this.screenRefreshRate = r52;
        this.screenRefreshPeriodNs = ONE_SECOND_NS / r52;
        updateUserToScreenRefreshRatio();
    }

    public final void setUserRefreshRate(int r32) {
        if (this.userRefreshRate == r32) goto L6;
        this.userRefreshRate = r32;
        MapboxLogger.logI(this.TAG, "User set max FPS to " + this.userRefreshRate);
        updateUserToScreenRefreshRatio();
        return;
    }
}
