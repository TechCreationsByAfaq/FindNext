package com.mapbox.geojson;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.TypeAdapter;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.mapbox.geojson.gson.GeoJsonAdapterFactory;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public final class GeometryCollection implements Geometry {
    private static final String TYPE = "GeometryCollection";
    private final BoundingBox bbox;
    private final List<Geometry> geometries;
    private final String type;

    public static final class GsonTypeAdapter extends TypeAdapter<GeometryCollection> {
        private volatile TypeAdapter<BoundingBox> boundingBoxTypeAdapter;
        private final Gson gson;
        private volatile TypeAdapter<List<Geometry>> listGeometryAdapter;
        private volatile TypeAdapter<String> stringTypeAdapter;

        public GsonTypeAdapter(Gson r12) {
            this.gson = r12;
        }

        @Override // com.google.gson.TypeAdapter
        public /* bridge */ /* synthetic */ GeometryCollection read(JsonReader r12) {
            return read(r12);
        }

        @Override // com.google.gson.TypeAdapter
        public /* bridge */ /* synthetic */ void write(JsonWriter r12, GeometryCollection r22) {
            write2(r12, r22);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        public GeometryCollection read(JsonReader r9) {
            String r42 = null;
            if (r9.peek() != JsonToken.NULL) goto L6;
            r9.nextNull();
            return null;
        L6:
            r9.beginObject();
            BoundingBox r22 = null;
            List<Geometry> r32 = null;
        L8:
            if (r9.hasNext() == false) goto L41;
            String r52 = r9.nextName();
            if (r9.peek() == JsonToken.NULL) goto L11;
            r52.getClass();
            char r6 = 65535;
            switch(r52.hashCode()) {
                case 3017257: goto L24;
                case 3575610: goto L20;
                case 203916432: goto L16;
                default: goto L27;
            };
        L27:
            switch(r6) {
                case 0: goto L37;
                case 1: goto L33;
                case 2: goto L29;
                default: goto L28;
            };
        L29:
            TypeAdapter<List<Geometry>> r33 = this.listGeometryAdapter;
            if (r33 != null) goto L32;
            r33 = this.gson.getAdapter(TypeToken.getParameterized(List.class, new Type[]{Geometry.class}));
            this.listGeometryAdapter = r33;
        L32:
            r32 = r33.read(r9);
            goto L8
        L33:
            TypeAdapter<String> r43 = this.stringTypeAdapter;
            if (r43 != null) goto L36;
            r43 = this.gson.getAdapter(String.class);
            this.stringTypeAdapter = r43;
        L36:
            r42 = r43.read(r9);
            goto L8
        L37:
            TypeAdapter<BoundingBox> r23 = this.boundingBoxTypeAdapter;
            if (r23 != null) goto L40;
            r23 = this.gson.getAdapter(BoundingBox.class);
            this.boundingBoxTypeAdapter = r23;
        L40:
            r22 = r23.read(r9);
            goto L8
        L28:
            r9.skipValue();
            goto L8
        L16:
            if (r52.equals("geometries") == false) goto L27;
            r6 = 2;
            goto L27
        L20:
            if (r52.equals("type") == false) goto L27;
            r6 = 1;
            goto L27
        L24:
            if (r52.equals("bbox") == false) goto L27;
            r6 = 0;
            goto L27
        L11:
            r9.nextNull();
            goto L8
        L41:
            r9.endObject();
            if (r42 != null) goto L45;
            r42 = GeometryCollection.TYPE;
        L45:
            return new GeometryCollection(r42, r22, r32);
        }

        /* renamed from: write, reason: avoid collision after fix types in other method */
        public void write2(JsonWriter r42, GeometryCollection r52) {
            if (r52 != null) goto L5;
            r42.nullValue();
            return;
        L5:
            r42.beginObject();
            r42.name("type");
            if (r52.type() != null) goto L8;
            r42.nullValue();
        L12:
            r42.name("bbox");
            if (r52.bbox() != null) goto L15;
            r42.nullValue();
        L19:
            r42.name("geometries");
            if (r52.geometries() != null) goto L22;
            r42.nullValue();
        L26:
            r42.endObject();
            return;
        L22:
            TypeAdapter<List<Geometry>> r02 = this.listGeometryAdapter;
            if (r02 != null) goto L25;
            r02 = this.gson.getAdapter(TypeToken.getParameterized(List.class, new Type[]{Geometry.class}));
            this.listGeometryAdapter = r02;
        L25:
            r02.write(r42, r52.geometries());
            goto L26
        L15:
            TypeAdapter<BoundingBox> r03 = this.boundingBoxTypeAdapter;
            if (r03 != null) goto L18;
            r03 = this.gson.getAdapter(BoundingBox.class);
            this.boundingBoxTypeAdapter = r03;
        L18:
            r03.write(r42, r52.bbox());
            goto L19
        L8:
            TypeAdapter<String> r04 = this.stringTypeAdapter;
            if (r04 != null) goto L11;
            r04 = this.gson.getAdapter(String.class);
            this.stringTypeAdapter = r04;
        L11:
            r04.write(r42, r52.type());
            goto L12
        }
    }

    public GeometryCollection(String r12, BoundingBox r22, List<Geometry> r32) {
        if (r12 == null) goto L11;
        this.type = r12;
        this.bbox = r22;
        if (r32 == null) goto L9;
        this.geometries = r32;
        return;
    L9:
        throw new NullPointerException("Null geometries");
    L11:
        throw new NullPointerException("Null type");
    }

    public static GeometryCollection fromGeometries(List<Geometry> r32) {
        return new GeometryCollection(TYPE, null, r32);
    }

    public static GeometryCollection fromGeometry(Geometry r32) {
        return new GeometryCollection(TYPE, null, Arrays.asList(new Geometry[]{r32}));
    }

    public static GeometryCollection fromJson(String r22) {
        GsonBuilder r02 = new GsonBuilder();
        r02.registerTypeAdapterFactory(GeoJsonAdapterFactory.create());
        r02.registerTypeAdapterFactory(GeometryAdapterFactory.create());
        return (GeometryCollection) r02.create().fromJson(r22, GeometryCollection.class);
    }

    public static TypeAdapter<GeometryCollection> typeAdapter(Gson r12) {
        return new GsonTypeAdapter(r12);
    }

    @Override // com.mapbox.geojson.GeoJson
    public BoundingBox bbox() {
        return this.bbox;
    }

    public boolean equals(Object r52) {
        if (r52 != this) goto L6;
        return true;
    L6:
        if ((r52 instanceof GeometryCollection) == false) goto L21;
        GeometryCollection r53 = (GeometryCollection) r52;
        if (this.type.equals(r53.type()) == false) goto L20;
        BoundingBox r12 = this.bbox;
        if (r12 != null) goto L15;
        if (r53.bbox() != null) goto L20;
    L17:
        if (this.geometries.equals(r53.geometries()) == false) goto L20;
        return true;
    L15:
        if (r12.equals(r53.bbox()) == true) goto L17;
    L20:
        return false;
    L21:
        return false;
    }

    public List<Geometry> geometries() {
        return this.geometries;
    }

    public int hashCode() {
        int r02 = (this.type.hashCode() ^ 1000003) * 1000003;
        BoundingBox r22 = this.bbox;
        if (r22 != null) goto L5;
        int r23 = 0;
    L7:
        return ((r02 ^ r23) * 1000003) ^ this.geometries.hashCode();
    L5:
        r23 = r22.hashCode();
        goto L7
    }

    @Override // com.mapbox.geojson.GeoJson
    public String toJson() {
        GsonBuilder r02 = new GsonBuilder();
        r02.registerTypeAdapterFactory(GeoJsonAdapterFactory.create());
        r02.registerTypeAdapterFactory(GeometryAdapterFactory.create());
        return r02.create().toJson(this);
    }

    public String toString() {
        return "GeometryCollection{type=" + this.type + ", bbox=" + this.bbox + ", geometries=" + this.geometries + "}";
    }

    @Override // com.mapbox.geojson.GeoJson
    public String type() {
        return this.type;
    }

    public static GeometryCollection fromGeometries(List<Geometry> r22, BoundingBox r32) {
        return new GeometryCollection(TYPE, r32, r22);
    }

    public static GeometryCollection fromGeometry(Geometry r22, BoundingBox r32) {
        return new GeometryCollection(TYPE, r32, Arrays.asList(new Geometry[]{r22}));
    }
}
