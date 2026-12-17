package com.mapbox.geojson;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.mapbox.geojson.exception.GeoJsonException;
import com.mapbox.geojson.gson.GeoJsonAdapterFactory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class Polygon implements CoordinateContainer<List<List<Point>>> {
    private static final String TYPE = "Polygon";
    private final BoundingBox bbox;
    private final List<List<Point>> coordinates;
    private final String type;

    public static final class GsonTypeAdapter extends BaseGeometryTypeAdapter<Polygon, List<List<Point>>> {
        public GsonTypeAdapter(Gson r22) {
            super(r22, new ListOfListOfPointCoordinatesTypeAdapter());
        }

        @Override // com.mapbox.geojson.BaseGeometryTypeAdapter
        public /* bridge */ /* synthetic */ CoordinateContainer<List<List<Point>>> createCoordinateContainer(String r12, BoundingBox r22, List<List<Point>> r32) {
            return createCoordinateContainer2(r12, r22, r32);
        }

        @Override // com.google.gson.TypeAdapter
        public /* bridge */ /* synthetic */ Object read(JsonReader r12) {
            return read(r12);
        }

        @Override // com.google.gson.TypeAdapter
        public /* bridge */ /* synthetic */ void write(JsonWriter r12, Object r22) {
            write(r12, (Polygon) r22);
        }

        /* renamed from: createCoordinateContainer, reason: avoid collision after fix types in other method */
        public CoordinateContainer<List<List<Point>>> createCoordinateContainer2(String r22, BoundingBox r32, List<List<Point>> r42) {
            if (r22 != null) goto L6;
            r22 = Polygon.TYPE;
        L6:
            return new Polygon(r22, r32, r42);
        }

        @Override // com.google.gson.TypeAdapter
        public Polygon read(JsonReader r12) {
            return (Polygon) readCoordinateContainer(r12);
        }

        public void write(JsonWriter r12, Polygon r22) {
            writeCoordinateContainer(r12, r22);
        }
    }

    public Polygon(String r12, BoundingBox r22, List<List<Point>> r32) {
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

    public static Polygon fromJson(String r22) {
        GsonBuilder r02 = new GsonBuilder();
        r02.registerTypeAdapterFactory(GeoJsonAdapterFactory.create());
        return (Polygon) r02.create().fromJson(r22, Polygon.class);
    }

    public static Polygon fromLngLats(List<List<Point>> r32) {
        return new Polygon(TYPE, null, r32);
    }

    public static Polygon fromOuterInner(LineString r52, LineString... r6) {
        isLinearRing(r52);
        ArrayList r02 = new ArrayList();
        r02.add(r52.coordinates2());
        if (r6 == null) goto L5;
        int r22 = r6.length;
        int r32 = 0;
    L7:
        if (r32 >= r22) goto L10;
        LineString r42 = r6[r32];
        isLinearRing(r42);
        r02.add(r42.coordinates2());
        r32 = r32 + 1;
        goto L7
    L10:
        return new Polygon(TYPE, null, r02);
    L5:
        return new Polygon(TYPE, null, r02);
    }

    private static boolean isLinearRing(LineString r32) {
        if (r32.coordinates2().size() < 4) goto L10;
        if (r32.coordinates2().get(0).equals(r32.coordinates2().get(r32.coordinates2().size() - 1)) == false) goto L8;
        return true;
    L8:
        throw new GeoJsonException("LinearRings require first and last coordinate to be identical.");
    L10:
        throw new GeoJsonException("LinearRings need to be made up of 4 or more coordinates.");
    }

    public static TypeAdapter<Polygon> typeAdapter(Gson r12) {
        return new GsonTypeAdapter(r12);
    }

    @Override // com.mapbox.geojson.GeoJson
    public BoundingBox bbox() {
        return this.bbox;
    }

    @Override // com.mapbox.geojson.CoordinateContainer
    public /* bridge */ /* synthetic */ List<List<Point>> coordinates() {
        return coordinates2();
    }

    public boolean equals(Object r52) {
        if (r52 != this) goto L6;
        return true;
    L6:
        if ((r52 instanceof Polygon) == false) goto L21;
        Polygon r53 = (Polygon) r52;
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

    public List<LineString> inner() {
        List<List<Point>> r02 = coordinates2();
        if (r02.size() <= 1) goto L5;
        ArrayList r12 = new ArrayList(r02.size() - 1);
        Iterator<List<Point>> r03 = r02.subList(1, r02.size()).iterator();
    L8:
        if (r03.hasNext() == false) goto L10;
        r12.add(LineString.fromLngLats(r03.next()));
        goto L8
    L10:
        return r12;
    L5:
        return new ArrayList(0);
    }

    public LineString outer() {
        return LineString.fromLngLats(coordinates2().get(0));
    }

    @Override // com.mapbox.geojson.GeoJson
    public String toJson() {
        GsonBuilder r02 = new GsonBuilder();
        r02.registerTypeAdapterFactory(GeoJsonAdapterFactory.create());
        return r02.create().toJson(this);
    }

    public String toString() {
        return "Polygon{type=" + this.type + ", bbox=" + this.bbox + ", coordinates=" + this.coordinates + "}";
    }

    @Override // com.mapbox.geojson.GeoJson
    public String type() {
        return this.type;
    }

    public static Polygon fromLngLats(List<List<Point>> r22, BoundingBox r32) {
        return new Polygon(TYPE, r32, r22);
    }

    @Override // com.mapbox.geojson.CoordinateContainer
    /* renamed from: coordinates, reason: avoid collision after fix types in other method */
    public List<List<Point>> coordinates2() {
        return this.coordinates;
    }

    public static Polygon fromLngLats(double[][][] r9) {
        ArrayList r02 = new ArrayList(r9.length);
        int r12 = r9.length;
        int r32 = 0;
    L3:
        if (r32 >= r12) goto L9;
        double[][] r42 = r9[r32];
        ArrayList r52 = new ArrayList(r42.length);
        int r6 = r42.length;
        int r7 = 0;
    L5:
        if (r7 >= r6) goto L7;
        r52.add(Point.fromLngLat(r42[r7]));
        r7 = r7 + 1;
        goto L5
    L7:
        r02.add(r52);
        r32 = r32 + 1;
        goto L3
    L9:
        return new Polygon(TYPE, null, r02);
    }

    public static Polygon fromOuterInner(LineString r42, BoundingBox r52, LineString... r6) {
        isLinearRing(r42);
        ArrayList r02 = new ArrayList();
        r02.add(r42.coordinates2());
        if (r6 == null) goto L5;
        int r12 = r6.length;
        int r22 = 0;
    L7:
        if (r22 >= r12) goto L10;
        LineString r32 = r6[r22];
        isLinearRing(r32);
        r02.add(r32.coordinates2());
        r22 = r22 + 1;
        goto L7
    L10:
        return new Polygon(TYPE, r52, r02);
    L5:
        return new Polygon(TYPE, r52, r02);
    }

    public static Polygon fromOuterInner(LineString r32, List<LineString> r42) {
        isLinearRing(r32);
        ArrayList r02 = new ArrayList();
        r02.add(r32.coordinates2());
        if (r42 == null) goto L14;
        if (r42.isEmpty() == true) goto L14;
        Iterator<LineString> r43 = r42.iterator();
    L9:
        if (r43.hasNext() == false) goto L12;
        LineString r22 = r43.next();
        isLinearRing(r22);
        r02.add(r22.coordinates2());
        goto L9
    L12:
        return new Polygon(TYPE, null, r02);
    L14:
        return new Polygon(TYPE, null, r02);
    }

    public static Polygon fromOuterInner(LineString r22, BoundingBox r32, List<LineString> r42) {
        isLinearRing(r22);
        ArrayList r02 = new ArrayList();
        r02.add(r22.coordinates2());
        if (r42 == null) goto L5;
        Iterator<LineString> r43 = r42.iterator();
    L8:
        if (r43.hasNext() == false) goto L11;
        LineString r12 = r43.next();
        isLinearRing(r12);
        r02.add(r12.coordinates2());
        goto L8
    L11:
        return new Polygon(TYPE, r32, r02);
    L5:
        return new Polygon(TYPE, r32, r02);
    }
}
