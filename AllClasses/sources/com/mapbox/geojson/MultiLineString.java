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
public final class MultiLineString implements CoordinateContainer<List<List<Point>>> {
    private static final String TYPE = "MultiLineString";
    private final BoundingBox bbox;
    private final List<List<Point>> coordinates;
    private final String type;

    public static final class GsonTypeAdapter extends BaseGeometryTypeAdapter<MultiLineString, List<List<Point>>> {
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
            write(r12, (MultiLineString) r22);
        }

        /* renamed from: createCoordinateContainer, reason: avoid collision after fix types in other method */
        public CoordinateContainer<List<List<Point>>> createCoordinateContainer2(String r22, BoundingBox r32, List<List<Point>> r42) {
            if (r22 != null) goto L6;
            r22 = MultiLineString.TYPE;
        L6:
            return new MultiLineString(r22, r32, r42);
        }

        @Override // com.google.gson.TypeAdapter
        public MultiLineString read(JsonReader r12) {
            return (MultiLineString) readCoordinateContainer(r12);
        }

        public void write(JsonWriter r12, MultiLineString r22) {
            writeCoordinateContainer(r12, r22);
        }
    }

    public MultiLineString(String r12, BoundingBox r22, List<List<Point>> r32) {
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

    public static MultiLineString fromJson(String r22) {
        GsonBuilder r02 = new GsonBuilder();
        r02.registerTypeAdapterFactory(GeoJsonAdapterFactory.create());
        return (MultiLineString) r02.create().fromJson(r22, MultiLineString.class);
    }

    public static MultiLineString fromLineString(LineString r32) {
        return new MultiLineString(TYPE, null, Arrays.asList(new List[]{r32.coordinates2()}));
    }

    public static MultiLineString fromLineStrings(List<LineString> r32) {
        ArrayList r02 = new ArrayList(r32.size());
        Iterator<LineString> r33 = r32.iterator();
    L4:
        if (r33.hasNext() == false) goto L7;
        r02.add(r33.next().coordinates2());
        goto L4
    L7:
        return new MultiLineString(TYPE, null, r02);
    }

    public static MultiLineString fromLngLats(List<List<Point>> r32) {
        return new MultiLineString(TYPE, null, r32);
    }

    public static TypeAdapter<MultiLineString> typeAdapter(Gson r12) {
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
        if ((r52 instanceof MultiLineString) == false) goto L21;
        MultiLineString r53 = (MultiLineString) r52;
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

    public List<LineString> lineStrings() {
        List<List<Point>> r02 = coordinates2();
        ArrayList r12 = new ArrayList(r02.size());
        Iterator<List<Point>> r03 = r02.iterator();
    L4:
        if (r03.hasNext() == false) goto L6;
        r12.add(LineString.fromLngLats(r03.next()));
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
        return "MultiLineString{type=" + this.type + ", bbox=" + this.bbox + ", coordinates=" + this.coordinates + "}";
    }

    @Override // com.mapbox.geojson.GeoJson
    public String type() {
        return this.type;
    }

    public static MultiLineString fromLngLats(List<List<Point>> r22, BoundingBox r32) {
        return new MultiLineString(TYPE, r32, r22);
    }

    @Override // com.mapbox.geojson.CoordinateContainer
    /* renamed from: coordinates, reason: avoid collision after fix types in other method */
    public List<List<Point>> coordinates2() {
        return this.coordinates;
    }

    public static MultiLineString fromLineString(LineString r22, BoundingBox r32) {
        return new MultiLineString(TYPE, r32, Arrays.asList(new List[]{r22.coordinates2()}));
    }

    public static MultiLineString fromLngLats(double[][][] r7) {
        ArrayList r02 = new ArrayList(r7.length);
        int r22 = 0;
    L4:
        if (r22 >= r7.length) goto L11;
        ArrayList r32 = new ArrayList(r7[r22].length);
        int r42 = 0;
    L6:
        double[][] r52 = r7[r22];
        if (r42 >= r52.length) goto L9;
        r32.add(Point.fromLngLat(r52[r42]));
        r42 = r42 + 1;
        goto L6
    L9:
        r02.add(r32);
        r22 = r22 + 1;
        goto L4
    L11:
        return new MultiLineString(TYPE, null, r02);
    }

    public static MultiLineString fromLineStrings(List<LineString> r22, BoundingBox r32) {
        ArrayList r02 = new ArrayList(r22.size());
        Iterator<LineString> r23 = r22.iterator();
    L4:
        if (r23.hasNext() == false) goto L7;
        r02.add(r23.next().coordinates2());
        goto L4
    L7:
        return new MultiLineString(TYPE, r32, r02);
    }
}
