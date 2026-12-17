package com.mapbox.geojson;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.mapbox.geojson.exception.GeoJsonException;
import com.mapbox.geojson.gson.BoundingBoxTypeAdapter;

/* loaded from: classes.dex */
abstract class BaseGeometryTypeAdapter<G, T> extends TypeAdapter<G> {
    private volatile TypeAdapter<BoundingBox> boundingBoxAdapter;
    private volatile TypeAdapter<T> coordinatesAdapter;
    private final Gson gson;
    private volatile TypeAdapter<String> stringAdapter;

    public BaseGeometryTypeAdapter(Gson r12, TypeAdapter<T> r22) {
        this.gson = r12;
        this.coordinatesAdapter = r22;
        this.boundingBoxAdapter = new BoundingBoxTypeAdapter();
    }

    public abstract CoordinateContainer<T> createCoordinateContainer(String r12, BoundingBox r22, T r32);

    public CoordinateContainer<T> readCoordinateContainer(JsonReader r7) {
        String r22 = null;
        if (r7.peek() != JsonToken.NULL) goto L6;
        r7.nextNull();
        return null;
    L6:
        r7.beginObject();
        BoundingBox r02 = null;
        T r12 = null;
    L8:
        if (r7.hasNext() == false) goto L42;
        String r32 = r7.nextName();
        if (r7.peek() == JsonToken.NULL) goto L11;
        r32.getClass();
        char r42 = 65535;
        switch(r32.hashCode()) {
            case 3017257: goto L24;
            case 3575610: goto L20;
            case 1871919611: goto L16;
            default: goto L27;
        };
    L27:
        switch(r42) {
            case 0: goto L38;
            case 1: goto L34;
            case 2: goto L29;
            default: goto L28;
        };
    L29:
        TypeAdapter<T> r13 = this.coordinatesAdapter;
        if (r13 == null) goto L33;
        r12 = r13.read(r7);
        goto L8
    L33:
        throw new GeoJsonException("Coordinates type adapter is null");
    L34:
        TypeAdapter<String> r23 = this.stringAdapter;
        if (r23 != null) goto L37;
        r23 = this.gson.getAdapter(String.class);
        this.stringAdapter = r23;
    L37:
        r22 = r23.read(r7);
        goto L8
    L38:
        TypeAdapter<BoundingBox> r03 = this.boundingBoxAdapter;
        if (r03 != null) goto L41;
        r03 = this.gson.getAdapter(BoundingBox.class);
        this.boundingBoxAdapter = r03;
    L41:
        r02 = r03.read(r7);
        goto L8
    L28:
        r7.skipValue();
        goto L8
    L16:
        if (r32.equals("coordinates") == false) goto L27;
        r42 = 2;
        goto L27
    L20:
        if (r32.equals("type") == false) goto L27;
        r42 = 1;
        goto L27
    L24:
        if (r32.equals("bbox") == false) goto L27;
        r42 = 0;
        goto L27
    L11:
        r7.nextNull();
        goto L8
    L42:
        r7.endObject();
        return createCoordinateContainer(r22, r02, r12);
    }

    public void writeCoordinateContainer(JsonWriter r32, CoordinateContainer<T> r42) {
        if (r42 != null) goto L5;
        r32.nullValue();
        return;
    L5:
        r32.beginObject();
        r32.name("type");
        if (r42.type() != null) goto L8;
        r32.nullValue();
    L12:
        r32.name("bbox");
        if (r42.bbox() != null) goto L15;
        r32.nullValue();
    L19:
        r32.name("coordinates");
        if (r42.coordinates() != null) goto L22;
        r32.nullValue();
    L25:
        r32.endObject();
        return;
    L22:
        TypeAdapter<T> r02 = this.coordinatesAdapter;
        if (r02 == null) goto L28;
        r02.write(r32, r42.coordinates());
        goto L25
    L28:
        throw new GeoJsonException("Coordinates type adapter is null");
    L15:
        TypeAdapter<BoundingBox> r03 = this.boundingBoxAdapter;
        if (r03 != null) goto L18;
        r03 = this.gson.getAdapter(BoundingBox.class);
        this.boundingBoxAdapter = r03;
    L18:
        r03.write(r32, r42.bbox());
        goto L19
    L8:
        TypeAdapter<String> r04 = this.stringAdapter;
        if (r04 != null) goto L11;
        r04 = this.gson.getAdapter(String.class);
        this.stringAdapter = r04;
    L11:
        r04.write(r32, r42.type());
        goto L12
    }
}
