package com.mapbox.maps;

import com.mapbox.geojson.Point;

/* loaded from: classes.dex */
public interface ElevationData {
    Double getElevation(Point r12);

    double getTerrainExaggeration();
}
