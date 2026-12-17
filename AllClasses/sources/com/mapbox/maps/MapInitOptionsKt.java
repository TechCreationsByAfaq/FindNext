package com.mapbox.maps;

import android.content.Context;
import com.mapbox.maps.GlyphsRasterizationOptions;
import com.mapbox.maps.MapOptions;

/* loaded from: classes.dex */
public final class MapInitOptionsKt {
    public static final MapOptions.Builder applyDefaultParams(MapOptions.Builder r12, Context r22) {
        kotlin.jvm.internal.l.g(r12, "<this>");
        kotlin.jvm.internal.l.g(r22, "context");
        return applyDefaultParams(r12, r22.getResources().getDisplayMetrics().density);
    }

    public static final MapOptions.Builder applyDefaultParams(MapOptions.Builder r32, float r42) {
        kotlin.jvm.internal.l.g(r32, "<this>");
        r32.glyphsRasterizationOptions(new GlyphsRasterizationOptions.Builder().rasterizationMode(GlyphsRasterizationMode.IDEOGRAPHS_RASTERIZED_LOCALLY).fontFamily(FontUtils.INSTANCE.extractValidFont(null)).build());
        r32.pixelRatio(r42);
        r32.constrainMode(ConstrainMode.HEIGHT_ONLY);
        r32.contextMode(ContextMode.UNIQUE);
        r32.orientation(NorthOrientation.UPWARDS);
        r32.viewportMode(ViewportMode.DEFAULT);
        r32.crossSourceCollisions(Boolean.TRUE);
        return r32;
    }
}
