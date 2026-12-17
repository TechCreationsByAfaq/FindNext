package com.mapbox.maps.renderer;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import com.mapbox.maps.ContextMode;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class MapboxTextureViewRenderer extends MapboxRenderer implements TextureView.SurfaceTextureListener {
    private final MapboxWidgetRenderer widgetRenderer;

    public MapboxTextureViewRenderer(TextureView r9, int r10, ContextMode r11, String r12) {
        l.g(r9, "textureView");
        l.g(r11, "contextMode");
        l.g(r12, "mapName");
        super(r12);
        MapboxWidgetRenderer r32 = new MapboxWidgetRenderer(r10, r12);
        this.widgetRenderer = r32;
        setRenderThread$maps_sdk_release(new MapboxRenderThread(this, r32, true, r10, r11, r12));
        r9.setOpaque(false);
        r9.setSurfaceTextureListener(this);
    }

    @Override // com.mapbox.maps.renderer.MapboxRenderer
    public MapboxWidgetRenderer getWidgetRenderer$maps_sdk_release() {
        return this.widgetRenderer;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture r32, int r42, int r52) {
        l.g(r32, "surfaceTexture");
        getRenderThread$maps_sdk_release().onSurfaceCreated(new Surface(r32), r42, r52);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture r22) {
        l.g(r22, "surface");
        getRenderThread$maps_sdk_release().onSurfaceDestroyed();
        r22.release();
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture r22, int r32, int r42) {
        l.g(r22, "surface");
        getRenderThread$maps_sdk_release().onSurfaceSizeChanged(r32, r42);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture r22) {
        l.g(r22, "surface");
    }

    public MapboxTextureViewRenderer(MapboxRenderThread r42) {
        l.g(r42, "renderThread");
        super("");
        this.widgetRenderer = new MapboxWidgetRenderer(1, "");
        setRenderThread$maps_sdk_release(r42);
    }
}
