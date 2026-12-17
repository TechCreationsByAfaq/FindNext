package com.mapbox.geojson.shifter;

import com.mapbox.geojson.Point;
import java.util.List;

/* loaded from: classes.dex */
public interface CoordinateShifter {
    List<Double> shiftLonLat(double r12, double r32);

    List<Double> shiftLonLatAlt(double r12, double r32, double r52);

    List<Double> unshiftPoint(Point r12);

    List<Double> unshiftPoint(List<Double> r12);
}
