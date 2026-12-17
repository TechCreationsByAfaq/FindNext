package com.mapbox.maps.renderer;

import B3.C0091p;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.opengl.GLES20;
import com.mapbox.common.Cancelable;
import com.mapbox.maps.DelegatingMapClient;
import com.mapbox.maps.MapView;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.NativeMapImpl;
import com.mapbox.maps.RenderFrameFinished;
import com.mapbox.maps.RenderFrameFinishedCallback;
import com.mapbox.maps.RenderModeType;
import com.mapbox.maps.Size;
import com.mapbox.maps.renderer.gl.PixelReader;
import java.nio.ByteBuffer;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.x;

/* loaded from: classes.dex */
public abstract class MapboxRenderer implements DelegatingMapClient {
    public static final Companion Companion = null;
    private static final RenderEvent repaintRenderEvent = null;
    private final String TAG;
    private int height;
    private NativeMapImpl map;
    private PixelReader pixelReader;
    private AtomicBoolean readyForSnapshot;
    private Cancelable renderFrameCancelable;
    private final RenderFrameFinishedCallback renderFrameFinishedCallback;
    public MapboxRenderThread renderThread;
    private boolean snapshotLegacyModeEnabled;
    private int width;

    public static final class Companion {
        public /* synthetic */ Companion(f r12) {
            this();
        }

        public static /* synthetic */ void getRepaintRenderEvent$maps_sdk_release$annotations() {
        }

        public final RenderEvent getRepaintRenderEvent$maps_sdk_release() {
            return MapboxRenderer.access$getRepaintRenderEvent$cp();
        }

        private Companion() {
        }
    }

    static {
        Companion = new Companion(null);
        repaintRenderEvent = new RenderEvent(null, true);
    }

    public MapboxRenderer(String r32) {
        l.g(r32, "mapName");
        this.readyForSnapshot = new AtomicBoolean(false);
        this.renderFrameFinishedCallback = new C0091p(this, 17);
        StringBuilder r02 = new StringBuilder("Mbgl-Renderer");
        if (K5.f.t0(r32) == true) goto L5;
        String r33 = "\\".concat(r32);
    L6:
        r02.append(r33);
        this.TAG = r02.toString();
        return;
    L5:
        r33 = "";
        goto L6
    }

    public static /* synthetic */ void a(ReentrantLock r02, x r12, MapboxRenderer r22, boolean r32, Condition r42) {
        snapshot$lambda$3$lambda$2(r02, r12, r22, r32, r42);
    }

    public static final /* synthetic */ RenderEvent access$getRepaintRenderEvent$cp() {
        return repaintRenderEvent;
    }

    public static /* synthetic */ void b(MapView.OnSnapshotReady r02, MapboxRenderer r12, boolean r22) {
        snapshot$lambda$4(r02, r12, r22);
    }

    public static /* synthetic */ void c(MapboxRenderer r02, RenderFrameFinished r12) {
        renderFrameFinishedCallback$lambda$0(r02, r12);
    }

    public static /* synthetic */ void getPixelReader$maps_sdk_release$annotations() {
    }

    public static /* synthetic */ void getReadyForSnapshot$maps_sdk_release$annotations() {
    }

    private static /* synthetic */ void getTAG$annotations() {
    }

    private final Bitmap performSnapshot(boolean r13) {
        if (this.width == 0) goto L5;
    L8:
        PixelReader r02 = this.pixelReader;
        if (r02 == null) goto L22;
        if (r02 == null) goto L22;
        if (r02.getWidth() != this.width) goto L22;
        PixelReader r03 = this.pixelReader;
        if (r03 == null) goto L22;
        if (r03.getHeight() != this.height) goto L22;
        PixelReader r04 = this.pixelReader;
        if (r04 == null) goto L22;
        if (r04.getLegacyMode() != r13) goto L22;
    L26:
        PixelReader r132 = this.pixelReader;
        l.d(r132);
        ByteBuffer r05 = r132.readPixels();     // Catch: Throwable -> L32
        r05.rewind();     // Catch: Throwable -> L32
        Bitmap r22 = Bitmap.createBitmap(this.width, this.height, Bitmap.Config.ARGB_8888);     // Catch: Throwable -> L32
        r22.copyPixelsFromBuffer(r05);     // Catch: Throwable -> L32
        int r8 = this.width;     // Catch: Throwable -> L32
        float r06 = r8 / 2.0f;     // Catch: Throwable -> L32
        int r9 = this.height;     // Catch: Throwable -> L32
        float r42 = r9 / 2.0f;
        Matrix r10 = new Matrix();     // Catch: Throwable -> L34
        r10.postScale(1.0f, -1.0f, r06, r42);     // Catch: Throwable -> L34
        Bitmap r07 = Bitmap.createBitmap(r22, 0, 0, r8, r9, r10, true);     // Catch: Throwable -> L34
        r22.recycle();     // Catch: Throwable -> L32
        return r07;
    L34:
        th = move-exception;
        r22.recycle();     // Catch: Throwable -> L32
        throw th;     // Catch: Throwable -> L32
    L32:
        th = move-exception;
        MapboxLogger.logW(this.TAG, "Exception " + th.getLocalizedMessage() + " happened when reading pixels");
        if (r132.getLegacyMode() == true) goto L41;
        MapboxLogger.logW(this.TAG, "Re-creating PixelReader with no PBO support and making snapshot again");
        r132.release();
        this.pixelReader = new PixelReader(r132.getWidth(), r132.getHeight(), true);
        return performSnapshot(true);
    L41:
        return null;
    L22:
        PixelReader r08 = this.pixelReader;
        if (r08 == null) goto L25;
        r08.release();
    L25:
        this.pixelReader = new PixelReader(this.width, this.height, r13);
        goto L26
    L5:
        if (this.height != 0) goto L8;
        MapboxLogger.logE(this.TAG, "Could not take map snapshot because map is not ready yet.");
        return null;
    }

    private static final void renderFrameFinishedCallback$lambda$0(MapboxRenderer r12, RenderFrameFinished r22) {
        l.g(r12, "this$0");
        l.g(r22, "eventData");
        if (r22.getRenderMode() != RenderModeType.FULL) goto L8;
        r12.readyForSnapshot.set(true);
        Cancelable r13 = r12.renderFrameCancelable;
        if (r13 == null) goto L9;
        r13.cancel();
        return;
    L9:
        return;
    }

    private static final void snapshot$lambda$3$lambda$2(ReentrantLock r12, x r22, MapboxRenderer r32, boolean r42, Condition r52) {
        l.g(r12, "$lock");
        l.g(r22, "$snapshot");
        l.g(r32, "this$0");
        r12.lock();
        r22.f12981a = r32.performSnapshot(r42);     // Catch: Throwable -> L6
        r52.signal();     // Catch: Throwable -> L6
        r12.unlock();
        return;
    L6:
        th = move-exception;
        r12.unlock();
        throw th;
    }

    private static final void snapshot$lambda$4(MapView.OnSnapshotReady r12, MapboxRenderer r22, boolean r32) {
        l.g(r12, "$listener");
        l.g(r22, "this$0");
        r12.onSnapshotReady(r22.performSnapshot(r32));
    }

    public final void createRenderer() {
        NativeMapImpl r02 = this.map;
        if (r02 == null) goto L6;
        r02.createRenderer();
        return;
    }

    public final void destroyRenderer() {
        NativeMapImpl r02 = this.map;
        if (r02 == null) goto L5;
        r02.destroyRenderer();
    L5:
        PixelReader r03 = this.pixelReader;
        if (r03 == null) goto L8;
        r03.release();
    L8:
        this.pixelReader = null;
    }

    public final NativeMapImpl getMap$maps_sdk_release() {
        return this.map;
    }

    public final PixelReader getPixelReader$maps_sdk_release() {
        return this.pixelReader;
    }

    public final AtomicBoolean getReadyForSnapshot$maps_sdk_release() {
        return this.readyForSnapshot;
    }

    public final MapboxRenderThread getRenderThread$maps_sdk_release() {
        MapboxRenderThread r02 = this.renderThread;
        if (r02 == null) goto L5;
        return r02;
    L5:
        l.l("renderThread");
        throw null;
    }

    public final boolean getSnapshotLegacyModeEnabled$maps_sdk_release() {
        return this.snapshotLegacyModeEnabled;
    }

    public abstract MapboxWidgetRenderer getWidgetRenderer$maps_sdk_release();

    public final void onDestroy() {
        getWidgetRenderer$maps_sdk_release().cleanUpAllWidgets();
        getRenderThread$maps_sdk_release().destroy$maps_sdk_release();
        getRenderThread$maps_sdk_release().setFpsChangedListener$maps_sdk_release(null);
    }

    public final void onResume() {
        getRenderThread$maps_sdk_release().scheduleThreadServiceTypeReset();
    }

    public final void onStart() {
        getRenderThread$maps_sdk_release().resume();
        NativeMapImpl r02 = this.map;
        if (r02 == null) goto L5;
        Cancelable r03 = r02.subscribe(this.renderFrameFinishedCallback);
    L6:
        this.renderFrameCancelable = r03;
        return;
    L5:
        r03 = null;
        goto L6
    }

    public final void onStop() {
        getRenderThread$maps_sdk_release().pause();
        Cancelable r02 = this.renderFrameCancelable;
        if (r02 == null) goto L5;
        r02.cancel();
    L5:
        this.readyForSnapshot.set(false);
    }

    public final void onSurfaceChanged(int r32, int r42) {
        if (r32 == this.width) goto L5;
    L6:
        this.width = r32;
        this.height = r42;
        GLES20.glViewport(0, 0, r32, r42);
        NativeMapImpl r02 = this.map;
        if (r02 == null) goto L11;
        r02.setSize(new Size(r32, r42));
        return;
    L11:
        return;
    L5:
        if (r42 != this.height) goto L6;
    }

    public final void queueNonRenderEvent(Runnable r42) {
        l.g(r42, "runnable");
        getRenderThread$maps_sdk_release().queueRenderEvent(new RenderEvent(r42, false));
    }

    public final void queueRenderEvent(Runnable r42) {
        l.g(r42, "runnable");
        getRenderThread$maps_sdk_release().queueRenderEvent(new RenderEvent(r42, true));
    }

    public final void render() {
        NativeMapImpl r02 = this.map;
        if (r02 == null) goto L6;
        r02.render();
        return;
    }

    public final void resetThreadServiceType() {
        NativeMapImpl r02 = this.map;
        if (r02 == null) goto L6;
        r02.resetThreadServiceType();
        return;
    }

    @Override // com.mapbox.maps.MapClient
    public void scheduleRepaint() {
        getRenderThread$maps_sdk_release().queueRenderEvent(repaintRenderEvent);
    }

    public final synchronized void setMap(NativeMapImpl r22) {
        monitor-enter(this);
        l.g(r22, "map");     // Catch: Throwable -> L6
        this.map = r22;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final void setMap$maps_sdk_release(NativeMapImpl r12) {
        this.map = r12;
    }

    public final void setMaximumFps(int r42) {
        if (r42 > 0) goto L5;
        MapboxLogger.logE(this.TAG, "Maximum FPS could not be <= 0, ignoring " + r42 + " value.");
        return;
    L5:
        getRenderThread$maps_sdk_release().setUserRefreshRate(r42);
    }

    public final synchronized void setOnFpsChangedListener(OnFpsChangedListener r22) {
        monitor-enter(this);
        l.g(r22, "listener");     // Catch: Throwable -> L6
        getRenderThread$maps_sdk_release().setFpsChangedListener$maps_sdk_release(r22);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final void setPixelReader$maps_sdk_release(PixelReader r12) {
        this.pixelReader = r12;
    }

    public final void setReadyForSnapshot$maps_sdk_release(AtomicBoolean r22) {
        l.g(r22, "<set-?>");
        this.readyForSnapshot = r22;
    }

    public final void setRenderThread$maps_sdk_release(MapboxRenderThread r22) {
        l.g(r22, "<set-?>");
        this.renderThread = r22;
    }

    public final void setSnapshotLegacyModeEnabled$maps_sdk_release(boolean r12) {
        this.snapshotLegacyModeEnabled = r12;
    }

    public final Bitmap snapshot() {
        if (this.readyForSnapshot.get() == true) goto L6;
        MapboxLogger.logE(this.TAG, "Could not take map snapshot because map is not ready yet.");
        return null;
    L6:
        final ReentrantLock r02 = new ReentrantLock();
        final Condition r7 = r02.newCondition();
        final boolean r52 = this.snapshotLegacyModeEnabled;
        r02.lock();
        final x r8 = new x();     // Catch: Throwable -> L10
        getRenderThread$maps_sdk_release().queueRenderEvent(new RenderEvent(new d(r02, r8, this, r52, r7), true));     // Catch: Throwable -> L10
        r7.await(1, TimeUnit.SECONDS);     // Catch: Throwable -> L10
        Bitmap r12 = (Bitmap) r8.f12981a;     // Catch: Throwable -> L10
        r02.unlock();
        return r12;
    L10:
        th = move-exception;
        r02.unlock();
        throw th;
    }

    public final void snapshot(final MapView.OnSnapshotReady r52) {
        l.g(r52, "listener");
        if (this.readyForSnapshot.get() == true) goto L5;
        MapboxLogger.logE(this.TAG, "Could not take map snapshot because map is not ready yet.");
        r52.onSnapshotReady(null);
        return;
    L5:
        final boolean r02 = this.snapshotLegacyModeEnabled;
        getRenderThread$maps_sdk_release().queueRenderEvent(new RenderEvent(new e(r52, this, r02), true));
    }
}
