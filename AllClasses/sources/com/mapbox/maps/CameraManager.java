package com.mapbox.maps;

import com.mapbox.bindgen.CleanerService;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.None;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.geojson.Geometry;
import com.mapbox.geojson.Point;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.util.List;

/* loaded from: classes.dex */
public class CameraManager extends StyleManager {

    public static class CameraManagerPeerCleaner implements Runnable {
        private long peer;

        public CameraManagerPeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            CameraManager.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public CameraManager(long r32) {
        super(0);
        setPeer(r32);
    }

    public static native void cleanNativePeer(long r02);

    private void setPeer(long r32) {
        this.peer = r32;
        if (r32 != 0) goto L5;
        return;
    L5:
        CleanerService.register(this, new CameraManagerPeerCleaner(r32));
    }

    @Deprecated
    public native CameraOptions cameraForCoordinateBounds(CoordinateBounds r12, EdgeInsets r22, Double r32, Double r42, Double r52, ScreenCoordinate r6);

    public native Expected<String, CameraOptions> cameraForCoordinates(List<Point> r12, CameraOptions r22, EdgeInsets r32, Double r42, ScreenCoordinate r52);

    public native CameraOptions cameraForCoordinates(List<Point> r12, CameraOptions r22, ScreenBox r32);

    @Deprecated
    public native CameraOptions cameraForCoordinates(List<Point> r12, EdgeInsets r22, Double r32, Double r42);

    public native CameraOptions cameraForDrag(ScreenCoordinate r12, ScreenCoordinate r22);

    @Deprecated
    public native CameraOptions cameraForGeometry(Geometry r12, EdgeInsets r22, Double r32, Double r42);

    public native CoordinateBounds coordinateBoundsForCamera(CameraOptions r12);

    public native CoordinateBounds coordinateBoundsForCameraUnwrapped(CameraOptions r12);

    public native CoordinateBoundsZoom coordinateBoundsZoomForCamera(CameraOptions r12);

    public native CoordinateBoundsZoom coordinateBoundsZoomForCameraUnwrapped(CameraOptions r12);

    public native Point coordinateForPixel(ScreenCoordinate r12);

    public native CoordinateInfo coordinateInfoForPixel(ScreenCoordinate r12);

    public native List<Point> coordinatesForPixels(List<ScreenCoordinate> r12);

    public native List<CoordinateInfo> coordinatesInfoForPixels(List<ScreenCoordinate> r12);

    public native CameraBounds getBounds();

    public native CameraState getCameraState();

    public native FreeCameraOptions getFreeCameraOptions();

    public native boolean getRenderWorldCopies();

    public native boolean isPixelAboveHorizon(ScreenCoordinate r12);

    public native ScreenCoordinate pixelForCoordinate(Point r12);

    public native List<ScreenCoordinate> pixelsForCoordinates(List<Point> r12);

    public native Expected<String, None> setBounds(CameraBoundsOptions r12);

    public native void setCamera(CameraOptions r12);

    public native void setCamera(FreeCameraOptions r12);

    public native void setRenderWorldCopies(boolean r12);

    public native List<CanonicalTileID> tileCover(TileCoverOptions r12, CameraOptions r22);
}
