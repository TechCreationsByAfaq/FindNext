package com.mapbox.geojson;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.mapbox.geojson.exception.GeoJsonException;
import com.mapbox.geojson.shifter.CoordinateShifterManager;
import com.mapbox.geojson.utils.GeoJsonUtils;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
abstract class BaseCoordinatesTypeAdapter<T> extends TypeAdapter<T> {
    public BaseCoordinatesTypeAdapter() {
    }

    public Point readPoint(JsonReader r42) {
        List<Double> r43 = readPointList(r42);
        if (r43 == null) goto L9;
        if (r43.size() <= 1) goto L9;
        return new Point("Point", null, r43);
    L9:
        throw new GeoJsonException(" Point coordinates should be non-null double array");
    }

    public List<Double> readPointList(JsonReader r12) {
        if (r12.peek() == JsonToken.NULL) goto L15;
        ArrayList r02 = new ArrayList(3);
        r12.beginArray();
    L6:
        if (r12.hasNext() == false) goto L8;
        r02.add(Double.valueOf(r12.nextDouble()));
        goto L6
    L8:
        r12.endArray();
        if (r02.size() <= 2) goto L13;
        return CoordinateShifterManager.getCoordinateShifter().shiftLonLatAlt(((Double) r02.get(0)).doubleValue(), ((Double) r02.get(1)).doubleValue(), ((Double) r02.get(2)).doubleValue());
    L13:
        return CoordinateShifterManager.getCoordinateShifter().shiftLonLat(((Double) r02.get(0)).doubleValue(), ((Double) r02.get(1)).doubleValue());
    L15:
        throw null;
    }

    public void writePoint(JsonWriter r12, Point r22) {
        if (r22 != null) goto L4;
        return;
    L4:
        writePointList(r12, r22.coordinates2());
    }

    public void writePointList(JsonWriter r42, List<Double> r52) {
        if (r52 != null) goto L4;
        return;
    L4:
        r42.beginArray();
        List<Double> r02 = CoordinateShifterManager.getCoordinateShifter().unshiftPoint(r52);
        r42.value(GeoJsonUtils.trim(r02.get(0).doubleValue()));
        r42.value(GeoJsonUtils.trim(r02.get(1).doubleValue()));
        if (r52.size() <= 2) goto L7;
        r42.value(r02.get(2));
    L7:
        r42.endArray();
    }
}
