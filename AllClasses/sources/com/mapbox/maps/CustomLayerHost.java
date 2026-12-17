package com.mapbox.maps;

/* loaded from: classes.dex */
public interface CustomLayerHost {
    void contextLost();

    void deinitialize();

    void initialize();

    CustomLayerRenderConfiguration prerender(CustomLayerRenderParameters r12);

    void render(CustomLayerRenderParameters r12);

    void renderToTile(CanonicalTileID r12);
}
