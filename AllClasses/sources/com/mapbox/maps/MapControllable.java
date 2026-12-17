package com.mapbox.maps;

import android.graphics.Bitmap;
import android.view.MotionEvent;
import com.mapbox.maps.MapView;
import com.mapbox.maps.MapboxLifecycleObserver;
import com.mapbox.maps.renderer.OnFpsChangedListener;
import com.mapbox.maps.renderer.RenderThreadStatsRecorder;
import com.mapbox.maps.renderer.RendererSetupErrorListener;
import com.mapbox.maps.renderer.widget.Widget;

/* loaded from: classes.dex */
public interface MapControllable extends MapboxLifecycleObserver {

    public static final class DefaultImpls {
        public static void onResume(MapControllable r02) {
            MapboxLifecycleObserver.DefaultImpls.onResume(r02);
        }

        public static /* synthetic */ void queueEvent$default(MapControllable r02, Runnable r12, boolean r22, int r32, Object r42) {
            if (r42 != null) goto L9;
            if ((r32 & 2) == 0) goto L6;
            r22 = true;
        L6:
            r02.queueEvent(r12, r22);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: queueEvent");
        }
    }

    void addRendererSetupErrorListener(RendererSetupErrorListener r12);

    void addWidget(Widget r12);

    MapboxMap getMapboxMap();

    boolean onGenericMotionEvent(MotionEvent r12);

    void onSizeChanged(int r12, int r22);

    boolean onTouchEvent(MotionEvent r12);

    void queueEvent(Runnable r12, boolean r22);

    void removeRendererSetupErrorListener(RendererSetupErrorListener r12);

    boolean removeWidget(Widget r12);

    void setMaximumFps(int r12);

    void setOnFpsChangedListener(OnFpsChangedListener r12);

    void setRenderThreadStatsRecorder(RenderThreadStatsRecorder r12);

    Bitmap snapshot();

    void snapshot(MapView.OnSnapshotReady r12);
}
