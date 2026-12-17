package com.mapbox.geojson;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.mapbox.geojson.gson.GeoJsonAdapterFactory;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class MultiPolygon implements CoordinateContainer<List<List<List<Point>>>> {
    private static final String TYPE = "MultiPolygon";
    private final BoundingBox bbox;
    private final List<List<List<Point>>> coordinates;
    private final String type;

    public static final class GsonTypeAdapter extends BaseGeometryTypeAdapter<MultiPolygon, List<List<List<Point>>>> {
        public GsonTypeAdapter(Gson r22) {
            super(r22, new ListofListofListOfPointCoordinatesTypeAdapter());
        }

        @Override // com.mapbox.geojson.BaseGeometryTypeAdapter
        public /* bridge */ /* synthetic */ CoordinateContainer<List<List<List<Point>>>> createCoordinateContainer(String r12, BoundingBox r22, List<List<List<Point>>> r32) {
            return createCoordinateContainer2(r12, r22, r32);
        }

        @Override // com.google.gson.TypeAdapter
        public /* bridge */ /* synthetic */ Object read(JsonReader r12) {
            return read(r12);
        }

        @Override // com.google.gson.TypeAdapter
        public /* bridge */ /* synthetic */ void write(JsonWriter r12, Object r22) {
            write(r12, (MultiPolygon) r22);
        }

        /* renamed from: createCoordinateContainer, reason: avoid collision after fix types in other method */
        public CoordinateContainer<List<List<List<Point>>>> createCoordinateContainer2(String r22, BoundingBox r32, List<List<List<Point>>> r42) {
            if (r22 != null) goto L6;
            r22 = MultiPolygon.TYPE;
        L6:
            return new MultiPolygon(r22, r32, r42);
        }

        @Override // com.google.gson.TypeAdapter
        public MultiPolygon read(JsonReader r12) {
            return (MultiPolygon) readCoordinateContainer(r12);
        }

        public void write(JsonWriter r12, MultiPolygon r22) {
            writeCoordinateContainer(r12, r22);
        }
    }

    public MultiPolygon(String r12, BoundingBox r22, List<List<List<Point>>> r32) {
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

    public static MultiPolygon fromJson(String r22) {
        GsonBuilder r02 = new GsonBuilder();
        r02.registerTypeAdapterFactory(GeoJsonAdapterFactory.create());
        return (MultiPolygon) r02.create().fromJson(r22, MultiPolygon.class);
    }

    public static MultiPolygon fromLngLats(List<List<List<Point>>> r32) {
        return new MultiPolygon(TYPE, null, r32);
    }

    public static MultiPolygon fromPolygon(Polygon r32) {
        return new MultiPolygon(TYPE, null, Arrays.asList(new List[]{r32.coordinates2()}));
    }

    public static MultiPolygon fromPolygons(List<Polygon> r32) {
        ArrayList r02 = new ArrayList(r32.size());
        Iterator<Polygon> r33 = r32.iterator();
    L4:
        if (r33.hasNext() == false) goto L7;
        r02.add(r33.next().coordinates2());
        goto L4
    L7:
        return new MultiPolygon(TYPE, null, r02);
    }

    public static TypeAdapter<MultiPolygon> typeAdapter(Gson r12) {
        return new GsonTypeAdapter(r12);
    }

    @Override // com.mapbox.geojson.GeoJson
    public BoundingBox bbox() {
        return this.bbox;
    }

    @Override // com.mapbox.geojson.CoordinateContainer
    public /* bridge */ /* synthetic */ List<List<List<Point>>> coordinates() {
        return coordinates2();
    }

    public boolean equals(Object r52) {
        if (r52 != this) goto L6;
        return true;
    L6:
        if ((r52 instanceof MultiPolygon) == false) goto L21;
        MultiPolygon r53 = (MultiPolygon) r52;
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

    public List<Polygon> polygons() {
        List<List<List<Point>>> r02 = coordinates2();
        ArrayList r12 = new ArrayList(r02.size());
        Iterator<List<List<Point>>> r03 = r02.iterator();
    L4:
        if (r03.hasNext() == false) goto L6;
        r12.add(Polygon.fromLngLats(r03.next()));
        goto L4
    L6:
        return r12;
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

    public static MultiPolygon fromLngLats(List<List<List<Point>>> r22, BoundingBox r32) {
        return new MultiPolygon(TYPE, r32, r22);
    }

    @Override // com.mapbox.geojson.CoordinateContainer
    /* renamed from: coordinates, reason: avoid collision after fix types in other method */
    public List<List<List<Point>>> coordinates2() {
        return this.coordinates;
    }

    public static MultiPolygon fromLngLats(double[][][][] r9) {
        ArrayList r02 = new ArrayList(r9.length);
        int r22 = 0;
    L4:
        if (r22 >= r9.length) goto L15;
        ArrayList r32 = new ArrayList(r9[r22].length);
        int r42 = 0;
    L7:
        if (r42 >= r9[r22].length) goto L13;
        ArrayList r52 = new ArrayList(r9[r22][r42].length);
        int r6 = 0;
    L9:
        double[][] r7 = r9[r22][r42];
        if (r6 >= r7.length) goto L12;
        r52.add(Point.fromLngLat(r7[r6]));
        r6 = r6 + 1;
        goto L9
    L12:
        r32.add(r52);
        r42 = r42 + 1;
        goto L7
    L13:
        r02.add(r32);
        r22 = r22 + 1;
        goto L4
    L15:
        return new MultiPolygon(TYPE, null, r02);
    }

    public static MultiPolygon fromPolygon(Polygon r22, BoundingBox r32) {
        return new MultiPolygon(TYPE, r32, Arrays.asList(new List[]{r22.coordinates2()}));
    }

    public static MultiPolygon fromPolygons(List<Polygon> r22, BoundingBox r32) {
        ArrayList r02 = new ArrayList(r22.size());
        Iterator<Polygon> r23 = r22.iterator();
    L4:
        if (r23.hasNext() == false) goto L7;
        r02.add(r23.next().coordinates2());
        goto L4
    L7:
        return new MultiPolygon(TYPE, r32, r02);
    }
}
