package com.mapbox.geojson.gson;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import com.mapbox.geojson.BoundingBox;
import com.mapbox.geojson.Feature;
import com.mapbox.geojson.FeatureCollection;
import com.mapbox.geojson.GeometryCollection;
import com.mapbox.geojson.LineString;
import com.mapbox.geojson.MultiLineString;
import com.mapbox.geojson.MultiPoint;
import com.mapbox.geojson.MultiPolygon;
import com.mapbox.geojson.Point;
import com.mapbox.geojson.Polygon;

/* loaded from: classes.dex */
public abstract class GeoJsonAdapterFactory implements TypeAdapterFactory {

    public static final class GeoJsonAdapterFactoryIml extends GeoJsonAdapterFactory {
        public GeoJsonAdapterFactoryIml() {
        }

        @Override // com.google.gson.TypeAdapterFactory
        public <T> TypeAdapter<T> create(Gson r22, TypeToken<T> r32) {
            Class<? super T> r33 = r32.getRawType();
            if (BoundingBox.class.isAssignableFrom(r33) == false) goto L7;
            return (TypeAdapter<T>) BoundingBox.typeAdapter(r22);
        L7:
            if (Feature.class.isAssignableFrom(r33) == false) goto L11;
            return (TypeAdapter<T>) Feature.typeAdapter(r22);
        L11:
            if (FeatureCollection.class.isAssignableFrom(r33) == false) goto L15;
            return (TypeAdapter<T>) FeatureCollection.typeAdapter(r22);
        L15:
            if (GeometryCollection.class.isAssignableFrom(r33) == false) goto L19;
            return (TypeAdapter<T>) GeometryCollection.typeAdapter(r22);
        L19:
            if (LineString.class.isAssignableFrom(r33) == false) goto L23;
            return (TypeAdapter<T>) LineString.typeAdapter(r22);
        L23:
            if (MultiLineString.class.isAssignableFrom(r33) == false) goto L27;
            return (TypeAdapter<T>) MultiLineString.typeAdapter(r22);
        L27:
            if (MultiPoint.class.isAssignableFrom(r33) == false) goto L31;
            return (TypeAdapter<T>) MultiPoint.typeAdapter(r22);
        L31:
            if (MultiPolygon.class.isAssignableFrom(r33) == false) goto L35;
            return (TypeAdapter<T>) MultiPolygon.typeAdapter(r22);
        L35:
            if (Polygon.class.isAssignableFrom(r33) == false) goto L39;
            return (TypeAdapter<T>) Polygon.typeAdapter(r22);
        L39:
            if (Point.class.isAssignableFrom(r33) == true) goto L41;
            return null;
        L41:
            return (TypeAdapter<T>) Point.typeAdapter(r22);
        }
    }

    public GeoJsonAdapterFactory() {
    }

    public static TypeAdapterFactory create() {
        return new GeoJsonAdapterFactoryIml();
    }
}
