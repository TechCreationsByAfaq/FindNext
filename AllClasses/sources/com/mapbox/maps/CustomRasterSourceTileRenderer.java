package com.mapbox.maps;

/* loaded from: classes.dex */
public interface CustomRasterSourceTileRenderer {
    void contextLost();

    void deinitialize();

    void initialize();

    boolean isTileRenderable(CanonicalTileID r12, CustomRasterSourceTileStatus r22);

    void prerender(CustomLayerRenderParameters r12);

    void renderToTile(CanonicalTileID r12);
}
