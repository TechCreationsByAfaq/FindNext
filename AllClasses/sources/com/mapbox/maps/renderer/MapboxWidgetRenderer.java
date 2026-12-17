package com.mapbox.maps.renderer;

import K5.f;
import android.opengl.EGLContext;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.renderer.egl.EGLCore;
import com.mapbox.maps.renderer.widget.Widget;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class MapboxWidgetRenderer {
    private final String TAG;
    private final int antialiasingSampleCount;
    private boolean eglContextCreated;
    private EGLCore eglCore;
    private EGLSurface eglSurface;
    private final int[] framebuffers;
    private int height;
    private final String mapName;
    private boolean sizeChanged;
    private final int[] textures;
    private final CopyOnWriteArraySet<Widget> widgets;
    private int width;

    public MapboxWidgetRenderer(int r22, String r32) {
        l.g(r32, "mapName");
        this.antialiasingSampleCount = r22;
        this.mapName = r32;
        this.textures = new int[]{0};
        this.framebuffers = new int[]{0};
        this.widgets = new CopyOnWriteArraySet();
        StringBuilder r23 = new StringBuilder("MapboxWidgetRenderer");
        if (f.t0(r32) == true) goto L5;
        String r33 = f5.f.r("\\", r32);
    L6:
        r23.append(r33);
        this.TAG = r23.toString();
        return;
    L5:
        r33 = "";
        goto L6
    }

    private final void checkEgl() {
        EGLSurface r02 = this.eglSurface;
        EGLCore r12 = this.eglCore;
        if (r12 != null) goto L6;
        MapboxLogger.logE(this.TAG, "Cannot prepare egl, eglCore has not been initialized yet.");
        return;
    L6:
        if (r02 == null) goto L11;
        if (r02.equals(r12.getEglNoSurface$maps_sdk_release()) == true) goto L11;
        return;
    L11:
        if (this.eglContextCreated == true) goto L16;
        boolean r22 = r12.prepareEgl();
        this.eglContextCreated = r22;
        if (r22 == true) goto L16;
        MapboxLogger.logE(this.TAG, "Widget EGL was not configured, please check logs above.");
        return;
    L16:
        if (r02 != null) goto L18;
    L19:
        EGLSurface r03 = r12.createOffscreenSurface(this.width, this.height);
        this.eglSurface = r03;
        if (l.c(r03, r12.getEglNoSurface$maps_sdk_release()) == false) goto L24;
        MapboxLogger.logE(this.TAG, "Widget offscreen surface was not configured, please check logs above.");
        return;
    L24:
        return;
    L18:
        if (r02.equals(r12.getEglNoSurface$maps_sdk_release()) == true) goto L19;
    }

    private final void checkSizeChanged() {
        if (this.sizeChanged == false) goto L12;
        EGLCore r02 = this.eglCore;
        EGLSurface r12 = this.eglSurface;
        if (r02 == null) goto L10;
        if (r12 == null) goto L10;
        if (r12.equals(r02.getEglNoSurface$maps_sdk_release()) == true) goto L10;
        releaseAll(true);
    L10:
        this.sizeChanged = false;
        return;
    }

    private final void deleteFrameBufferWithTexture() {
        int[] r02 = this.framebuffers;
        GLES20.glDeleteFramebuffers(r02.length, r02, 0);
        int[] r03 = this.textures;
        GLES20.glDeleteTextures(r03.length, r03, 0);
        this.framebuffers[0] = 0;
        this.textures[0] = 0;
    }

    private static /* synthetic */ void getTAG$annotations() {
    }

    private final void prepareFrameBufferWithTexture() {
        GLES20.glGenFramebuffers(1, this.framebuffers, 0);
        GLES20.glGenTextures(1, this.textures, 0);
        GLES20.glBindTexture(3553, this.textures[0]);
        GLES20.glTexParameterf(3553, 10240, 9729.0f);
        GLES20.glTexParameterf(3553, 10241, 9729.0f);
        GLES20.glTexParameterf(3553, 10242, 33071.0f);
        GLES20.glTexParameterf(3553, 10243, 33071.0f);
        GLES20.glTexImage2D(3553, 0, 6408, this.width, this.height, 0, 6408, 5121, null);
        GLES20.glBindTexture(3553, 0);
        GLES20.glBindFramebuffer(36160, this.framebuffers[0]);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, this.textures[0], 0);
        GLES20.glBindFramebuffer(36160, 0);
    }

    private final void releaseAll(boolean r52) {
        EGLCore r02 = this.eglCore;
        EGLSurface r12 = this.eglSurface;
        if (r02 == null) goto L13;
        if (r12 != null) goto L6;
    L12:
        r02.release();
        goto L13
    L6:
        if (r12.equals(r02.getEglNoSurface$maps_sdk_release()) == true) goto L12;
        r02.makeCurrent(r12);
        deleteFrameBufferWithTexture();
        Iterator<T> r22 = this.widgets.iterator();
    L9:
        if (r22.hasNext() == false) goto L11;
        ((Widget) r22.next()).getRenderer$maps_sdk_release().release();
        goto L9
    L11:
        r02.releaseSurface(r12);
    L13:
        this.eglSurface = null;
        if (r52 == true) goto L16;
        this.eglCore = null;
    L16:
        this.eglContextCreated = false;
    }

    public final void addWidget(Widget r42) {
        l.g(r42, "widget");
        r42.getRenderer$maps_sdk_release().onSurfaceChanged(this.width, this.height);
        this.widgets.add(r42);
    }

    public final void cleanUpAllWidgets() {
        Iterator<T> r02 = this.widgets.iterator();
    L4:
        if (r02.hasNext() == false) goto L6;
        ((Widget) r02.next()).setTriggerRepaintAction$maps_sdk_release(null);
        goto L4
    L6:
        this.widgets.clear();
    }

    public final boolean getNeedRender() {
        CopyOnWriteArraySet<Widget> r02 = this.widgets;
        if ((r02 instanceof Collection) == true) goto L5;
    L7:
        Iterator<T> r03 = r02.iterator();
    L9:
        if (r03.hasNext() == false) goto L18;
        if (((Widget) r03.next()).getRenderer$maps_sdk_release().getNeedRender() == false) goto L9;
        return true;
    L18:
        return false;
    L5:
        if (r02.isEmpty() == false) goto L7;
        return false;
    }

    public final int getTexture() {
        return this.textures[0];
    }

    public final boolean hasTexture() {
        if (this.textures[0] == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean hasWidgets() {
        return !this.widgets.isEmpty();
    }

    public final void onSurfaceChanged(int r32, int r42) {
        this.sizeChanged = true;
        this.width = r32;
        this.height = r42;
        Iterator<T> r02 = this.widgets.iterator();
    L4:
        if (r02.hasNext() == false) goto L6;
        ((Widget) r02.next()).getRenderer$maps_sdk_release().onSurfaceChanged(r32, r42);
        goto L4
    }

    public final void release() {
        releaseAll(false);
    }

    public final boolean removeWidget(Widget r32) {
        l.g(r32, "widget");
        boolean r02 = this.widgets.remove(r32);
        if (r02 == false) goto L5;
        r32.setTriggerRepaintAction$maps_sdk_release(null);
    L5:
        return r02;
    }

    public final void renderToFrameBuffer() {
        checkSizeChanged();
        checkEgl();
        EGLCore r02 = this.eglCore;
        EGLSurface r12 = this.eglSurface;
        if (r02 == null) goto L18;
        if (r12 != null) goto L6;
        return;
    L6:
        if (r12.equals(r02.getEglNoSurface$maps_sdk_release()) == true) goto L20;
        r02.makeCurrent(r12);
        if (hasTexture() == true) goto L11;
        prepareFrameBufferWithTexture();
    L11:
        GLES20.glBindFramebuffer(36160, this.framebuffers[0]);
        GLES20.glClear(17664);
        Iterator<T> r03 = this.widgets.iterator();
    L13:
        if (r03.hasNext() == false) goto L15;
        ((Widget) r03.next()).getRenderer$maps_sdk_release().render();
        goto L13
    L15:
        GLES20.glBindFramebuffer(36160, 0);
        return;
    L20:
        return;
    }

    public final void setSharedContext(EGLContext r52) {
        l.g(r52, "sharedContext");
        if (this.eglContextCreated == false) goto L5;
        release();
    L5:
        this.eglCore = new EGLCore(false, this.antialiasingSampleCount, r52, this.mapName);
    }
}
