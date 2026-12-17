package com.mapbox.maps.renderer;

import K5.f;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.mapbox.maps.MapboxLogger;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class RenderHandlerThread {
    private final String TAG;
    private volatile Handler handler;
    private final HandlerThread handlerThread;
    private final String handlerThreadName;

    public RenderHandlerThread(String r42) {
        l.g(r42, "mapName");
        if (f.t0(r42) == true) goto L5;
        String r02 = "MbxRender".concat(r42);
    L6:
        this.handlerThreadName = r02;
        this.handlerThread = new HandlerThread(r02, -4);
        StringBuilder r12 = new StringBuilder("Mbgl-");
        r12.append(r02);
        if (f.t0(r42) == true) goto L9;
        String r43 = "\\".concat(r42);
    L10:
        r12.append(r43);
        this.TAG = r12.toString();
        return;
    L9:
        r43 = "";
        goto L10
    L5:
        r02 = "MapboxRenderThread";
        goto L6
    }

    public static /* synthetic */ void getHandlerThread$maps_sdk_release$annotations() {
    }

    private static /* synthetic */ void getTAG$annotations() {
    }

    public final void clearRenderEventQueue() {
        Handler r02 = this.handler;
        if (r02 == null) goto L6;
        r02.removeCallbacksAndMessages(null);
        return;
    }

    public final Handler getHandler$maps_sdk_release() {
        return this.handler;
    }

    public final HandlerThread getHandlerThread$maps_sdk_release() {
        return this.handlerThread;
    }

    public final boolean isRunning$maps_sdk_release() {
        if (this.handler != null) goto L5;
    L7:
        return false;
    L5:
        if (this.handlerThread.isAlive() == false) goto L7;
        return true;
    }

    public final void post(Runnable r32) {
        l.g(r32, "task");
        postDelayed(r32, 0);
    }

    public final void postDelayed(Runnable r22, long r32) {
        l.g(r22, "task");
        Handler r02 = this.handler;
        if (r02 == null) goto L5;
        r02.sendMessageDelayed(Message.obtain(r02, r22), r32);
        return;
    L5:
        MapboxLogger.logW(this.TAG, "Thread " + this.handlerThreadName + " was not started, ignoring event");
    }

    public final void setHandler$maps_sdk_release(Handler r12) {
        this.handler = r12;
    }

    public final Handler start() {
        this.handlerThread.start();
        Handler r02 = new Handler(this.handlerThread.getLooper());
        this.handler = r02;
        return r02;
    }

    public final void stop() {
        this.handlerThread.quit();
        this.handler = null;
    }
}
