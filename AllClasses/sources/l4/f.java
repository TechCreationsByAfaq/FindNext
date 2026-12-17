package L4;

import com.mapbox.geojson.Point;
import com.mapbox.maps.MercatorCoordinate;

/* loaded from: classes.dex */
public interface f {
    double getMetersPerPixelAtLatitude(double r12, double r32);

    MercatorCoordinate project(Point r12, double r22);

    Point unproject(MercatorCoordinate r12, double r22);
}
