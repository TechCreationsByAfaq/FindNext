package com.mapbox.maps.dsl;

import B5.c;
import com.mapbox.maps.CameraOptions;
import com.mapbox.maps.CameraState;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class CameraOptionsKtxKt {
    public static final CameraOptions cameraOptions(c r12) {
        l.g(r12, "block");
        CameraOptions.Builder r02 = new CameraOptions.Builder();
        r12.invoke(r02);
        CameraOptions r13 = r02.build();
        l.f(r13, "Builder().apply(block).build()");
        return r13;
    }

    public static final CameraOptions cameraOptions(CameraState r32, c r42) {
        l.g(r32, "cameraState");
        l.g(r42, "block");
        CameraOptions.Builder r33 = new CameraOptions.Builder().padding(r32.getPadding()).center(r32.getCenter()).bearing(Double.valueOf(r32.getBearing())).zoom(Double.valueOf(r32.getZoom())).pitch(Double.valueOf(r32.getPitch()));
        r42.invoke(r33);
        CameraOptions r34 = r33.build();
        l.f(r34, "cameraOptions");
        return r34;
    }
}
