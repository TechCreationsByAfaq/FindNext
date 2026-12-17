package com.mapbox.maps.renderer;

import android.view.Surface;
import android.view.SurfaceHolder;
import com.mapbox.maps.ContextMode;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class MapboxSurfaceHolderRenderer extends MapboxSurfaceRenderer implements SurfaceHolder.Callback {
    public MapboxSurfaceHolderRenderer(SurfaceHolder r22, int r32, ContextMode r42, String r52) {
        l.g(r22, "surfaceHolder");
        l.g(r42, "contextMode");
        l.g(r52, "mapName");
        super(r32, r42, r52);
        r22.addCallback(this);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder r12, int r22, int r32, int r42) {
        l.g(r12, "holder");
        Surface r13 = r12.getSurface();
        l.f(r13, "holder.surface");
        surfaceChanged(r13, r32, r42);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder r22) {
        l.g(r22, "holder");
        surfaceCreated();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder r22) {
        l.g(r22, "holder");
        surfaceDestroyed();
    }

    public MapboxSurfaceHolderRenderer(MapboxRenderThread r22) {
        l.g(r22, "renderThread");
        super(r22);
    }
}
