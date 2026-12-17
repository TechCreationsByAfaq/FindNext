package com.mapbox.geojson;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.mapbox.geojson.gson.GeoJsonAdapterFactory;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class MultiPoint implements CoordinateContainer<List<Point>> {
    private static final String TYPE = "MultiPoint";
    private final BoundingBox bbox;
    private final List<Point> coordinates;
    private final String type;

    public static final class GsonTypeAdapter extends BaseGeometryTypeAdapter<MultiPoint, List<Point>> {
        public GsonTypeAdapter(Gson r22) {
            super(r22, new ListOfPointCoordinatesTypeAdapter());
        }

        @Override // com.mapbox.geojson.BaseGeometryTypeAdapter
        public /* bridge */ /* synthetic */ CoordinateContainer<List<Point>> createCoordinateContainer(String r12, BoundingBox r22, List<Point> r32) {
            return createCoordinateContainer2(r12, r22, r32);
        }

        @Override // com.google.gson.TypeAdapter
        public /* bridge */ /* synthetic */ Object read(JsonReader r12) {
            return read(r12);
        }

        @Override // com.google.gson.TypeAdapter
        public /* bridge */ /* synthetic */ void write(JsonWriter r12, Object r22) {
            write(r12, (MultiPoint) r22);
        }

        /* renamed from: createCoordinateContainer, reason: avoid collision after fix types in other method */
        public CoordinateContainer<List<Point>> createCoordinateContainer2(String r22, BoundingBox r32, List<Point> r42) {
            if (r22 != null) goto L6;
            r22 = MultiPoint.TYPE;
        L6:
            return new MultiPoint(r22, r32, r42);
        }

        @Override // com.google.gson.TypeAdapter
        public MultiPoint read(JsonReader r12) {
            return (MultiPoint) readCoordinateContainer(r12);
        }

        public void write(JsonWriter r12, MultiPoint r22) {
            writeCoordinateContainer(r12, r22);
        }
    }

    public MultiPoint(String r12, BoundingBox r22, List<Point> r32) {
        if (r12 == null) goto L11;
        this.type = r12;
        this.bbox = r22;
        if (r32 == null) goto L9;
        this.coordinates = r32;
        return;
    L9:
        throw new NullPointerException("Null coordinates");
    L11:
        throw new NullPointerException("Null type");
    }

    public static MultiPoint fromJson(String r22) {
        GsonBuilder r02 = new GsonBuilder();
        r02.registerTypeAdapterFactory(GeoJsonAdapterFactory.create());
        return (MultiPoint) r02.create().fromJson(r22, MultiPoint.class);
    }

    public static MultiPoint fromLngLats(List<Point> r32) {
        return new MultiPoint(TYPE, null, r32);
    }

    public static TypeAdapter<MultiPoint> typeAdapter(Gson r12) {
        return new GsonTypeAdapter(r12);
    }

    @Override // com.mapbox.geojson.GeoJson
    public BoundingBox bbox() {
        return this.bbox;
    }

    @Override // com.mapbox.geojson.CoordinateContainer
    public /* bridge */ /* synthetic */ List<Point> coordinates() {
        return coordinates2();
    }

    public boolean equals(Object r52) {
        if (r52 != this) goto L6;
        return true;
    L6:
        if ((r52 instanceof MultiPoint) == false) goto L21;
        MultiPoint r53 = (MultiPoint) r52;
        if (this.type.equals(r53.type()) == false) goto L20;
        BoundingBox r12 = this.bbox;
        if (r12 != null) goto L15;
        if (r53.bbox() != null) goto L20;
    L17:
        if (this.coordinates.equals(r53.coordinates2()) == false) goto L20;
        return true;
    L15:
        if (r12.equals(r53.bbox()) == true) goto L17;
    L20:
        return false;
    L21:
        return false;
    }

    public int hashCode() {
        int r02 = (this.type.hashCode() ^ 1000003) * 1000003;
        BoundingBox r22 = this.bbox;
        if (r22 != null) goto L5;
        int r23 = 0;
    L7:
        return ((r02 ^ r23) * 1000003) ^ this.coordinates.hashCode();
    L5:
        r23 = r22.hashCode();
        goto L7
    }

    @Override // com.mapbox.geojson.GeoJson
    public String toJson() {
        GsonBuilder r02 = new GsonBuilder();
        r02.registerTypeAdapterFactory(GeoJsonAdapterFactory.create());
        return r02.create().toJson(this);
    }

    public String toString() {
        return "MultiPoint{type=" + this.type + ", bbox=" + this.bbox + ", coordinates=" + this.coordinates + "}";
    }

    @Override // com.mapbox.geojson.GeoJson
    public String type() {
        return this.type;
    }

    public static MultiPoint fromLngLats(List<Point> r22, BoundingBox r32) {
        return new MultiPoint(TYPE, r32, r22);
    }

    @Override // com.mapbox.geojson.CoordinateContainer
    /* renamed from: coordinates, reason: avoid collision after fix types in other method */
    public List<Point> coordinates2() {
        return this.coordinates;
    }

    public static MultiPoint fromLngLats(double[][] r32) {
        ArrayList r02 = new ArrayList(r32.length);
        int r12 = 0;
    L4:
        if (r12 >= r32.length) goto L7;
        r02.add(Point.fromLngLat(r32[r12]));
        r12 = r12 + 1;
        goto L4
    L7:
        return new MultiPoint(TYPE, null, r02);
    }
}
