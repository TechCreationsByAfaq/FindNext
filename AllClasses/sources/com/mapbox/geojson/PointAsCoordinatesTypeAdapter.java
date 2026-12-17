package com.mapbox.geojson;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;

/* loaded from: classes.dex */
public class PointAsCoordinatesTypeAdapter extends BaseCoordinatesTypeAdapter<Point> {
    public PointAsCoordinatesTypeAdapter() {
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ Object read(JsonReader r12) {
        return read(r12);
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ void write(JsonWriter r12, Object r22) {
        write(r12, (Point) r22);
    }

    @Override // com.google.gson.TypeAdapter
    public Point read(JsonReader r12) {
        return readPoint(r12);
    }

    public void write(JsonWriter r12, Point r22) {
        writePoint(r12, r22);
    }
}
