package com.mapbox.geojson;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.mapbox.geojson.gson.BoundingBoxTypeAdapter;
import com.mapbox.geojson.gson.GeoJsonAdapterFactory;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public final class FeatureCollection implements GeoJson {
    private static final String TYPE = "FeatureCollection";

    @JsonAdapter(BoundingBoxTypeAdapter.class)
    private final BoundingBox bbox;
    private final List<Feature> features;
    private final String type;

    public static final class GsonTypeAdapter extends TypeAdapter<FeatureCollection> {
        private volatile TypeAdapter<BoundingBox> boundingBoxAdapter;
        private final Gson gson;
        private volatile TypeAdapter<List<Feature>> listFeatureAdapter;
        private volatile TypeAdapter<String> stringAdapter;

        public GsonTypeAdapter(Gson r12) {
            this.gson = r12;
        }

        @Override // com.google.gson.TypeAdapter
        public /* bridge */ /* synthetic */ FeatureCollection read(JsonReader r12) {
            return read(r12);
        }

        @Override // com.google.gson.TypeAdapter
        public /* bridge */ /* synthetic */ void write(JsonWriter r12, FeatureCollection r22) {
            write2(r12, r22);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        public FeatureCollection read(JsonReader r9) {
            String r42 = null;
            if (r9.peek() != JsonToken.NULL) goto L6;
            r9.nextNull();
            return null;
        L6:
            r9.beginObject();
            BoundingBox r22 = null;
            List<Feature> r32 = null;
        L8:
            if (r9.hasNext() == false) goto L41;
            String r52 = r9.nextName();
            if (r9.peek() == JsonToken.NULL) goto L11;
            r52.getClass();
            char r6 = 65535;
            switch(r52.hashCode()) {
                case -290659267: goto L24;
                case 3017257: goto L20;
                case 3575610: goto L16;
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
            TypeAdapter<String> r43 = this.stringAdapter;
            if (r43 != null) goto L32;
            r43 = this.gson.getAdapter(String.class);
            this.stringAdapter = r43;
        L32:
            r42 = r43.read(r9);
            goto L8
        L33:
            TypeAdapter<BoundingBox> r23 = this.boundingBoxAdapter;
            if (r23 != null) goto L36;
            r23 = this.gson.getAdapter(BoundingBox.class);
            this.boundingBoxAdapter = r23;
        L36:
            r22 = r23.read(r9);
            goto L8
        L37:
            TypeAdapter<List<Feature>> r33 = this.listFeatureAdapter;
            if (r33 != null) goto L40;
            r33 = this.gson.getAdapter(TypeToken.getParameterized(List.class, new Type[]{Feature.class}));
            this.listFeatureAdapter = r33;
        L40:
            r32 = r33.read(r9);
            goto L8
        L28:
            r9.skipValue();
            goto L8
        L16:
            if (r52.equals("type") == false) goto L27;
            r6 = 2;
            goto L27
        L20:
            if (r52.equals("bbox") == false) goto L27;
            r6 = 1;
            goto L27
        L24:
            if (r52.equals("features") == false) goto L27;
            r6 = 0;
            goto L27
        L11:
            r9.nextNull();
            goto L8
        L41:
            r9.endObject();
            return new FeatureCollection(r42, r22, r32);
        }

        /* renamed from: write, reason: avoid collision after fix types in other method */
        public void write2(JsonWriter r42, FeatureCollection r52) {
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
            r42.name("features");
            if (r52.features() != null) goto L22;
            r42.nullValue();
        L26:
            r42.endObject();
            return;
        L22:
            TypeAdapter<List<Feature>> r02 = this.listFeatureAdapter;
            if (r02 != null) goto L25;
            r02 = this.gson.getAdapter(TypeToken.getParameterized(List.class, new Type[]{Feature.class}));
            this.listFeatureAdapter = r02;
        L25:
            r02.write(r42, r52.features());
            goto L26
        L15:
            TypeAdapter<BoundingBox> r03 = this.boundingBoxAdapter;
            if (r03 != null) goto L18;
            r03 = this.gson.getAdapter(BoundingBox.class);
            this.boundingBoxAdapter = r03;
        L18:
            r03.write(r42, r52.bbox());
            goto L19
        L8:
            TypeAdapter<String> r04 = this.stringAdapter;
            if (r04 != null) goto L11;
            r04 = this.gson.getAdapter(String.class);
            this.stringAdapter = r04;
        L11:
            r04.write(r42, r52.type());
            goto L12
        }
    }

    public FeatureCollection(String r12, BoundingBox r22, List<Feature> r32) {
        if (r12 == null) goto L7;
        this.type = r12;
        this.bbox = r22;
        this.features = r32;
        return;
    L7:
        throw new NullPointerException("Null type");
    }

    public static FeatureCollection fromFeature(Feature r32) {
        return new FeatureCollection(TYPE, null, Arrays.asList(new Feature[]{r32}));
    }

    public static FeatureCollection fromFeatures(Feature[] r32) {
        return new FeatureCollection(TYPE, null, Arrays.asList(r32));
    }

    public static FeatureCollection fromJson(String r22) {
        GsonBuilder r02 = new GsonBuilder();
        r02.registerTypeAdapterFactory(GeoJsonAdapterFactory.create());
        r02.registerTypeAdapterFactory(GeometryAdapterFactory.create());
        return (FeatureCollection) r02.create().fromJson(r22, FeatureCollection.class);
    }

    public static TypeAdapter<FeatureCollection> typeAdapter(Gson r12) {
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
        if ((r52 instanceof FeatureCollection) == false) goto L26;
        FeatureCollection r53 = (FeatureCollection) r52;
        if (this.type.equals(r53.type()) == false) goto L25;
        BoundingBox r12 = this.bbox;
        if (r12 != null) goto L15;
        if (r53.bbox() != null) goto L25;
    L16:
        List<Feature> r13 = this.features;
        if (r13 != null) goto L22;
        if (r53.features() != null) goto L25;
        return true;
    L22:
        if (r13.equals(r53.features()) == false) goto L25;
        return true;
    L15:
        if (r12.equals(r53.bbox()) == true) goto L16;
    L25:
        return false;
    L26:
        return false;
    }

    public List<Feature> features() {
        return this.features;
    }

    public int hashCode() {
        int r02 = (this.type.hashCode() ^ 1000003) * 1000003;
        BoundingBox r22 = this.bbox;
        int r32 = 0;
        if (r22 != null) goto L5;
        int r23 = 0;
    L6:
        int r03 = (r02 ^ r23) * 1000003;
        List<Feature> r12 = this.features;
        if (r12 == null) goto L11;
        r32 = r12.hashCode();
    L11:
        return r03 ^ r32;
    L5:
        r23 = r22.hashCode();
        goto L6
    }

    @Override // com.mapbox.geojson.GeoJson
    public String toJson() {
        GsonBuilder r02 = new GsonBuilder();
        r02.registerTypeAdapterFactory(GeoJsonAdapterFactory.create());
        r02.registerTypeAdapterFactory(GeometryAdapterFactory.create());
        return r02.create().toJson(this);
    }

    public String toString() {
        return "FeatureCollection{type=" + this.type + ", bbox=" + this.bbox + ", features=" + this.features + "}";
    }

    @Override // com.mapbox.geojson.GeoJson
    public String type() {
        return this.type;
    }

    public static FeatureCollection fromFeatures(List<Feature> r32) {
        return new FeatureCollection(TYPE, null, r32);
    }

    public static FeatureCollection fromFeature(Feature r22, BoundingBox r32) {
        return new FeatureCollection(TYPE, r32, Arrays.asList(new Feature[]{r22}));
    }

    public static FeatureCollection fromFeatures(Feature[] r22, BoundingBox r32) {
        return new FeatureCollection(TYPE, r32, Arrays.asList(r22));
    }

    public static FeatureCollection fromFeatures(List<Feature> r22, BoundingBox r32) {
        return new FeatureCollection(TYPE, r32, r22);
    }
}
