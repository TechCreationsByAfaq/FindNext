package com.mapbox.geojson.gson;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.mapbox.geojson.BoundingBox;
import com.mapbox.geojson.Point;
import com.mapbox.geojson.exception.GeoJsonException;
import com.mapbox.geojson.shifter.CoordinateShifterManager;
import com.mapbox.geojson.utils.GeoJsonUtils;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class BoundingBoxTypeAdapter extends TypeAdapter<BoundingBox> {
    public BoundingBoxTypeAdapter() {
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ BoundingBox read(JsonReader r12) {
        return read(r12);
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ void write(JsonWriter r12, BoundingBox r22) {
        write2(r12, r22);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.gson.TypeAdapter
    public BoundingBox read(JsonReader r20) {
        ArrayList r02 = new ArrayList(6);
        r20.beginArray();
    L4:
        if (r20.hasNext() == false) goto L6;
        r02.add(Double.valueOf(r20.nextDouble()));
        goto L4
    L6:
        r20.endArray();
        if (r02.size() != 6) goto L11;
        return BoundingBox.fromLngLats(((Double) r02.get(0)).doubleValue(), ((Double) r02.get(1)).doubleValue(), ((Double) r02.get(2)).doubleValue(), ((Double) r02.get(3)).doubleValue(), ((Double) r02.get(4)).doubleValue(), ((Double) r02.get(5)).doubleValue());
    L11:
        if (r02.size() != 4) goto L15;
        return BoundingBox.fromLngLats(((Double) r02.get(0)).doubleValue(), ((Double) r02.get(1)).doubleValue(), ((Double) r02.get(2)).doubleValue(), ((Double) r02.get(3)).doubleValue());
    L15:
        throw new GeoJsonException("The value of the bbox member MUST be an array of length 2*n where n is the number of dimensions represented in the contained geometries,with all axes of the most southwesterly point followed  by all axes of the more northeasterly point. The axes order of a bbox follows the axes order of geometries.");
    }

    /* renamed from: write, reason: avoid collision after fix types in other method */
    public void write2(JsonWriter r7, BoundingBox r8) {
        if (r8 != null) goto L5;
        r7.nullValue();
        return;
    L5:
        r7.beginArray();
        Point r02 = r8.southwest();
        List<Double> r12 = CoordinateShifterManager.getCoordinateShifter().unshiftPoint(r02);
        r7.value(GeoJsonUtils.trim(r12.get(0).doubleValue()));
        r7.value(GeoJsonUtils.trim(r12.get(1).doubleValue()));
        if (r02.hasAltitude() == false) goto L8;
        r7.value(r12.get(2));
    L8:
        Point r82 = r8.northeast();
        List<Double> r03 = CoordinateShifterManager.getCoordinateShifter().unshiftPoint(r82);
        r7.value(GeoJsonUtils.trim(r03.get(0).doubleValue()));
        r7.value(GeoJsonUtils.trim(r03.get(1).doubleValue()));
        if (r82.hasAltitude() == false) goto L11;
        r7.value(r03.get(2));
    L11:
        r7.endArray();
    }
}
