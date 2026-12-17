package com.mapbox.geojson;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.mapbox.geojson.gson.BoundingBoxTypeAdapter;
import com.mapbox.geojson.gson.GeoJsonAdapterFactory;

/* loaded from: classes.dex */
public final class Feature implements GeoJson {
    private static final String TYPE = "Feature";

    @JsonAdapter(BoundingBoxTypeAdapter.class)
    private final BoundingBox bbox;
    private final Geometry geometry;
    private final String id;
    private final JsonObject properties;
    private final String type;

    public static final class GsonTypeAdapter extends TypeAdapter<Feature> {
        private volatile TypeAdapter<BoundingBox> boundingBoxTypeAdapter;
        private volatile TypeAdapter<Geometry> geometryTypeAdapter;
        private final Gson gson;
        private volatile TypeAdapter<JsonObject> jsonObjectTypeAdapter;
        private volatile TypeAdapter<String> stringTypeAdapter;

        public GsonTypeAdapter(Gson r12) {
            this.gson = r12;
        }

        @Override // com.google.gson.TypeAdapter
        public /* bridge */ /* synthetic */ Feature read(JsonReader r12) {
            return read(r12);
        }

        @Override // com.google.gson.TypeAdapter
        public /* bridge */ /* synthetic */ void write(JsonWriter r12, Feature r22) {
            write2(r12, r22);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        public Feature read(JsonReader r10) {
            if (r10.peek() != JsonToken.NULL) goto L6;
            r10.nextNull();
            return null;
        L6:
            r10.beginObject();
            String r42 = null;
            BoundingBox r52 = null;
            String r6 = null;
            Geometry r7 = null;
            JsonObject r8 = null;
        L8:
            if (r10.hasNext() == false) goto L57;
            String r02 = r10.nextName();
            if (r10.peek() == JsonToken.NULL) goto L11;
            r02.getClass();
            char r22 = 65535;
            switch(r02.hashCode()) {
                case -926053069: goto L32;
                case 3355: goto L28;
                case 3017257: goto L24;
                case 3575610: goto L20;
                case 1846020210: goto L16;
                default: goto L35;
            };
        L35:
            switch(r22) {
                case 0: goto L53;
                case 1: goto L49;
                case 2: goto L45;
                case 3: goto L41;
                case 4: goto L37;
                default: goto L36;
            };
        L37:
            TypeAdapter<Geometry> r03 = this.geometryTypeAdapter;
            if (r03 != null) goto L40;
            r03 = this.gson.getAdapter(Geometry.class);
            this.geometryTypeAdapter = r03;
        L40:
            r7 = r03.read(r10);
            goto L8
        L41:
            TypeAdapter<String> r04 = this.stringTypeAdapter;
            if (r04 != null) goto L44;
            r04 = this.gson.getAdapter(String.class);
            this.stringTypeAdapter = r04;
        L44:
            r42 = r04.read(r10);
            goto L8
        L45:
            TypeAdapter<BoundingBox> r05 = this.boundingBoxTypeAdapter;
            if (r05 != null) goto L48;
            r05 = this.gson.getAdapter(BoundingBox.class);
            this.boundingBoxTypeAdapter = r05;
        L48:
            r52 = r05.read(r10);
            goto L8
        L49:
            TypeAdapter<String> r06 = this.stringTypeAdapter;
            if (r06 != null) goto L52;
            r06 = this.gson.getAdapter(String.class);
            this.stringTypeAdapter = r06;
        L52:
            r6 = r06.read(r10);
            goto L8
        L53:
            TypeAdapter<JsonObject> r07 = this.jsonObjectTypeAdapter;
            if (r07 != null) goto L56;
            r07 = this.gson.getAdapter(JsonObject.class);
            this.jsonObjectTypeAdapter = r07;
        L56:
            r8 = r07.read(r10);
            goto L8
        L36:
            r10.skipValue();
            goto L8
        L16:
            if (r02.equals("geometry") == false) goto L35;
            r22 = 4;
            goto L35
        L20:
            if (r02.equals("type") == false) goto L35;
            r22 = 3;
            goto L35
        L24:
            if (r02.equals("bbox") == false) goto L35;
            r22 = 2;
            goto L35
        L28:
            if (r02.equals("id") == false) goto L35;
            r22 = 1;
            goto L35
        L32:
            if (r02.equals("properties") == false) goto L35;
            r22 = 0;
            goto L35
        L11:
            r10.nextNull();
            goto L8
        L57:
            r10.endObject();
            return new Feature(r42, r52, r6, r7, r8);
        }

        /* renamed from: write, reason: avoid collision after fix types in other method */
        public void write2(JsonWriter r42, Feature r52) {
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
            r42.name("id");
            if (r52.id() != null) goto L22;
            r42.nullValue();
        L26:
            r42.name("geometry");
            if (r52.geometry() != null) goto L29;
            r42.nullValue();
        L33:
            r42.name("properties");
            if (r52.properties() != null) goto L36;
            r42.nullValue();
        L40:
            r42.endObject();
            return;
        L36:
            TypeAdapter<JsonObject> r02 = this.jsonObjectTypeAdapter;
            if (r02 != null) goto L39;
            r02 = this.gson.getAdapter(JsonObject.class);
            this.jsonObjectTypeAdapter = r02;
        L39:
            r02.write(r42, r52.properties());
            goto L40
        L29:
            TypeAdapter<Geometry> r03 = this.geometryTypeAdapter;
            if (r03 != null) goto L32;
            r03 = this.gson.getAdapter(Geometry.class);
            this.geometryTypeAdapter = r03;
        L32:
            r03.write(r42, r52.geometry());
            goto L33
        L22:
            TypeAdapter<String> r04 = this.stringTypeAdapter;
            if (r04 != null) goto L25;
            r04 = this.gson.getAdapter(String.class);
            this.stringTypeAdapter = r04;
        L25:
            r04.write(r42, r52.id());
            goto L26
        L15:
            TypeAdapter<BoundingBox> r05 = this.boundingBoxTypeAdapter;
            if (r05 != null) goto L18;
            r05 = this.gson.getAdapter(BoundingBox.class);
            this.boundingBoxTypeAdapter = r05;
        L18:
            r05.write(r42, r52.bbox());
            goto L19
        L8:
            TypeAdapter<String> r06 = this.stringTypeAdapter;
            if (r06 != null) goto L11;
            r06 = this.gson.getAdapter(String.class);
            this.stringTypeAdapter = r06;
        L11:
            r06.write(r42, r52.type());
            goto L12
        }
    }

    public Feature(String r12, BoundingBox r22, String r32, Geometry r42, JsonObject r52) {
        if (r12 == null) goto L7;
        this.type = r12;
        this.bbox = r22;
        this.id = r32;
        this.geometry = r42;
        this.properties = r52;
        return;
    L7:
        throw new NullPointerException("Null type");
    }

    public static Feature fromGeometry(Geometry r7) {
        return new Feature(TYPE, null, null, r7, new JsonObject());
    }

    public static Feature fromJson(String r7) {
        GsonBuilder r02 = new GsonBuilder();
        r02.registerTypeAdapterFactory(GeoJsonAdapterFactory.create());
        r02.registerTypeAdapterFactory(GeometryAdapterFactory.create());
        Feature r72 = (Feature) r02.create().fromJson(r7, Feature.class);
        if (r72.properties() == null) goto L6;
        return r72;
    L6:
        return new Feature(TYPE, r72.bbox(), r72.id(), r72.geometry(), new JsonObject());
    }

    public static TypeAdapter<Feature> typeAdapter(Gson r12) {
        return new GsonTypeAdapter(r12);
    }

    public void addBooleanProperty(String r22, Boolean r32) {
        properties().addProperty(r22, r32);
    }

    public void addCharacterProperty(String r22, Character r32) {
        properties().addProperty(r22, r32);
    }

    public void addNumberProperty(String r22, Number r32) {
        properties().addProperty(r22, r32);
    }

    public void addProperty(String r22, JsonElement r32) {
        properties().add(r22, r32);
    }

    public void addStringProperty(String r22, String r32) {
        properties().addProperty(r22, r32);
    }

    @Override // com.mapbox.geojson.GeoJson
    public BoundingBox bbox() {
        return this.bbox;
    }

    public boolean equals(Object r52) {
        if (r52 != this) goto L6;
        return true;
    L6:
        if ((r52 instanceof Feature) == false) goto L40;
        Feature r53 = (Feature) r52;
        if (this.type.equals(r53.type()) == false) goto L39;
        BoundingBox r12 = this.bbox;
        if (r12 != null) goto L15;
        if (r53.bbox() != null) goto L39;
    L16:
        String r13 = this.id;
        if (r13 != null) goto L22;
        if (r53.id() != null) goto L39;
    L23:
        Geometry r14 = this.geometry;
        if (r14 != null) goto L29;
        if (r53.geometry() != null) goto L39;
    L30:
        JsonObject r15 = this.properties;
        if (r15 != null) goto L36;
        if (r53.properties() != null) goto L39;
        return true;
    L36:
        if (r15.equals(r53.properties()) == false) goto L39;
        return true;
    L29:
        if (r14.equals(r53.geometry()) == false) goto L39;
    L22:
        if (r13.equals(r53.id()) == false) goto L39;
    L15:
        if (r12.equals(r53.bbox()) == true) goto L16;
    L39:
        return false;
    L40:
        return false;
    }

    public Geometry geometry() {
        return this.geometry;
    }

    public Boolean getBooleanProperty(String r22) {
        JsonElement r23 = properties().get(r22);
        if (r23 != null) goto L6;
        return null;
    L6:
        return Boolean.valueOf(r23.getAsBoolean());
    }

    public Character getCharacterProperty(String r22) {
        JsonElement r23 = properties().get(r22);
        if (r23 != null) goto L6;
        return null;
    L6:
        return Character.valueOf(r23.getAsCharacter());
    }

    public Number getNumberProperty(String r22) {
        JsonElement r23 = properties().get(r22);
        if (r23 != null) goto L6;
        return null;
    L6:
        return r23.getAsNumber();
    }

    public JsonElement getProperty(String r22) {
        return properties().get(r22);
    }

    public String getStringProperty(String r22) {
        JsonElement r23 = properties().get(r22);
        if (r23 != null) goto L6;
        return null;
    L6:
        return r23.getAsString();
    }

    public boolean hasNonNullValueForProperty(String r22) {
        if (hasProperty(r22) == true) goto L5;
    L7:
        return false;
    L5:
        if (getProperty(r22).isJsonNull() == true) goto L7;
        return true;
    }

    public boolean hasProperty(String r22) {
        return properties().has(r22);
    }

    public int hashCode() {
        int r02 = (this.type.hashCode() ^ 1000003) * 1000003;
        BoundingBox r22 = this.bbox;
        int r32 = 0;
        if (r22 != null) goto L5;
        int r23 = 0;
    L6:
        int r03 = (r02 ^ r23) * 1000003;
        String r24 = this.id;
        if (r24 != null) goto L9;
        int r25 = 0;
    L10:
        int r04 = (r03 ^ r25) * 1000003;
        Geometry r26 = this.geometry;
        if (r26 != null) goto L13;
        int r27 = 0;
    L14:
        int r05 = (r04 ^ r27) * 1000003;
        JsonObject r12 = this.properties;
        if (r12 == null) goto L19;
        r32 = r12.hashCode();
    L19:
        return r05 ^ r32;
    L13:
        r27 = r26.hashCode();
        goto L14
    L9:
        r25 = r24.hashCode();
        goto L10
    L5:
        r23 = r22.hashCode();
        goto L6
    }

    public String id() {
        return this.id;
    }

    public JsonObject properties() {
        return this.properties;
    }

    public JsonElement removeProperty(String r22) {
        return properties().remove(r22);
    }

    @Override // com.mapbox.geojson.GeoJson
    public String toJson() {
        Gson r02 = new GsonBuilder().registerTypeAdapterFactory(GeoJsonAdapterFactory.create()).registerTypeAdapterFactory(GeometryAdapterFactory.create()).create();
        if (properties().size() != 0) goto L5;
        Feature r12 = new Feature(TYPE, bbox(), id(), geometry(), null);
    L7:
        return r02.toJson(r12);
    L5:
        r12 = this;
        goto L7
    }

    public String toString() {
        return "Feature{type=" + this.type + ", bbox=" + this.bbox + ", id=" + this.id + ", geometry=" + this.geometry + ", properties=" + this.properties + "}";
    }

    @Override // com.mapbox.geojson.GeoJson
    public String type() {
        return this.type;
    }

    public static Feature fromGeometry(Geometry r7, BoundingBox r8) {
        return new Feature(TYPE, r8, null, r7, new JsonObject());
    }

    public static Feature fromGeometry(Geometry r7, JsonObject r8) {
        if (r8 != null) goto L6;
        r8 = new JsonObject();
    L6:
        return new Feature(TYPE, null, null, r7, r8);
    }

    public static Feature fromGeometry(Geometry r7, JsonObject r8, BoundingBox r9) {
        if (r8 != null) goto L6;
        r8 = new JsonObject();
    L6:
        return new Feature(TYPE, r9, null, r7, r8);
    }

    public static Feature fromGeometry(Geometry r7, JsonObject r8, String r9) {
        if (r8 != null) goto L6;
        r8 = new JsonObject();
    L6:
        return new Feature(TYPE, null, r9, r7, r8);
    }

    public static Feature fromGeometry(Geometry r7, JsonObject r8, String r9, BoundingBox r10) {
        if (r8 != null) goto L6;
        r8 = new JsonObject();
    L6:
        return new Feature(TYPE, r10, r9, r7, r8);
    }
}
