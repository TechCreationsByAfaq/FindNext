package com.mapbox.geojson;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.mapbox.geojson.exception.GeoJsonException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
class ListOfPointCoordinatesTypeAdapter extends BaseCoordinatesTypeAdapter<List<Point>> {
    public ListOfPointCoordinatesTypeAdapter() {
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
    public List<Point> read(JsonReader r42) {
        if (r42.peek() == JsonToken.NULL) goto L15;
        if (r42.peek() != JsonToken.BEGIN_ARRAY) goto L13;
        ArrayList r02 = new ArrayList();
        r42.beginArray();
    L8:
        if (r42.peek() != JsonToken.BEGIN_ARRAY) goto L10;
        r02.add(readPoint(r42));
        goto L8
    L10:
        r42.endArray();
        return r02;
    L13:
        throw new GeoJsonException("coordinates should be non-null array of array of double");
    L15:
        throw null;
    }

    public void write(JsonWriter r22, List<Point> r32) {
        if (r32 != null) goto L5;
        r22.nullValue();
        return;
    L5:
        r22.beginArray();
        Iterator<Point> r33 = r32.iterator();
    L7:
        if (r33.hasNext() == false) goto L9;
        writePoint(r22, r33.next());
        goto L7
    L9:
        r22.endArray();
    }
}
