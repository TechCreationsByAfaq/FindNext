package com.mapbox.geojson;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.mapbox.geojson.gson.GeoJsonAdapterFactory;
import com.mapbox.geojson.shifter.CoordinateShifterManager;
import java.util.List;

/* loaded from: classes.dex */
public final class Point implements CoordinateContainer<List<Double>> {
    private static final String TYPE = "Point";
    private final BoundingBox bbox;
    private final List<Double> coordinates;
    private final String type;

    public static final class GsonTypeAdapter extends BaseGeometryTypeAdapter<Point, List<Double>> {
        public GsonTypeAdapter(Gson r22) {
            super(r22, new ListOfDoublesCoordinatesTypeAdapter());
        }

        @Override // com.mapbox.geojson.BaseGeometryTypeAdapter
        public /* bridge */ /* synthetic */ CoordinateContainer<List<Double>> createCoordinateContainer(String r12, BoundingBox r22, List<Double> r32) {
            return createCoordinateContainer2(r12, r22, r32);
        }

        @Override // com.google.gson.TypeAdapter
        public /* bridge */ /* synthetic */ Object read(JsonReader r12) {
            return read(r12);
        }

        @Override // com.google.gson.TypeAdapter
        public /* bridge */ /* synthetic */ void write(JsonWriter r12, Object r22) {
            write(r12, (Point) r22);
        }

        /* renamed from: createCoordinateContainer, reason: avoid collision after fix types in other method */
        public CoordinateContainer<List<Double>> createCoordinateContainer2(String r22, BoundingBox r32, List<Double> r42) {
            if (r22 != null) goto L6;
            r22 = Point.TYPE;
        L6:
            return new Point(r22, r32, r42);
        }

        @Override // com.google.gson.TypeAdapter
        public Point read(JsonReader r12) {
            return (Point) readCoordinateContainer(r12);
        }

        public void write(JsonWriter r12, Point r22) {
            writeCoordinateContainer(r12, r22);
        }
    }

    public Point(String r12, BoundingBox r22, List<Double> r32) {
        if (r12 == null) goto L13;
        this.type = r12;
        this.bbox = r22;
        if (r32 == null) goto L11;
        if (r32.size() == 0) goto L11;
        this.coordinates = r32;
        return;
    L11:
        throw new NullPointerException("Null coordinates");
    L13:
        throw new NullPointerException("Null type");
    }

    public static Point fromJson(String r22) {
        GsonBuilder r02 = new GsonBuilder();
        r02.registerTypeAdapterFactory(GeoJsonAdapterFactory.create());
        return (Point) r02.create().fromJson(r22, Point.class);
    }

    public static Point fromLngLat(double r12, double r32) {
        return new Point(TYPE, null, CoordinateShifterManager.getCoordinateShifter().shiftLonLat(r12, r32));
    }

    public static TypeAdapter<Point> typeAdapter(Gson r12) {
        return new GsonTypeAdapter(r12);
    }

    public double altitude() {
        if (coordinates2().size() >= 3) goto L7;
        return Double.NaN;
    L7:
        return coordinates2().get(2).doubleValue();
    }

    @Override // com.mapbox.geojson.GeoJson
    public BoundingBox bbox() {
        return this.bbox;
    }

    @Override // com.mapbox.geojson.CoordinateContainer
    public /* bridge */ /* synthetic */ List<Double> coordinates() {
        return coordinates2();
    }

    public boolean equals(Object r52) {
        if (r52 != this) goto L6;
        return true;
    L6:
        if ((r52 instanceof Point) == false) goto L21;
        Point r53 = (Point) r52;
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

    public boolean hasAltitude() {
        return !Double.isNaN(altitude());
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

    public double latitude() {
        return coordinates2().get(1).doubleValue();
    }

    public double longitude() {
        return coordinates2().get(0).doubleValue();
    }

    @Override // com.mapbox.geojson.GeoJson
    public String toJson() {
        GsonBuilder r02 = new GsonBuilder();
        r02.registerTypeAdapterFactory(GeoJsonAdapterFactory.create());
        return r02.create().toJson(this);
    }

    public String toString() {
        return "Point{type=" + this.type + ", bbox=" + this.bbox + ", coordinates=" + this.coordinates + "}";
    }

    @Override // com.mapbox.geojson.GeoJson
    public String type() {
        return this.type;
    }

    @Override // com.mapbox.geojson.CoordinateContainer
    /* renamed from: coordinates, reason: avoid collision after fix types in other method */
    public List<Double> coordinates2() {
        return this.coordinates;
    }

    public static Point fromLngLat(double r12, double r32, BoundingBox r52) {
        return new Point(TYPE, r52, CoordinateShifterManager.getCoordinateShifter().shiftLonLat(r12, r32));
    }

    public static Point fromLngLat(double r7, double r9, double r11) {
        return new Point(TYPE, null, CoordinateShifterManager.getCoordinateShifter().shiftLonLatAlt(r7, r9, r11));
    }

    public static Point fromLngLat(double r7, double r9, double r11, BoundingBox r13) {
        return new Point(TYPE, r13, CoordinateShifterManager.getCoordinateShifter().shiftLonLatAlt(r7, r9, r11));
    }

    public static Point fromLngLat(double[] r10) {
        if (r10.length != 2) goto L7;
        return fromLngLat(r10[0], r10[1]);
    L7:
        if (r10.length > 2) goto L9;
        return null;
    L9:
        return fromLngLat(r10[0], r10[1], r10[2]);
    }
}
