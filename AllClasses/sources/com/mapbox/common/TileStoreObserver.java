package com.mapbox.common;

import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.Value;
import com.mapbox.geojson.Geometry;

/* loaded from: classes.dex */
public interface TileStoreObserver {
    void onRegionGeometryChanged(String r12, Geometry r22);

    void onRegionLoadFinished(String r12, Expected<TileRegionError, TileRegion> r22);

    void onRegionLoadProgress(String r12, TileRegionLoadProgress r22);

    void onRegionMetadataChanged(String r12, Value r22);

    void onRegionRemoved(String r12);
}
