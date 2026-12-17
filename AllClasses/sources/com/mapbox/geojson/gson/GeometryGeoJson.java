package com.mapbox.geojson.gson;

import com.google.gson.GsonBuilder;
import com.mapbox.geojson.Geometry;
import com.mapbox.geojson.GeometryAdapterFactory;

/* loaded from: classes.dex */
public class GeometryGeoJson {
    public GeometryGeoJson() {
    }

    public static Geometry fromJson(String r22) {
        GsonBuilder r02 = new GsonBuilder();
        r02.registerTypeAdapterFactory(GeoJsonAdapterFactory.create());
        r02.registerTypeAdapterFactory(GeometryAdapterFactory.create());
        return (Geometry) r02.create().fromJson(r22, Geometry.class);
    }
}
