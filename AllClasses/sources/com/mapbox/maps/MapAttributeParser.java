package com.mapbox.maps;

import android.content.res.TypedArray;
import com.mapbox.maps.GlyphsRasterizationOptions;
import com.mapbox.maps.MapOptions;

/* loaded from: classes.dex */
public final class MapAttributeParser {
    private static final int CONSTRAIN_MODE_HEIGHT_ONLY = 1;
    private static final int IDEOGRAPHS_RASTERIZED_LOCALLY = 1;
    public static final MapAttributeParser INSTANCE = null;
    private static final int NO_GLYPHS_RASTERIZED_LOCALLY = 0;

    static {
        INSTANCE = new MapAttributeParser();
    }

    private MapAttributeParser() {
    }

    public static /* synthetic */ MapOptions parseMapOptions$default(MapAttributeParser r02, TypedArray r12, float r22, int r32, Object r42) {
        if ((r32 & 2) == 0) goto L6;
        r22 = 1.0f;
    L6:
        return r02.parseMapOptions(r12, r22);
    }

    public final MapOptions parseMapOptions(TypedArray r10, float r11) {
        kotlin.jvm.internal.l.g(r10, "attrs");
        int r02 = r10.getInt(R.styleable.mapbox_MapView_mapbox_mapContextMode, 0);
        int r22 = r10.getInt(R.styleable.mapbox_MapView_mapbox_mapConstrainMode, 1);
        int r42 = r10.getInt(R.styleable.mapbox_MapView_mapbox_mapOrientation, 0);
        int r52 = r10.getInt(R.styleable.mapbox_MapView_mapbox_mapGlyphRasterizationMode, 1);
        if (r52 == 0) goto L5;
        String r6 = FontUtils.INSTANCE.extractValidFont(r10.getString(R.styleable.mapbox_MapView_mapbox_mapFontFamily));
    L6:
        int r12 = r10.getInt(R.styleable.mapbox_MapView_mapbox_mapViewportMode, 0);
        MapOptions r102 = new MapOptions.Builder().contextMode(ContextMode.values()[r02]).constrainMode(ConstrainMode.values()[r22]).viewportMode(ViewportMode.values()[r12]).orientation(NorthOrientation.values()[r42]).crossSourceCollisions(Boolean.valueOf(r10.getBoolean(R.styleable.mapbox_MapView_mapbox_mapCrossSourceCollisionsEnabled, true))).pixelRatio(r10.getFloat(R.styleable.mapbox_MapView_mapbox_mapPixelRatio, r11)).glyphsRasterizationOptions(new GlyphsRasterizationOptions.Builder().rasterizationMode(GlyphsRasterizationMode.values()[r52]).fontFamily(r6).build()).build();
        kotlin.jvm.internal.l.f(r102, "Builder()\n      .context…()\n      )\n      .build()");
        return r102;
    L5:
        r6 = null;
        goto L6
    }
}
