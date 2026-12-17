package com.mapbox.maps.loader;

import W1.b;
import com.mapbox.common.BaseMapboxInitializer;

/* loaded from: classes.dex */
public class MapboxMapsInitializer extends BaseMapboxInitializer<MapboxMaps> {
    public MapboxMapsInitializer() {
    }

    @Override // com.mapbox.common.BaseMapboxInitializer
    public Class<? extends b> getInitializerClass() {
        return MapboxMapsInitializerImpl.class;
    }
}
