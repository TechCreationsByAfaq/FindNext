package com.mapbox.geojson;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.util.List;

/* loaded from: classes.dex */
class ListOfDoublesCoordinatesTypeAdapter extends BaseCoordinatesTypeAdapter<List<Double>> {
    public ListOfDoublesCoordinatesTypeAdapter() {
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
    public List<Double> read(JsonReader r12) {
        return readPointList(r12);
    }

    public void write(JsonWriter r12, List<Double> r22) {
        writePointList(r12, r22);
    }
}
