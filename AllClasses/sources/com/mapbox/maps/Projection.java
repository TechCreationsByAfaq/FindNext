package com.mapbox.maps;

import com.mapbox.bindgen.CleanerService;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.geojson.Point;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;

/* loaded from: classes.dex */
public final class Projection {
    protected long peer;

    public static class ProjectionPeerCleaner implements Runnable {
        private long peer;

        public ProjectionPeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            Projection.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public Projection(long r12) {
        setPeer(r12);
    }

    public static native void cleanNativePeer(long r02);

    public static native Point coordinateForProjectedMeters(ProjectedMeters r02);

    public static native double getLatitudeScale(double r02);

    public static native double getMetersPerPixelAtLatitude(double r02, double r22);

    public static native Vec2 latLngToMercatorXY(Point r02);

    public static native MercatorCoordinate project(Point r02, double r12);

    public static native ProjectedMeters projectedMetersForCoordinate(Point r02);

    private void setPeer(long r32) {
        this.peer = r32;
        if (r32 != 0) goto L5;
        return;
    L5:
        CleanerService.register(this, new ProjectionPeerCleaner(r32));
    }

    public static native Point unproject(MercatorCoordinate r02, double r12);

    public static native double worldSize(double r02);
}
