package com.mapbox.common;

import com.mapbox.bindgen.Expected;
import java.util.List;

/* loaded from: classes.dex */
public interface TileRegionsCallback {
    void run(Expected<TileRegionError, List<TileRegion>> r12);
}
