package com.mapbox.maps;

import com.mapbox.bindgen.CleanerService;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.geojson.Point;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;

/* loaded from: classes.dex */
public final class FreeCameraOptions {
    protected long peer;

    public static class FreeCameraOptionsPeerCleaner implements Runnable {
        private long peer;

        public FreeCameraOptionsPeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            FreeCameraOptions.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public FreeCameraOptions(long r12) {
        setPeer(r12);
    }

    public static native void cleanNativePeer(long r02);

    private void setPeer(long r32) {
        this.peer = r32;
        if (r32 != 0) goto L5;
        return;
    L5:
        CleanerService.register(this, new FreeCameraOptionsPeerCleaner(r32));
    }

    public native Double getAltitude();

    public native Point getLocation();

    public long getNativePtr() {
        return this.peer;
    }

    public native Vec4 getOrientation();

    public native Vec3 getPosition();

    public native void lookAtPoint(Point r12);

    public native void lookAtPoint(Point r12, double r22);

    public native void lookAtPoint(Point r12, double r22, Vec3 r42);

    public native void setAltitude(double r12);

    public native void setLocation(Point r12);

    public native void setLocation(Point r12, double r22);

    public native void setOrientation(Vec4 r12);

    public native void setPitchBearing(double r12, double r32);

    public native void setPosition(Vec3 r12);
}
