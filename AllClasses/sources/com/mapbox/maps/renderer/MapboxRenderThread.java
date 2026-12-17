package com.mapbox.maps.renderer;

import B3.RunnableC0081f;
import I5.j;
import S0.H;
import android.opengl.EGLContext;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Handler;
import android.os.SystemClock;
import android.os.Trace;
import android.view.Choreographer;
import android.view.Surface;
import com.mapbox.common.MapboxTracing;
import com.mapbox.maps.ContextMode;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.renderer.egl.EGLCore;
import com.mapbox.maps.renderer.gl.TextureRenderer;
import com.mapbox.maps.renderer.widget.Widget;
import com.mapbox.maps.viewannotation.ViewAnnotationManager;
import com.mapbox.maps.viewannotation.ViewAnnotationUpdateMode;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.n;
import kotlin.jvm.internal.y;
import o5.InterfaceC1505e;

/* loaded from: classes.dex */
public final class MapboxRenderThread implements Choreographer.FrameCallback {
    static final /* synthetic */ j[] $$delegatedProperties = null;
    public static final Companion Companion = null;
    public static final long RESET_THREAD_SERVICE_TYPE_DELAY_MS = 300;
    public static final long RETRY_DELAY_MS = 50;
    private final String TAG;
    private volatile boolean awaitingNextVsync;
    private final ContextMode contextMode;
    private final Condition createCondition;
    private final Condition destroyCondition;
    private boolean eglContextCreated;
    private boolean eglContextMadeCurrent;
    private final EGLCore eglCore;
    private EGLSurface eglSurface;
    private final E5.c fpsChangedListener$delegate;
    private final FpsManager fpsManager;
    private int height;
    private final InterfaceC1505e mainHandler$delegate;
    private final MapboxRenderer mapboxRenderer;
    private boolean nativeRenderCreated;
    private boolean needViewAnnotationSync;
    private final ConcurrentLinkedQueue<RenderEvent> nonRenderEventQueue;
    private volatile boolean paused;
    private final Runnable prepareRenderFrameRunnable;
    private final ConcurrentLinkedQueue<RenderEvent> renderEventQueue;
    private final RenderHandlerThread renderHandlerThread;
    private boolean renderNotSupported;
    private final ReentrantLock renderThreadPreparedLock;
    private RenderThreadStatsRecorder renderThreadStatsRecorder;
    private boolean sizeChanged;
    private Surface surface;
    private final ReentrantLock surfaceProcessingLock;
    private final Choreographer.FrameCallback swapBuffersFunc;
    private final boolean translucentSurface;
    private volatile ViewAnnotationUpdateMode viewAnnotationMode;
    private boolean widgetRenderCreated;
    private final MapboxWidgetRenderer widgetRenderer;
    private final TextureRenderer widgetTextureRenderer;
    private int width;

    public static final class Companion {
        public /* synthetic */ Companion(f r12) {
            this();
        }

        private Companion() {
        }
    }

    static {
        n r02 = new n(MapboxRenderThread.class, "fpsChangedListener", "getFpsChangedListener$maps_sdk_release()Lcom/mapbox/maps/renderer/OnFpsChangedListener;", 0);
        y.f12982a.getClass();
        $$delegatedProperties = new j[]{r02};
        Companion = new Companion(null);
    }

    public MapboxRenderThread(MapboxRenderer r10, MapboxWidgetRenderer r11, boolean r12, int r13, ContextMode r14, String r15) {
        l.g(r10, "mapboxRenderer");
        l.g(r11, "mapboxWidgetRenderer");
        l.g(r14, "contextMode");
        l.g(r15, "mapName");
        this.renderEventQueue = new ConcurrentLinkedQueue();
        this.nonRenderEventQueue = new ConcurrentLinkedQueue();
        this.mainHandler$delegate = I2.b.L(MapboxRenderThread$mainHandler$2.INSTANCE);
        this.renderThreadPreparedLock = new ReentrantLock();
        final f r16 = null;
        this.fpsChangedListener$delegate = new MapboxRenderThread$special$$inlined$observable$1(r16, this);
        this.viewAnnotationMode = ViewAnnotationManager.DEFAULT_UPDATE_MODE;
        this.prepareRenderFrameRunnable = new b(this, 0);
        this.swapBuffersFunc = new H(this, 1);
        this.translucentSurface = r12;
        this.mapboxRenderer = r10;
        this.widgetRenderer = r11;
        StringBuilder r102 = new StringBuilder("Mbgl-RenderThread");
        if (K5.f.t0(r15) == true) goto L5;
        String r112 = "\\".concat(r15);
    L6:
        r102.append(r112);
        this.TAG = r102.toString();
        EGLContext r52 = null;
        int r7 = 4;
        EGLCore r103 = new EGLCore(r12, r13, r52, r15, r7, null);
        this.eglCore = r103;
        this.eglSurface = r103.getEglNoSurface$maps_sdk_release();
        this.widgetTextureRenderer = new TextureRenderer(0.0f, 1, r16);
        this.contextMode = r14;
        RenderHandlerThread r104 = new RenderHandlerThread(r15);
        this.renderHandlerThread = r104;
        this.fpsManager = new FpsManager(r104.start(), r15);
        ReentrantLock r105 = new ReentrantLock();
        this.surfaceProcessingLock = r105;
        Condition r113 = r105.newCondition();
        l.f(r113, "surfaceProcessingLock.newCondition()");
        this.createCondition = r113;
        Condition r106 = r105.newCondition();
        l.f(r106, "surfaceProcessingLock.newCondition()");
        this.destroyCondition = r106;
        return;
    L5:
        r112 = "";
        goto L6
    }

    public static /* synthetic */ void a(MapboxRenderThread r02) {
        prepareRenderFrameRunnable$lambda$4(r02);
    }

    public static final /* synthetic */ FpsManager access$getFpsManager$p(MapboxRenderThread r02) {
        return r02.fpsManager;
    }

    public static final /* synthetic */ String access$getTAG$p(MapboxRenderThread r02) {
        return r02.TAG;
    }

    public static final /* synthetic */ boolean access$setUpRenderThread(MapboxRenderThread r02, boolean r12) {
        return r02.setUpRenderThread(r12);
    }

    public static /* synthetic */ void b(MapboxRenderThread r02) {
        scheduleThreadServiceTypeReset$lambda$24(r02);
    }

    public static /* synthetic */ void c(MapboxRenderThread r02, Surface r12, int r22, int r32) {
        onSurfaceCreated$lambda$18$lambda$17$lambda$16(r02, r12, r22, r32);
    }

    private final boolean checkAndroidSurface() {
        Surface r02 = this.surface;
        if (r02 != null) goto L5;
    L7:
        String r03 = this.TAG;
        StringBuilder r12 = new StringBuilder("EGL was configured but Android surface.isValid=");
        Surface r22 = this.surface;
        if (r22 == null) goto L10;
        Boolean r23 = Boolean.valueOf(r22.isValid());
    L11:
        r12.append(r23);
        r12.append(", waiting for a new one...");
        MapboxLogger.logW(r03, r12.toString());
        postPrepareRenderFrame(50);
        return false;
    L10:
        r23 = null;
        goto L11
    L5:
        if (r02.isValid() != true) goto L7;
        return true;
    }

    private final boolean checkEglConfig() {
        if (this.eglContextCreated == false) goto L5;
    L9:
        return true;
    L5:
        if (this.eglCore.prepareEgl() == false) goto L7;
        this.eglContextCreated = true;
        goto L9
    L7:
        MapboxLogger.logE(this.TAG, "EGL was not configured, please check logs above.");
        this.renderNotSupported = true;
        return false;
    }

    private final boolean checkEglContextCurrent() {
        if (this.eglCore.makeCurrent(this.eglSurface) == true) goto L6;
        MapboxLogger.logW(this.TAG, "EGL was configured but context could not be made current. Trying again in a moment...");
        postPrepareRenderFrame(50);
        return false;
    L6:
        return true;
    }

    private final boolean checkEglSurface(Surface r32) {
        if (l.c(this.eglSurface, this.eglCore.getEglNoSurface$maps_sdk_release()) == false) goto L8;
        EGLSurface r33 = this.eglCore.createWindowSurface(r32);
        this.eglSurface = r33;
        if (l.c(r33, this.eglCore.getEglNoSurface$maps_sdk_release()) == false) goto L10;
        MapboxLogger.logW(this.TAG, "Could not create EGL surface although Android surface was valid, retrying in 50 ms...");
        postPrepareRenderFrame(50);
        return false;
    L10:
        return true;
    L8:
        return true;
    }

    private final void checkSurfaceSizeChanged() {
        if (this.sizeChanged == false) goto L6;
        this.mapboxRenderer.onSurfaceChanged(this.width, this.height);
        this.widgetRenderer.onSurfaceChanged(this.width, this.height);
        this.sizeChanged = false;
        return;
    }

    private final void checkWidgetRender() {
        if (this.eglContextCreated == true) goto L5;
        return;
    L5:
        if (this.widgetRenderCreated == false) goto L7;
        return;
    L7:
        if (this.widgetRenderer.hasWidgets() == false) goto L12;
        this.widgetRenderer.setSharedContext(this.eglCore.getEglContext$maps_sdk_release());
        this.widgetRenderCreated = true;
        return;
    }

    public static /* synthetic */ void d(MapboxRenderThread r02) {
        onSurfaceDestroyed$lambda$14$lambda$13$lambda$12(r02);
    }

    private static final void destroy$lambda$29$lambda$28$lambda$27(MapboxRenderThread r6) {
        l.g(r6, "this$0");
        r6.surfaceProcessingLock.lock();
        boolean r02 = true;
    L7:
        th = th;
    L30:
        if (r02 == false) goto L32;
        r6.destroyCondition.signal();
        r6.surfaceProcessingLock.unlock();
    L37:
        throw th;
    L32:
        ReentrantLock r03 = r6.surfaceProcessingLock;
        r03.lock();
        r6.createCondition.signal();     // Catch: Throwable -> L41
        r03.unlock();
        ReentrantLock r04 = r6.surfaceProcessingLock;
        r04.lock();
        r6.destroyCondition.signal();     // Catch: Throwable -> L38
        r04.unlock();
    L38:
        th = move-exception;
        r04.unlock();
        throw th;
    L41:
        th = move-exception;
        r03.unlock();
        throw th;
    L4:
        if (r6.eglContextMadeCurrent == true) goto L9;
        r6.destroyCondition.signal();     // Catch: Throwable -> L7
        r6.surfaceProcessingLock.unlock();     // Catch: Throwable -> L7
        boolean r12 = false;
    L50:
    L13:
        th = move-exception;
        boolean r52 = r12;
        th = th;
        r02 = r52;
        goto L30
    L11:
        if (r6.nativeRenderCreated == false) goto L15;
        releaseAll$default(r6, false, 1, null);     // Catch: Throwable -> L13
    L15:
        r6.renderHandlerThread.clearRenderEventQueue();     // Catch: Throwable -> L13
        r6.fpsManager.destroy();     // Catch: Throwable -> L13
        r6.eglCore.clearRendererStateListeners$maps_sdk_release();     // Catch: Throwable -> L13
        r6.mapboxRenderer.setMap$maps_sdk_release(null);     // Catch: Throwable -> L13
        r6.renderHandlerThread.stop();     // Catch: Throwable -> L13
        if (r12 == false) goto L18;
        r6.destroyCondition.signal();
        r6.surfaceProcessingLock.unlock();
        return;
    L18:
        ReentrantLock r05 = r6.surfaceProcessingLock;
        r05.lock();
        r6.createCondition.signal();     // Catch: Throwable -> L27
        r05.unlock();
        ReentrantLock r06 = r6.surfaceProcessingLock;
        r06.lock();
        r6.destroyCondition.signal();     // Catch: Throwable -> L24
        r06.unlock();
        return;
    L24:
        th = move-exception;
        r06.unlock();
        throw th;
    L27:
        th = move-exception;
        r05.unlock();
        throw th;
    L9:
        r12 = true;
        goto L50
    }

    private final void drainQueue(ConcurrentLinkedQueue<RenderEvent> r22) {
        RenderEvent r02 = r22.poll();
    L3:
        if (r02 == null) goto L8;
        Runnable r03 = r02.getRunnable();
        if (r03 == null) goto L7;
        r03.run();
    L7:
        r02 = r22.poll();
        goto L3
    }

    private final void draw(long r52) {
        FpsManager r02 = this.fpsManager;
        RenderThreadStatsRecorder r12 = this.renderThreadStatsRecorder;
        if (r12 != null) goto L5;
    L7:
        boolean r13 = false;
    L9:
        if (r02.preRender(r52, r13) == true) goto L13;
        postPrepareRenderFrame$default(this, 0, 1, null);
        return;
    L13:
        if (this.contextMode != ContextMode.SHARED) goto L16;
        GLES20.glClear(17664);
    L16:
        if (this.widgetRenderer.hasWidgets() == true) goto L18;
        this.mapboxRenderer.render();
    L24:
        drainQueue(this.renderEventQueue);
        this.fpsManager.postRender();
        if (this.needViewAnnotationSync == true) goto L27;
    L29:
        swapBuffers();
    L30:
        this.needViewAnnotationSync = false;
        return;
    L27:
        if (l.c(this.viewAnnotationMode, ViewAnnotationUpdateMode.MAP_SYNCHRONIZED) == false) goto L29;
        Choreographer.getInstance().postFrameCallback(this.swapBuffersFunc);
        GLES20.glFlush();
        goto L30
    L18:
        if (this.widgetRenderer.getNeedRender() == false) goto L20;
        this.widgetRenderer.renderToFrameBuffer();
        this.eglCore.makeCurrent(this.eglSurface);
    L20:
        this.mapboxRenderer.render();
        resetGlState();
        if (this.widgetRenderer.hasTexture() == false) goto L24;
        this.widgetTextureRenderer.render(this.widgetRenderer.getTexture());
        goto L24
    L5:
        if (r12.isRecording() != true) goto L7;
        r13 = true;
        goto L9
    }

    public static /* synthetic */ void e(MapboxRenderThread r02, RenderEvent r12) {
        postNonRenderEvent$lambda$23(r02, r12);
    }

    public static /* synthetic */ void f(MapboxRenderThread r02, int r12, int r22) {
        onSurfaceSizeChanged$lambda$10(r02, r12, r22);
    }

    public static /* synthetic */ void g(MapboxRenderThread r02) {
        destroy$lambda$29$lambda$28$lambda$27(r02);
    }

    public static /* synthetic */ void getAwaitingNextVsync$maps_sdk_release$annotations() {
    }

    public static /* synthetic */ void getEglContextMadeCurrent$maps_sdk_release$annotations() {
    }

    public static /* synthetic */ void getEglSurface$maps_sdk_release$annotations() {
    }

    private final Handler getMainHandler() {
        return (Handler) this.mainHandler$delegate.getValue();
    }

    public static /* synthetic */ void getNonRenderEventQueue$maps_sdk_release$annotations() {
    }

    public static /* synthetic */ void getPaused$maps_sdk_release$annotations() {
    }

    public static /* synthetic */ void getRenderEventQueue$maps_sdk_release$annotations() {
    }

    private final boolean getRenderThreadPrepared() {
        ReentrantLock r02 = this.renderThreadPreparedLock;
        r02.lock();
    L8:
        th = move-exception;
        r02.unlock();
        throw th;
    L4:
        if (this.eglContextMadeCurrent == false) goto L10;
        if (this.nativeRenderCreated == false) goto L10;
        boolean r12 = true;
    L11:
        r02.unlock();
        return r12;
    L10:
        r12 = false;
        goto L11
    }

    public static /* synthetic */ void getRenderThreadStatsRecorder$maps_sdk_release$annotations() {
    }

    public static /* synthetic */ void getSurface$maps_sdk_release$annotations() {
    }

    private static /* synthetic */ void getTAG$annotations() {
    }

    public static /* synthetic */ void h(MapboxRenderThread r02, int r12) {
        setScreenRefreshRate$lambda$15(r02, r12);
    }

    public static /* synthetic */ void i(MapboxRenderThread r02, long r12) {
        swapBuffersFunc$lambda$6(r02, r12);
    }

    public static /* synthetic */ void j(MapboxRenderThread r02, int r12) {
        setUserRefreshRate$lambda$19(r02, r12);
    }

    private static final void onSurfaceCreated$lambda$18$lambda$17$lambda$16(MapboxRenderThread r12, Surface r22, int r32, int r42) {
        l.g(r12, "this$0");
        l.g(r22, "$surface");
        r12.processAndroidSurface$maps_sdk_release(r22, r32, r42);
    }

    private static final void onSurfaceDestroyed$lambda$14$lambda$13$lambda$12(MapboxRenderThread r42) {
        l.g(r42, "this$0");
        r42.awaitingNextVsync = false;
        Choreographer.getInstance().removeFrameCallback(r42);
        ReentrantLock r12 = r42.surfaceProcessingLock;
        r12.lock();
    L8:
        th = move-exception;
        r12.unlock();
        throw th;
    L4:
        if (r42.nativeRenderCreated == true) goto L6;
    L10:
        r42.releaseEglSurface();     // Catch: Throwable -> L8
    L11:
        r42.fpsManager.onSurfaceDestroyed();     // Catch: Throwable -> L8
        r42.destroyCondition.signal();     // Catch: Throwable -> L8
        r12.unlock();
        return;
    L6:
        if ((r42.mapboxRenderer instanceof MapboxTextureViewRenderer) == false) goto L10;
        releaseAll$default(r42, false, 1, null);     // Catch: Throwable -> L8
        r42.renderHandlerThread.clearRenderEventQueue();     // Catch: Throwable -> L8
        goto L11
    }

    private static final void onSurfaceSizeChanged$lambda$10(MapboxRenderThread r12, int r22, int r32) {
        l.g(r12, "this$0");
        r12.width = r22;
        r12.height = r32;
        r12.sizeChanged = true;
        prepareRenderFrame$default(r12, false, 1, null);
    }

    private final void postNonRenderEvent(RenderEvent r42, long r52) {
        if (this.awaitingNextVsync == false) goto L5;
        this.nonRenderEventQueue.add(r42);
        return;
    L5:
        this.renderHandlerThread.postDelayed(new RunnableC0081f(13, this, r42), r52);
    }

    public static /* synthetic */ void postNonRenderEvent$default(MapboxRenderThread r02, RenderEvent r12, long r22, int r42, Object r52) {
        if ((r42 & 2) == 0) goto L5;
        r22 = 0;
    L5:
        r02.postNonRenderEvent(r12, r22);
    }

    private static final void postNonRenderEvent$lambda$23(MapboxRenderThread r22, RenderEvent r32) {
        l.g(r22, "this$0");
        l.g(r32, "$renderEvent");
        if (r22.getRenderThreadPrepared() == false) goto L8;
        Runnable r23 = r32.getRunnable();
        if (r23 == null) goto L12;
        r23.run();
        return;
    L12:
        return;
    L8:
        if (r22.paused == false) goto L10;
        r22.nonRenderEventQueue.add(r32);
        return;
    L10:
        MapboxLogger.logW(r22.TAG, "Non-render event could not be run, retrying in 50 ms...");
        r22.postNonRenderEvent(r32, 50);
    }

    private final void postPrepareRenderFrame(long r32) {
        this.renderHandlerThread.postDelayed(this.prepareRenderFrameRunnable, r32);
    }

    public static /* synthetic */ void postPrepareRenderFrame$default(MapboxRenderThread r02, long r12, int r32, Object r42) {
        if ((r32 & 1) == 0) goto L5;
        r12 = 0;
    L5:
        r02.postPrepareRenderFrame(r12);
    }

    private final void prepareRenderFrame(boolean r7) {
        if (this.awaitingNextVsync == false) goto L7;
        if (r7 == true) goto L7;
        return;
    L7:
        if (this.renderNotSupported == false) goto L9;
    L10:
        if (r7 == true) goto L14;
        MapboxLogger.logI(this.TAG, "Skip render frame - NOT creating surface although renderNotSupported (" + this.renderNotSupported + ") || paused (" + this.paused + ')');
        return;
    L14:
        if (r7 == true) goto L18;
        if (getRenderThreadPrepared() == false) goto L18;
    L32:
        checkWidgetRender();
        checkSurfaceSizeChanged();
        Choreographer.getInstance().postFrameCallback(this);
        this.awaitingNextVsync = true;
        return;
    L18:
        if (MapboxTracing.INSTANCE.getPlatformTracingEnabled() == false) goto L30;
        Trace.beginSection("mbx: set-up-render-thread");
    L24:
        th = move-exception;
        Trace.endSection();
        throw th;
    L21:
        if (setUpRenderThread(r7) == true) goto L26;
        String r22 = this.TAG;     // Catch: Throwable -> L24
        StringBuilder r52 = new StringBuilder("Skip render frame - render thread NOT prepared although creatingSurface (");     // Catch: Throwable -> L24
        r52.append(r7);     // Catch: Throwable -> L24
        r52.append(") || !renderThreadPrepared (");     // Catch: Throwable -> L24
        r52.append(!getRenderThreadPrepared());     // Catch: Throwable -> L24
        r52.append(')');     // Catch: Throwable -> L24
        MapboxLogger.logI(r22, r52.toString());     // Catch: Throwable -> L24
    L26:
        Trace.endSection();
        goto L32
    L30:
        if (setUpRenderThread(r7) == true) goto L32;
        String r23 = this.TAG;
        StringBuilder r53 = new StringBuilder("Skip render frame - render thread NOT prepared although creatingSurface (");
        r53.append(r7);
        r53.append(") || !renderThreadPrepared (");
        r53.append(!getRenderThreadPrepared());
        r53.append(')');
        MapboxLogger.logI(r23, r53.toString());
        goto L32
    L9:
        if (this.paused == false) goto L14;
        goto L10
    }

    public static /* synthetic */ void prepareRenderFrame$default(MapboxRenderThread r02, boolean r12, int r22, Object r32) {
        if ((r22 & 1) == 0) goto L5;
        r12 = false;
    L5:
        r02.prepareRenderFrame(r12);
    }

    private static final void prepareRenderFrameRunnable$lambda$4(MapboxRenderThread r32) {
        l.g(r32, "this$0");
        prepareRenderFrame$default(r32, false, 1, null);
    }

    private final void releaseAll(boolean r52) {
        if (MapboxTracing.INSTANCE.getPlatformTracingEnabled() == false) goto L19;
        Trace.beginSection("mbx: release-egl-all");
        this.mapboxRenderer.destroyRenderer();     // Catch: Throwable -> L8
        MapboxLogger.logI(this.TAG, "Native renderer destroyed.");     // Catch: Throwable -> L8
        this.renderEventQueue.clear();     // Catch: Throwable -> L8
        this.nonRenderEventQueue.clear();     // Catch: Throwable -> L8
        setNativeRenderCreated(false);     // Catch: Throwable -> L8
        releaseEglSurface();     // Catch: Throwable -> L8
        if (this.eglContextCreated == false) goto L10;
        this.eglCore.release();     // Catch: Throwable -> L8
    L10:
        this.eglContextCreated = false;     // Catch: Throwable -> L8
        if (r52 == false) goto L13;
        setUpRenderThread(true);     // Catch: Throwable -> L8
    L16:
        Trace.endSection();
        return;
    L13:
        Surface r53 = this.surface;     // Catch: Throwable -> L8
        if (r53 == null) goto L16;
        r53.release();     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        Trace.endSection();
        throw th;
    L19:
        this.mapboxRenderer.destroyRenderer();
        MapboxLogger.logI(this.TAG, "Native renderer destroyed.");
        this.renderEventQueue.clear();
        this.nonRenderEventQueue.clear();
        setNativeRenderCreated(false);
        releaseEglSurface();
        if (this.eglContextCreated == false) goto L22;
        this.eglCore.release();
    L22:
        this.eglContextCreated = false;
        if (r52 == false) goto L25;
        setUpRenderThread(true);
        return;
    L25:
        Surface r54 = this.surface;
        if (r54 == null) goto L32;
        r54.release();
        return;
    }

    public static /* synthetic */ void releaseAll$default(MapboxRenderThread r02, boolean r12, int r22, Object r32) {
        if ((r22 & 1) == 0) goto L5;
        r12 = false;
    L5:
        r02.releaseAll(r12);
    }

    private final void releaseEglSurface() {
        if (MapboxTracing.INSTANCE.getPlatformTracingEnabled() == false) goto L10;
        Trace.beginSection("mbx: release-egl-surface");
        this.widgetTextureRenderer.release();     // Catch: Throwable -> L7
        this.eglCore.releaseSurface(this.eglSurface);     // Catch: Throwable -> L7
        setEglContextMadeCurrent$maps_sdk_release(false);     // Catch: Throwable -> L7
        this.eglSurface = this.eglCore.getEglNoSurface$maps_sdk_release();     // Catch: Throwable -> L7
        this.widgetRenderCreated = false;     // Catch: Throwable -> L7
        this.widgetRenderer.release();     // Catch: Throwable -> L7
        Trace.endSection();
        return;
    L7:
        th = move-exception;
        Trace.endSection();
        throw th;
    L10:
        this.widgetTextureRenderer.release();
        this.eglCore.releaseSurface(this.eglSurface);
        setEglContextMadeCurrent$maps_sdk_release(false);
        this.eglSurface = this.eglCore.getEglNoSurface$maps_sdk_release();
        this.widgetRenderCreated = false;
        this.widgetRenderer.release();
    }

    private final void renderPreparedGuardedRun(final B5.a r32) {
        if (getRenderThreadPrepared() == false) goto L6;
        r32.invoke();
        return;
    L6:
        Surface r02 = this.surface;
        if (r02 == null) goto L12;
        if (r02.isValid() != true) goto L12;
        MapboxLogger.logI(this.TAG, "renderThreadPrepared=false but Android surface is valid, trying to recreate EGL...");
        this.renderHandlerThread.post(new AnonymousClass1(this, r32));
        return;
    L12:
        if (this.paused == true) goto L20;
        String r33 = this.TAG;
        StringBuilder r03 = new StringBuilder("renderThreadPrepared=false and Android surface is not valid (isValid=");
        Surface r12 = this.surface;
        if (r12 == null) goto L16;
        Boolean r13 = Boolean.valueOf(r12.isValid());
    L17:
        r03.append(r13);
        r03.append("). Waiting for new one.");
        MapboxLogger.logI(r33, r03.toString());
        return;
    L16:
        r13 = null;
        goto L17
    }

    private final void resetGlState() {
        GLES20.glEnable(3042);
        GLES20.glBlendFunc(1, 771);
        GLES20.glBlendEquation(32774);
        GLES20.glDisable(2960);
        GLES20.glDisable(2929);
        GLES20.glUseProgram(0);
        GLES20.glBindBuffer(34962, 0);
        GLES20.glBindBuffer(34963, 0);
    }

    private static final void scheduleThreadServiceTypeReset$lambda$24(MapboxRenderThread r32) {
        l.g(r32, "this$0");
        MapboxLogger.logI(r32.TAG, "Executing thread service type reset from " + Thread.currentThread().getName() + " thread");
        r32.mapboxRenderer.resetThreadServiceType();
    }

    private final void setNativeRenderCreated(boolean r22) {
        ReentrantLock r02 = this.renderThreadPreparedLock;
        r02.lock();
        this.nativeRenderCreated = r22;     // Catch: Throwable -> L6
        r02.unlock();
        return;
    L6:
        th = move-exception;
        r02.unlock();
        throw th;
    }

    private static final void setScreenRefreshRate$lambda$15(MapboxRenderThread r12, int r22) {
        l.g(r12, "this$0");
        r12.fpsManager.setScreenRefreshRate(r22);
    }

    private final boolean setUpRenderThread(boolean r52) {
        ReentrantLock r12 = this.surfaceProcessingLock;
        r12.lock();
        MapboxLogger.logI(this.TAG, "Setting up render thread, flags: creatingSurface=" + r52 + ", nativeRenderCreated=" + this.nativeRenderCreated + ", eglContextMadeCurrent=" + this.eglContextMadeCurrent + ", eglContextCreated=" + this.eglContextCreated + ", paused=" + this.paused);     // Catch: Throwable -> L8
        boolean r02 = checkEglConfig();     // Catch: Throwable -> L8
        boolean r22 = checkAndroidSurface();     // Catch: Throwable -> L8
        if (r02 == false) goto L22;
        if (r22 == false) goto L22;
        if (r52 == false) goto L10;
        this.eglCore.makeNothingCurrent();     // Catch: Throwable -> L8
    L10:
        Surface r53 = this.surface;     // Catch: Throwable -> L8
        l.d(r53);     // Catch: Throwable -> L8
        if (checkEglSurface(r53) == false) goto L22;
        setEglContextMadeCurrent$maps_sdk_release(checkEglContextCurrent());     // Catch: Throwable -> L8
        if (this.eglContextMadeCurrent == false) goto L22;
        if (this.nativeRenderCreated == true) goto L17;
        setNativeRenderCreated(true);     // Catch: Throwable -> L8
        this.mapboxRenderer.createRenderer();     // Catch: Throwable -> L8
        MapboxLogger.logI(this.TAG, "Native renderer created.");     // Catch: Throwable -> L8
        this.mapboxRenderer.onSurfaceChanged(this.width, this.height);     // Catch: Throwable -> L8
    L17:
        this.createCondition.signal();     // Catch: Throwable -> L20
        r12.unlock();
        return true;
    L22:
        this.createCondition.signal();     // Catch: Throwable -> L20
        r12.unlock();
        return false;
    L20:
        th = move-exception;
        r12.unlock();
        throw th;
    L8:
        th = move-exception;
        this.createCondition.signal();     // Catch: Throwable -> L20
        throw th;     // Catch: Throwable -> L20
    }

    private static final void setUserRefreshRate$lambda$19(MapboxRenderThread r12, int r22) {
        l.g(r12, "this$0");
        r12.fpsManager.setUserRefreshRate(r22);
    }

    private final void swapBuffers() {
        int r02 = this.eglCore.swapBuffers(this.eglSurface);
        if (r02 != 12288) goto L5;
        return;
    L5:
        if (r02 == 12302) goto L7;
        MapboxLogger.logW(this.TAG, "eglSwapBuffer error: " + r02 + ". Waiting for new surface");
        releaseEglSurface();
        return;
    L7:
        MapboxLogger.logW(this.TAG, "Context lost. Waiting for re-acquire");
        releaseAll(true);
    }

    private static final void swapBuffersFunc$lambda$6(MapboxRenderThread r02, long r12) {
        l.g(r02, "this$0");
        r02.swapBuffers();
    }

    private final void trace(String r32, B5.a r42) {
        if (MapboxTracing.INSTANCE.getPlatformTracingEnabled() == false) goto L10;
        Trace.beginSection("mbx: " + r32);
        r42.invoke();     // Catch: Throwable -> L7
        Trace.endSection();
        return;
    L7:
        th = move-exception;
        Trace.endSection();
        throw th;
    L10:
        r42.invoke();
    }

    public final void addWidget(Widget r22) {
        l.g(r22, "widget");
        this.widgetRenderer.addWidget(r22);
    }

    public final void destroy$maps_sdk_release() {
        if (MapboxTracing.INSTANCE.getPlatformTracingEnabled() == false) goto L20;
        Trace.beginSection("mbx: destroy");
        MapboxLogger.logI(this.TAG, "destroy");     // Catch: Throwable -> L14
        ReentrantLock r02 = this.surfaceProcessingLock;     // Catch: Throwable -> L14
        r02.lock();     // Catch: Throwable -> L14
    L9:
        th = move-exception;
        r02.unlock();     // Catch: Throwable -> L14
        throw th;     // Catch: Throwable -> L14
    L7:
        if (this.renderHandlerThread.isRunning$maps_sdk_release() == false) goto L11;
        this.renderHandlerThread.post(new b(this, 1));     // Catch: Throwable -> L9
        MapboxLogger.logI(this.TAG, "destroy: waiting until all resources will be cleaned up...");     // Catch: Throwable -> L9
        this.destroyCondition.await();     // Catch: Throwable -> L9
        MapboxLogger.logI(this.TAG, "destroy: all resources were cleaned up.");     // Catch: Throwable -> L9
    L12:
        r02.unlock();     // Catch: Throwable -> L14
        Trace.endSection();
        return;
    L11:
        MapboxLogger.logI(this.TAG, "destroy: render thread is not running.");     // Catch: Throwable -> L9
    L14:
        th = move-exception;
        Trace.endSection();
        throw th;
    L20:
        MapboxLogger.logI(this.TAG, "destroy");
        ReentrantLock r03 = this.surfaceProcessingLock;
        r03.lock();
    L24:
        th = move-exception;
        r03.unlock();
        throw th;
    L22:
        if (this.renderHandlerThread.isRunning$maps_sdk_release() == false) goto L26;
        this.renderHandlerThread.post(new b(this, 1));     // Catch: Throwable -> L24
        MapboxLogger.logI(this.TAG, "destroy: waiting until all resources will be cleaned up...");     // Catch: Throwable -> L24
        this.destroyCondition.await();     // Catch: Throwable -> L24
        MapboxLogger.logI(this.TAG, "destroy: all resources were cleaned up.");     // Catch: Throwable -> L24
    L27:
        r03.unlock();
        return;
    L26:
        MapboxLogger.logI(this.TAG, "destroy: render thread is not running.");     // Catch: Throwable -> L24
        goto L27
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long r10) {
        if (MapboxTracing.INSTANCE.getPlatformTracingEnabled() == false) goto L34;
        Trace.beginSection("mbx: do-frame");
        RenderThreadStatsRecorder r02 = this.renderThreadStatsRecorder;     // Catch: Throwable -> L10
        if (r02 != null) goto L8;
    L12:
        long r7 = 0;
    L14:
        if (getRenderThreadPrepared() == true) goto L16;
    L18:
        this.awaitingNextVsync = false;     // Catch: Throwable -> L10
        drainQueue(this.nonRenderEventQueue);     // Catch: Throwable -> L10
        RenderThreadStatsRecorder r102 = this.renderThreadStatsRecorder;     // Catch: Throwable -> L10
        if (r102 != null) goto L21;
    L23:
        long r103 = 0;
    L25:
        if (r7 != 0) goto L27;
    L31:
        Trace.endSection();
        return;
    L27:
        if (r103 == 0) goto L31;
        RenderThreadStatsRecorder r03 = this.renderThreadStatsRecorder;     // Catch: Throwable -> L10
        if (r03 == null) goto L31;
        r03.addFrameStats$maps_sdk_release((r103 - r7) / 1000000.0d, this.fpsManager.getSkippedNow());     // Catch: Throwable -> L10
        goto L31
    L21:
        if (r102.isRecording() != true) goto L23;
        r103 = SystemClock.elapsedRealtimeNanos();     // Catch: Throwable -> L10
        goto L25
    L16:
        if (this.paused == true) goto L18;
        draw(r10);     // Catch: Throwable -> L10
        goto L18
    L8:
        if (r02.isRecording() != true) goto L12;
        r7 = SystemClock.elapsedRealtimeNanos();     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        Trace.endSection();
        throw th;
    L34:
        RenderThreadStatsRecorder r04 = this.renderThreadStatsRecorder;
        if (r04 != null) goto L37;
    L39:
        long r72 = 0;
    L41:
        if (getRenderThreadPrepared() == true) goto L43;
    L45:
        this.awaitingNextVsync = false;
        drainQueue(this.nonRenderEventQueue);
        RenderThreadStatsRecorder r104 = this.renderThreadStatsRecorder;
        if (r104 != null) goto L48;
    L50:
        long r105 = 0;
    L52:
        if (r72 != 0) goto L54;
        return;
    L54:
        if (r105 == 0) goto L63;
        RenderThreadStatsRecorder r05 = this.renderThreadStatsRecorder;
        if (r05 == null) goto L64;
        r05.addFrameStats$maps_sdk_release((r105 - r72) / 1000000.0d, this.fpsManager.getSkippedNow());
        return;
    L64:
        return;
    L63:
        return;
    L48:
        if (r104.isRecording() != true) goto L50;
        r105 = SystemClock.elapsedRealtimeNanos();
        goto L52
    L43:
        if (this.paused == true) goto L45;
        draw(r10);
        goto L45
    L37:
        if (r04.isRecording() != true) goto L39;
        r72 = SystemClock.elapsedRealtimeNanos();
        goto L41
    }

    public final boolean getAwaitingNextVsync$maps_sdk_release() {
        return this.awaitingNextVsync;
    }

    public final boolean getEglContextMadeCurrent$maps_sdk_release() {
        return this.eglContextMadeCurrent;
    }

    public final EGLCore getEglCore$maps_sdk_release() {
        return this.eglCore;
    }

    public final EGLSurface getEglSurface$maps_sdk_release() {
        return this.eglSurface;
    }

    public final OnFpsChangedListener getFpsChangedListener$maps_sdk_release() {
        return (OnFpsChangedListener) this.fpsChangedListener$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final boolean getNeedViewAnnotationSync$maps_sdk_release() {
        return this.needViewAnnotationSync;
    }

    public final ConcurrentLinkedQueue<RenderEvent> getNonRenderEventQueue$maps_sdk_release() {
        return this.nonRenderEventQueue;
    }

    public final boolean getPaused$maps_sdk_release() {
        return this.paused;
    }

    public final ConcurrentLinkedQueue<RenderEvent> getRenderEventQueue$maps_sdk_release() {
        return this.renderEventQueue;
    }

    public final RenderHandlerThread getRenderHandlerThread$maps_sdk_release() {
        return this.renderHandlerThread;
    }

    public final RenderThreadStatsRecorder getRenderThreadStatsRecorder$maps_sdk_release() {
        return this.renderThreadStatsRecorder;
    }

    public final Surface getSurface$maps_sdk_release() {
        return this.surface;
    }

    public final ViewAnnotationUpdateMode getViewAnnotationMode$maps_sdk_release() {
        return this.viewAnnotationMode;
    }

    public final void onSurfaceCreated(final Surface r6, final int r7, final int r8) {
        l.g(r6, "surface");
        if (MapboxTracing.INSTANCE.getPlatformTracingEnabled() == false) goto L20;
        Trace.beginSection("mbx: surface-created");
        MapboxLogger.logI(this.TAG, "onSurfaceCreated");     // Catch: Throwable -> L14
        ReentrantLock r02 = this.surfaceProcessingLock;     // Catch: Throwable -> L14
        r02.lock();     // Catch: Throwable -> L14
    L9:
        th = move-exception;
        r02.unlock();     // Catch: Throwable -> L14
        throw th;     // Catch: Throwable -> L14
    L7:
        if (this.renderHandlerThread.isRunning$maps_sdk_release() == false) goto L11;
        this.renderHandlerThread.post(new c(this, r6, r7, r8));     // Catch: Throwable -> L9
        MapboxLogger.logI(this.TAG, "onSurfaceCreated: waiting Android surface to be processed...");     // Catch: Throwable -> L9
        this.createCondition.await();     // Catch: Throwable -> L9
        MapboxLogger.logI(this.TAG, "onSurfaceCreated: Android surface was processed.");     // Catch: Throwable -> L9
    L12:
        r02.unlock();     // Catch: Throwable -> L14
        Trace.endSection();
        return;
    L11:
        MapboxLogger.logI(this.TAG, "onSurfaceCreated: render thread is not running.");     // Catch: Throwable -> L9
    L14:
        th = move-exception;
        Trace.endSection();
        throw th;
    L20:
        MapboxLogger.logI(this.TAG, "onSurfaceCreated");
        ReentrantLock r03 = this.surfaceProcessingLock;
        r03.lock();
    L24:
        th = move-exception;
        r03.unlock();
        throw th;
    L22:
        if (this.renderHandlerThread.isRunning$maps_sdk_release() == false) goto L26;
        this.renderHandlerThread.post(new c(this, r6, r7, r8));     // Catch: Throwable -> L24
        MapboxLogger.logI(this.TAG, "onSurfaceCreated: waiting Android surface to be processed...");     // Catch: Throwable -> L24
        this.createCondition.await();     // Catch: Throwable -> L24
        MapboxLogger.logI(this.TAG, "onSurfaceCreated: Android surface was processed.");     // Catch: Throwable -> L24
    L27:
        r03.unlock();
        return;
    L26:
        MapboxLogger.logI(this.TAG, "onSurfaceCreated: render thread is not running.");     // Catch: Throwable -> L24
        goto L27
    }

    public final void onSurfaceDestroyed() {
        if (MapboxTracing.INSTANCE.getPlatformTracingEnabled() == false) goto L20;
        Trace.beginSection("mbx: surface-destroyed");
        MapboxLogger.logI(this.TAG, "onSurfaceDestroyed");     // Catch: Throwable -> L14
        ReentrantLock r02 = this.surfaceProcessingLock;     // Catch: Throwable -> L14
        r02.lock();     // Catch: Throwable -> L14
    L9:
        th = move-exception;
        r02.unlock();     // Catch: Throwable -> L14
        throw th;     // Catch: Throwable -> L14
    L7:
        if (this.renderHandlerThread.isRunning$maps_sdk_release() == false) goto L11;
        this.renderHandlerThread.post(new b(this, 2));     // Catch: Throwable -> L9
        MapboxLogger.logI(this.TAG, "onSurfaceDestroyed: waiting until EGL will be cleaned up...");     // Catch: Throwable -> L9
        this.destroyCondition.await();     // Catch: Throwable -> L9
        MapboxLogger.logI(this.TAG, "onSurfaceDestroyed: EGL resources were cleaned up.");     // Catch: Throwable -> L9
    L12:
        r02.unlock();     // Catch: Throwable -> L14
        Trace.endSection();
        return;
    L11:
        MapboxLogger.logI(this.TAG, "onSurfaceDestroyed: render thread is not running.");     // Catch: Throwable -> L9
    L14:
        th = move-exception;
        Trace.endSection();
        throw th;
    L20:
        MapboxLogger.logI(this.TAG, "onSurfaceDestroyed");
        ReentrantLock r03 = this.surfaceProcessingLock;
        r03.lock();
    L24:
        th = move-exception;
        r03.unlock();
        throw th;
    L22:
        if (this.renderHandlerThread.isRunning$maps_sdk_release() == false) goto L26;
        this.renderHandlerThread.post(new b(this, 2));     // Catch: Throwable -> L24
        MapboxLogger.logI(this.TAG, "onSurfaceDestroyed: waiting until EGL will be cleaned up...");     // Catch: Throwable -> L24
        this.destroyCondition.await();     // Catch: Throwable -> L24
        MapboxLogger.logI(this.TAG, "onSurfaceDestroyed: EGL resources were cleaned up.");     // Catch: Throwable -> L24
    L27:
        r03.unlock();
        return;
    L26:
        MapboxLogger.logI(this.TAG, "onSurfaceDestroyed: render thread is not running.");     // Catch: Throwable -> L24
        goto L27
    }

    public final void onSurfaceSizeChanged(int r42, int r52) {
        if (this.width == r42) goto L5;
    L6:
        this.renderHandlerThread.post(new com.mapbox.maps.d(this, r42, r52, 1));
        return;
    L5:
        if (this.height != r52) goto L6;
    }

    public final void pause() {
        this.paused = true;
        MapboxLogger.logI(this.TAG, "Renderer paused");
    }

    public final void processAndroidSurface$maps_sdk_release(Surface r42, int r52, int r6) {
        l.g(r42, "surface");
        if (l.c(this.surface, r42) == false) goto L5;
    L8:
        this.width = r52;
        this.height = r6;
        this.widgetRenderer.onSurfaceChanged(r52, r6);
        prepareRenderFrame(true);
        return;
    L5:
        if (this.surface == null) goto L7;
        MapboxLogger.logI(this.TAG, "Processing new android surface while current is not null, releasing current EGL and recreating native renderer.");
        releaseAll$default(this, false, 1, null);
    L7:
        this.surface = r42;
        goto L8
    }

    public final void queueRenderEvent(RenderEvent r8) {
        l.g(r8, "renderEvent");
        if (r8.getNeedRender() == true) goto L5;
        postNonRenderEvent$default(this, r8, 0, 2, null);
        return;
    L5:
        if (r8.getRunnable() == null) goto L7;
        this.renderEventQueue.add(r8);
    L7:
        Boolean r02 = null;
        if (getRenderThreadPrepared() == false) goto L10;
        postPrepareRenderFrame$default(this, 0, 1, null);
        return;
    L10:
        Surface r82 = this.surface;
        if (r82 == null) goto L16;
        if (r82.isValid() != true) goto L16;
        MapboxLogger.logI(this.TAG, "renderThreadPrepared=false but Android surface is valid, trying to recreate EGL...");
        this.renderHandlerThread.post(new MapboxRenderThread$queueRenderEvent$$inlined$renderPreparedGuardedRun$1(this, this));
        return;
    L16:
        if (this.paused == true) goto L25;
        String r83 = this.TAG;
        StringBuilder r12 = new StringBuilder("renderThreadPrepared=false and Android surface is not valid (isValid=");
        Surface r22 = this.surface;
        if (r22 == null) goto L20;
        r02 = Boolean.valueOf(r22.isValid());
    L20:
        r12.append(r02);
        r12.append("). Waiting for new one.");
        MapboxLogger.logI(r83, r12.toString());
        return;
    }

    public final boolean removeWidget(Widget r22) {
        l.g(r22, "widget");
        return this.widgetRenderer.removeWidget(r22);
    }

    public final void resume() {
        this.paused = false;
        String r02 = this.TAG;
        StringBuilder r12 = new StringBuilder("Renderer resumed, renderThreadPrepared=");
        r12.append(getRenderThreadPrepared());
        r12.append(", surface.isValid=");
        Surface r22 = this.surface;
        Boolean r32 = null;
        if (r22 == null) goto L5;
        Boolean r23 = Boolean.valueOf(r22.isValid());
    L6:
        r12.append(r23);
        MapboxLogger.logI(r02, r12.toString());
        if (getRenderThreadPrepared() == false) goto L9;
        postPrepareRenderFrame$default(this, 0, 1, null);
        return;
    L9:
        Surface r03 = this.surface;
        if (r03 == null) goto L15;
        if (r03.isValid() != true) goto L15;
        MapboxLogger.logI(this.TAG, "renderThreadPrepared=false but Android surface is valid, trying to recreate EGL...");
        this.renderHandlerThread.post(new MapboxRenderThread$resume$$inlined$renderPreparedGuardedRun$1(this, this));
        return;
    L15:
        if (this.paused == true) goto L23;
        String r04 = this.TAG;
        StringBuilder r13 = new StringBuilder("renderThreadPrepared=false and Android surface is not valid (isValid=");
        Surface r24 = this.surface;
        if (r24 == null) goto L19;
        r32 = Boolean.valueOf(r24.isValid());
    L19:
        r13.append(r32);
        r13.append("). Waiting for new one.");
        MapboxLogger.logI(r04, r13.toString());
        return;
    L23:
        return;
    L5:
        r23 = null;
        goto L6
    }

    public final void scheduleThreadServiceTypeReset() {
        MapboxLogger.logI(this.TAG, "Scheduling thread service type reset with delay");
        getMainHandler().postDelayed(new b(this, 3), 300);
    }

    public final void setAwaitingNextVsync$maps_sdk_release(boolean r12) {
        this.awaitingNextVsync = r12;
    }

    public final void setEglContextMadeCurrent$maps_sdk_release(boolean r22) {
        ReentrantLock r02 = this.renderThreadPreparedLock;
        r02.lock();
        this.eglContextMadeCurrent = r22;     // Catch: Throwable -> L6
        r02.unlock();
        return;
    L6:
        th = move-exception;
        r02.unlock();
        throw th;
    }

    public final void setEglSurface$maps_sdk_release(EGLSurface r22) {
        l.g(r22, "<set-?>");
        this.eglSurface = r22;
    }

    public final void setFpsChangedListener$maps_sdk_release(OnFpsChangedListener r42) {
        this.fpsChangedListener$delegate.setValue(this, $$delegatedProperties[0], r42);
    }

    public final void setNeedViewAnnotationSync$maps_sdk_release(boolean r12) {
        this.needViewAnnotationSync = r12;
    }

    public final void setPaused$maps_sdk_release(boolean r12) {
        this.paused = r12;
    }

    public final void setRenderThreadStatsRecorder$maps_sdk_release(RenderThreadStatsRecorder r12) {
        this.renderThreadStatsRecorder = r12;
    }

    public final void setScreenRefreshRate(int r42) {
        this.renderHandlerThread.post(new a(this, r42, 1));
    }

    public final void setSurface$maps_sdk_release(Surface r12) {
        this.surface = r12;
    }

    public final void setUserRefreshRate(int r42) {
        this.renderHandlerThread.post(new a(this, r42, 0));
    }

    public final void setViewAnnotationMode$maps_sdk_release(ViewAnnotationUpdateMode r22) {
        l.g(r22, "<set-?>");
        this.viewAnnotationMode = r22;
    }

    public MapboxRenderThread(MapboxRenderer r32, MapboxWidgetRenderer r42, RenderHandlerThread r52, EGLCore r6, FpsManager r7, TextureRenderer r8, ReentrantLock r9, Condition r10, Condition r11) {
        l.g(r32, "mapboxRenderer");
        l.g(r42, "mapboxWidgetRenderer");
        l.g(r52, "handlerThread");
        l.g(r6, "eglCore");
        l.g(r7, "fpsManager");
        l.g(r8, "widgetTextureRenderer");
        l.g(r9, "surfaceProcessingLock");
        l.g(r10, "createCondition");
        l.g(r11, "destroyCondition");
        this.renderEventQueue = new ConcurrentLinkedQueue();
        this.nonRenderEventQueue = new ConcurrentLinkedQueue();
        this.mainHandler$delegate = I2.b.L(MapboxRenderThread$mainHandler$2.INSTANCE);
        this.renderThreadPreparedLock = new ReentrantLock();
        final Object r12 = null;
        this.fpsChangedListener$delegate = new MapboxRenderThread$special$$inlined$observable$2(r12, this);
        this.viewAnnotationMode = ViewAnnotationManager.DEFAULT_UPDATE_MODE;
        this.prepareRenderFrameRunnable = new b(this, 0);
        this.swapBuffersFunc = new H(this, 1);
        this.translucentSurface = false;
        this.mapboxRenderer = r32;
        this.widgetRenderer = r42;
        this.renderHandlerThread = r52;
        this.eglCore = r6;
        this.fpsManager = r7;
        this.widgetTextureRenderer = r8;
        this.eglSurface = r6.getEglNoSurface$maps_sdk_release();
        this.contextMode = ContextMode.UNIQUE;
        this.surfaceProcessingLock = r9;
        this.createCondition = r10;
        this.destroyCondition = r11;
        this.TAG = "";
    }
}
