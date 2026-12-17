package com.mapbox.maps.renderer;

/* loaded from: classes.dex */
public final class MapboxRenderThread$fpsChangedListener$2$1 implements Runnable {
    final /* synthetic */ OnFpsChangedListener $new;
    final /* synthetic */ MapboxRenderThread this$0;

    public MapboxRenderThread$fpsChangedListener$2$1(MapboxRenderThread r12, OnFpsChangedListener r22) {
        this.this$0 = r12;
        this.$new = r22;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MapboxRenderThread.access$getFpsManager$p(this.this$0).setFpsChangedListener$maps_sdk_release(this.$new);
    }
}
