package L4;

import com.mapbox.geojson.Point;
import com.mapbox.maps.CameraBounds;
import com.mapbox.maps.CameraOptions;
import com.mapbox.maps.CameraState;
import com.mapbox.maps.EdgeInsets;
import com.mapbox.maps.MapCenterAltitudeMode;
import com.mapbox.maps.ScreenCoordinate;
import java.util.List;

/* loaded from: classes.dex */
public interface a {
    void cameraForCoordinates(List r12, CameraOptions r22, EdgeInsets r32, Double r42, ScreenCoordinate r52, B5.c r6);

    CameraOptions cameraForDrag(ScreenCoordinate r12, ScreenCoordinate r22);

    Point coordinateForPixel(ScreenCoordinate r12);

    CameraBounds getBounds();

    CameraState getCameraState();

    MapCenterAltitudeMode getCenterAltitudeMode();

    ScreenCoordinate pixelForCoordinate(Point r12);

    void setCamera(CameraOptions r12);

    void setCenterAltitudeMode(MapCenterAltitudeMode r12);
}
