package com.mapbox.geojson;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.mapbox.geojson.exception.GeoJsonException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
class ListOfListOfPointCoordinatesTypeAdapter extends BaseCoordinatesTypeAdapter<List<List<Point>>> {
    public ListOfListOfPointCoordinatesTypeAdapter() {
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ Object read(JsonReader r12) {
        return read(r12);
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ void write(JsonWriter r12, Object r22) {
        write(r12, (List) r22);
    }

    @Override // com.google.gson.TypeAdapter
    public List<List<Point>> read(JsonReader r52) {
        if (r52.peek() == JsonToken.NULL) goto L19;
        if (r52.peek() != JsonToken.BEGIN_ARRAY) goto L17;
        r52.beginArray();
        ArrayList r02 = new ArrayList();
    L8:
        if (r52.peek() != JsonToken.BEGIN_ARRAY) goto L14;
        r52.beginArray();
        ArrayList r12 = new ArrayList();
    L11:
        if (r52.peek() != JsonToken.BEGIN_ARRAY) goto L13;
        r12.add(readPoint(r52));
        goto L11
    L13:
        r52.endArray();
        r02.add(r12);
        goto L8
    L14:
        r52.endArray();
        return r02;
    L17:
        throw new GeoJsonException("coordinates should be array of array of array of double");
    L19:
        throw null;
    }

    public void write(JsonWriter r32, List<List<Point>> r42) {
        if (r42 != null) goto L5;
        r32.nullValue();
        return;
    L5:
        r32.beginArray();
        Iterator<List<Point>> r43 = r42.iterator();
    L7:
        if (r43.hasNext() == false) goto L13;
        List<Point> r02 = r43.next();
        r32.beginArray();
        Iterator<Point> r03 = r02.iterator();
    L10:
        if (r03.hasNext() == false) goto L12;
        writePoint(r32, r03.next());
        goto L10
    L12:
        r32.endArray();
        goto L7
    L13:
        r32.endArray();
    }
}
