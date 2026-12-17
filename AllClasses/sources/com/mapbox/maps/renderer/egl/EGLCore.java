package com.mapbox.maps.renderer.egl;

import B3.RunnableC0081f;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.os.Handler;
import android.os.Looper;
import android.view.Surface;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.renderer.RendererError;
import com.mapbox.maps.renderer.RendererSetupErrorListener;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;
import o5.C1514n;

/* loaded from: classes.dex */
public final class EGLCore {
    private static final Companion Companion = null;

    @Deprecated
    private static final int[] attribsEgl3 = null;
    private final String TAG;
    private final LinkedList<RendererError> accumulatedRendererErrorList;
    private final int antialiasingSampleCount;
    private EGLConfig eglConfig;
    private EGLContext eglContext;
    private EGLDisplay eglDisplay;
    private final EGLSurface eglNoSurface;
    private final Handler mainHandler;
    private final String mapName;
    private final HashSet<RendererSetupErrorListener> rendererSetupErrorListenerSet;
    private final EGLContext sharedContext;
    private final boolean translucentSurface;

    public static final class Companion {
        public /* synthetic */ Companion(f r12) {
            this();
        }

        private Companion() {
        }
    }

    static {
        Companion = new Companion(null);
        attribsEgl3 = new int[]{12440, 3, 12344};
    }

    public EGLCore(boolean r22, int r32, EGLContext r42, String r52) {
        l.g(r42, "sharedContext");
        l.g(r52, "mapName");
        this.translucentSurface = r22;
        this.antialiasingSampleCount = r32;
        this.sharedContext = r42;
        this.mapName = r52;
        EGLDisplay r23 = EGL14.EGL_NO_DISPLAY;
        l.f(r23, "EGL_NO_DISPLAY");
        this.eglDisplay = r23;
        EGLContext r24 = EGL14.EGL_NO_CONTEXT;
        l.f(r24, "EGL_NO_CONTEXT");
        this.eglContext = r24;
        EGLSurface r25 = EGL14.EGL_NO_SURFACE;
        l.f(r25, "EGL_NO_SURFACE");
        this.eglNoSurface = r25;
        this.mainHandler = new Handler(Looper.getMainLooper());
        this.accumulatedRendererErrorList = new LinkedList();
        this.rendererSetupErrorListenerSet = new HashSet();
        StringBuilder r26 = new StringBuilder("Mbgl-EglCore");
        if (K5.f.t0(r52) == true) goto L5;
        String r33 = f5.f.r("\\", r52);
    L6:
        r26.append(r33);
        this.TAG = r26.toString();
        return;
    L5:
        r33 = "";
        goto L6
    }

    public static /* synthetic */ void a(HashSet r02, RendererError r12) {
        notifyListeners$lambda$5(r02, r12);
    }

    private static final void addRendererStateListener$lambda$3(LinkedList r22, RendererSetupErrorListener r32) {
        l.g(r22, "$immutableCopy");
        l.g(r32, "$listener");
        Iterator r23 = r22.iterator();
    L4:
        if (r23.hasNext() == false) goto L6;
        RendererError r02 = (RendererError) r23.next();
        l.f(r02, "error");
        r32.onError(r02);
        goto L4
    }

    public static /* synthetic */ void b(LinkedList r02, RendererSetupErrorListener r12) {
        addRendererStateListener$lambda$3(r02, r12);
    }

    private final Integer checkEglError(String r42) {
        int r02 = EGL14.eglGetError();
        if (r02 == 12288) goto L6;
        MapboxLogger.logE(this.TAG, r42 + ": EGL error: 0x" + Integer.toHexString(r02));
        return Integer.valueOf(r02);
    L6:
        return null;
    }

    private final Integer checkEglErrorAndNotify(String r6) {
        Integer r02 = checkEglError(r6);
        if (r02 != null) goto L5;
    L9:
        return r02;
    L5:
        if (r02.intValue() != 12291) goto L7;
        RendererError r12 = RendererError.OUT_OF_MEMORY;
    L8:
        MapboxLogger.logE(this.TAG, "EGL error " + r12.getEglErrorCode() + " occurred for " + r6 + '!');
        notifyListeners(r12);
        goto L9
    L7:
        r12 = new RendererError(r02.intValue());
        goto L8
    }

    private static /* synthetic */ void getTAG$annotations() {
    }

    private final void notifyListeners(RendererError r52) {
        this.accumulatedRendererErrorList.add(r52);
        if (this.rendererSetupErrorListenerSet.isEmpty() == true) goto L6;
        HashSet r02 = new HashSet(this.rendererSetupErrorListenerSet);
        this.mainHandler.post(new RunnableC0081f(14, r02, r52));
        return;
    }

    private static final void notifyListeners$lambda$5(HashSet r12, RendererError r22) {
        l.g(r12, "$immutableCopy");
        l.g(r22, "$error");
        Iterator r13 = r12.iterator();
    L4:
        if (r13.hasNext() == false) goto L6;
        ((RendererSetupErrorListener) r13.next()).onError(r22);
        goto L4
    }

    public final void addRendererStateListener$maps_sdk_release(RendererSetupErrorListener r52) {
        l.g(r52, "listener");
        this.rendererSetupErrorListenerSet.add(r52);
        if (this.accumulatedRendererErrorList.isEmpty() == true) goto L6;
        LinkedList r02 = new LinkedList(this.accumulatedRendererErrorList);
        this.mainHandler.post(new RunnableC0081f(15, r02, r52));
        return;
    }

    public final void clearRendererStateListeners$maps_sdk_release() {
        this.accumulatedRendererErrorList.clear();
        this.rendererSetupErrorListenerSet.clear();
    }

    public final EGLSurface createOffscreenSurface(int r52, int r6) {
        int[] r02 = {12375, r52, 12374, r6, 12344};
        EGLDisplay r12 = this.eglDisplay;
        EGLConfig r22 = this.eglConfig;
        if (r22 == null) goto L12;
        EGLSurface r03 = EGL14.eglCreatePbufferSurface(r12, r22, r02, 0);
        if (checkEglErrorAndNotify("eglCreatePbufferSurface") != null) goto L11;
        if (r03 == null) goto L11;
        MapboxLogger.logI(this.TAG, "Created PBuffer, w = " + r52 + ", h = " + r6);
        return r03;
    L11:
        return this.eglNoSurface;
    L12:
        l.l("eglConfig");
        throw null;
    }

    public final EGLSurface createWindowSurface(Surface r52) {
        l.g(r52, "surface");
        int[] r02 = {12344};     // Catch: Exception -> L12
        EGLDisplay r12 = this.eglDisplay;     // Catch: Exception -> L12
        EGLConfig r22 = this.eglConfig;     // Catch: Exception -> L12
        if (r22 == null) goto L14;
        EGLSurface r53 = EGL14.eglCreateWindowSurface(r12, r22, r52, r02, 0);     // Catch: Exception -> L12
        if (checkEglErrorAndNotify("eglCreateWindowSurface") != null) goto L11;
        if (r53 == null) goto L11;
        return r53;
    L11:
        return this.eglNoSurface;
    L14:
        l.l("eglConfig");     // Catch: Exception -> L12
        throw null;     // Catch: Exception -> L12
    L12:
        e = move-exception;
        MapboxLogger.logE(this.TAG, "eglCreateWindowSurface has thrown an exception:\n" + e.getLocalizedMessage());
        return this.eglNoSurface;
    }

    public final EGLContext getEglContext$maps_sdk_release() {
        return this.eglContext;
    }

    public final EGLSurface getEglNoSurface$maps_sdk_release() {
        return this.eglNoSurface;
    }

    public final boolean makeCurrent(EGLSurface r42) {
        l.g(r42, "eglSurface");
        if (l.c(EGL14.eglGetCurrentContext(), this.eglContext) == false) goto L6;
        return true;
    L6:
        if (l.c(this.eglDisplay, EGL14.EGL_NO_DISPLAY) == false) goto L9;
        MapboxLogger.logI(this.TAG, "NOTE: makeCurrent but eglDisplay is EGL_NO_DISPLAY");
    L9:
        if (EGL14.eglMakeCurrent(this.eglDisplay, r42, r42, this.eglContext) == true) goto L12;
        checkEglErrorAndNotify("eglMakeCurrent");
        return false;
    L12:
        return true;
    }

    public final boolean makeNothingCurrent() {
        EGLDisplay r02 = this.eglDisplay;
        EGLSurface r12 = EGL14.EGL_NO_SURFACE;
        if (EGL14.eglMakeCurrent(r02, r12, r12, EGL14.EGL_NO_CONTEXT) == true) goto L6;
        checkEglErrorAndNotify("makeNothingCurrent");
        return false;
    L6:
        return true;
    }

    public final boolean prepareEgl() {
        EGLDisplay r12 = EGL14.eglGetDisplay(0);
        l.f(r12, "eglGetDisplay(EGL14.EGL_DEFAULT_DISPLAY)");
        this.eglDisplay = r12;
        if (l.c(r12, EGL14.EGL_NO_DISPLAY) == false) goto L5;
        MapboxLogger.logW(this.TAG, "Unable to get default display, eglInitialize will most likely fail shortly.");
    L5:
        int[] r13 = new int[2];
        if (EGL14.eglInitialize(this.eglDisplay, r13, 0, r13, 1) == true) goto L9;
        checkEglErrorAndNotify("eglInitialize");
        return false;
    L9:
        EGLConfig r14 = new EGLConfigChooser(this.translucentSurface, this.antialiasingSampleCount, this.mapName).chooseConfig(this.eglDisplay);
        if (r14 == null) goto L12;
        this.eglConfig = r14;
        C1514n r15 = C1514n.f14137a;
    L13:
        if (r15 != null) goto L16;
        notifyListeners(RendererError.NO_VALID_EGL_CONFIG_FOUND);
        return false;
    L16:
        EGLDisplay r16 = this.eglDisplay;
        EGLConfig r42 = this.eglConfig;
        if (r42 == null) goto L24;
        EGLContext r02 = EGL14.eglCreateContext(r16, r42, this.sharedContext, attribsEgl3, 0);
        if (checkEglError("eglCreateContext") != null) goto L23;
        l.f(r02, "{\n      contextEgl3\n    }");
        this.eglContext = r02;
        int r03 = queryContextVersion();
        MapboxLogger.logI(this.TAG, "EGLContext created, client version " + r03);
        return true;
    L23:
        throw new IllegalStateException("OpenGL ES 3.0 context could not be created");
    L24:
        l.l("eglConfig");
        throw null;
    L12:
        r15 = null;
        goto L13
    }

    public final int queryContextVersion() {
        int[] r02 = new int[1];
        if (EGL14.eglQueryContext(this.eglDisplay, this.eglContext, 12440, r02, 0) == true) goto L6;
        checkEglErrorAndNotify("eglQueryContext");
    L6:
        return r02[0];
    }

    public final void release() {
        if (l.c(this.eglDisplay, EGL14.EGL_NO_DISPLAY) == true) goto L5;
        makeNothingCurrent();
        EGL14.eglDestroyContext(this.eglDisplay, this.eglContext);
        EGL14.eglTerminate(this.eglDisplay);
    L5:
        EGLDisplay r02 = EGL14.EGL_NO_DISPLAY;
        l.f(r02, "EGL_NO_DISPLAY");
        this.eglDisplay = r02;
        EGLContext r03 = EGL14.EGL_NO_CONTEXT;
        l.f(r03, "EGL_NO_CONTEXT");
        this.eglContext = r03;
    }

    public final void releaseSurface(EGLSurface r32) {
        l.g(r32, "eglSurface");
        if (r32.equals(EGL14.EGL_NO_SURFACE) == false) goto L5;
    L7:
        MapboxLogger.logI(this.TAG, "EGL surface was already destroyed before.");
        return;
    L5:
        if (l.c(this.eglDisplay, EGL14.EGL_NO_DISPLAY) == true) goto L7;
        EGL14.eglDestroySurface(this.eglDisplay, r32);
        MapboxLogger.logI(this.TAG, "EGL surface was destroyed.");
    }

    public final void removeRendererStateListener$maps_sdk_release(RendererSetupErrorListener r22) {
        l.g(r22, "listener");
        this.rendererSetupErrorListenerSet.remove(r22);
    }

    public final void setEglContext$maps_sdk_release(EGLContext r22) {
        l.g(r22, "<set-?>");
        this.eglContext = r22;
    }

    public final int swapBuffers(EGLSurface r22) {
        l.g(r22, "eglSurface");
        if (EGL14.eglSwapBuffers(this.eglDisplay, r22) == false) goto L5;
        return 12288;
    L5:
        return EGL14.eglGetError();
    }

    public /* synthetic */ EGLCore(boolean r12, int r22, EGLContext r32, String r42, int r52, f r6) {
        if ((r52 & 4) == 0) goto L5;
        r32 = EGL14.EGL_NO_CONTEXT;
        l.f(r32, "EGL_NO_CONTEXT");
    L5:
        this(r12, r22, r32, r42);
    }
}
