package com.mapbox.geojson;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.mapbox.geojson.exception.GeoJsonException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
class ListofListofListOfPointCoordinatesTypeAdapter extends BaseCoordinatesTypeAdapter<List<List<List<Point>>>> {
    public ListofListofListOfPointCoordinatesTypeAdapter() {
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
    public List<List<List<Point>>> read(JsonReader r6) {
        if (r6.peek() == JsonToken.NULL) goto L23;
        if (r6.peek() != JsonToken.BEGIN_ARRAY) goto L21;
        r6.beginArray();
        ArrayList r02 = new ArrayList();
    L8:
        if (r6.peek() != JsonToken.BEGIN_ARRAY) goto L18;
        r6.beginArray();
        ArrayList r12 = new ArrayList();
    L11:
        if (r6.peek() != JsonToken.BEGIN_ARRAY) goto L17;
        r6.beginArray();
        ArrayList r22 = new ArrayList();
    L14:
        if (r6.peek() != JsonToken.BEGIN_ARRAY) goto L16;
        r22.add(readPoint(r6));
        goto L14
    L16:
        r6.endArray();
        r12.add(r22);
        goto L11
    L17:
        r6.endArray();
        r02.add(r12);
        goto L8
    L18:
        r6.endArray();
        return r02;
    L21:
        throw new GeoJsonException("coordinates should be array of array of array of double");
    L23:
        throw null;
    }

    public void write(JsonWriter r42, List<List<List<Point>>> r52) {
        if (r52 != null) goto L5;
        r42.nullValue();
        return;
    L5:
        r42.beginArray();
        Iterator<List<List<Point>>> r53 = r52.iterator();
    L7:
        if (r53.hasNext() == false) goto L17;
        List<List<Point>> r02 = r53.next();
        r42.beginArray();
        Iterator<List<Point>> r03 = r02.iterator();
    L10:
        if (r03.hasNext() == false) goto L16;
        List<Point> r12 = r03.next();
        r42.beginArray();
        Iterator<Point> r13 = r12.iterator();
    L13:
        if (r13.hasNext() == false) goto L15;
        writePoint(r42, r13.next());
        goto L13
    L15:
        r42.endArray();
        goto L10
    L16:
        r42.endArray();
        goto L7
    L17:
        r42.endArray();
    }
}
