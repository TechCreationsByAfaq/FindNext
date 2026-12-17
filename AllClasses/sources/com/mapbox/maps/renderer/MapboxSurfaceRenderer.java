package com.mapbox.maps.renderer;

import android.view.Surface;
import com.mapbox.maps.ContextMode;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public class MapboxSurfaceRenderer extends MapboxRenderer {
    private boolean createSurface;
    private final MapboxWidgetRenderer widgetRenderer;

    public MapboxSurfaceRenderer(int r9, ContextMode r10, String r11) {
        l.g(r10, "contextMode");
        l.g(r11, "mapName");
        super(r11);
        this.widgetRenderer = new MapboxWidgetRenderer(r9, r11);
        setRenderThread$maps_sdk_release(new MapboxRenderThread(this, getWidgetRenderer$maps_sdk_release(), false, r9, r10, r11));
    }

    @Override // com.mapbox.maps.renderer.MapboxRenderer
    public MapboxWidgetRenderer getWidgetRenderer$maps_sdk_release() {
        return this.widgetRenderer;
    }

    public final void surfaceChanged(Surface r22, int r32, int r42) {
        l.g(r22, "surface");
        if (this.createSurface == false) goto L5;
        getRenderThread$maps_sdk_release().onSurfaceCreated(r22, r32, r42);
        this.createSurface = false;
    L5:
        getRenderThread$maps_sdk_release().onSurfaceSizeChanged(r32, r42);
    }

    public final void surfaceCreated() {
        this.createSurface = true;
    }

    public final void surfaceDestroyed() {
        getRenderThread$maps_sdk_release().onSurfaceDestroyed();
    }

    public MapboxSurfaceRenderer(MapboxRenderThread r42) {
        l.g(r42, "renderThread");
        super("");
        this.widgetRenderer = new MapboxWidgetRenderer(1, "");
        setRenderThread$maps_sdk_release(r42);
    }
}
