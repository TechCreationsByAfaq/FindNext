package com.mapbox.maps;

import android.content.res.TypedArray;
import com.mapbox.geojson.Point;
import com.mapbox.maps.CameraOptions;

/* loaded from: classes.dex */
public final class CameraAttributeParser {
    public static final CameraAttributeParser INSTANCE = null;
    private static CameraOptions.Builder cameraOptionsBuilder;

    static {
        INSTANCE = new CameraAttributeParser();
    }

    private CameraAttributeParser() {
    }

    private final double getCameraFloatAttribute(int r32, TypedArray r42) {
        double r33 = r42.getFloat(r32, 0.0f);
        if (cameraOptionsBuilder == null) goto L5;
    L8:
        return r33;
    L5:
        if (r33 == 0.0d) goto L8;
        cameraOptionsBuilder = new CameraOptions.Builder();
        goto L8
    }

    public static /* synthetic */ CameraOptions parseCameraOptions$default(CameraAttributeParser r02, TypedArray r12, float r22, int r32, Object r42) {
        if ((r32 & 2) == 0) goto L6;
        r22 = 1.0f;
    L6:
        return r02.parseCameraOptions(r12, r22);
    }

    public final CameraOptions parseCameraOptions(TypedArray r17, float r18) {
        kotlin.jvm.internal.l.g(r17, "attrs");
        cameraOptionsBuilder = null;
        CameraAttributeParser r22 = INSTANCE;
        double r32 = r22.getCameraFloatAttribute(R.styleable.mapbox_MapView_mapbox_cameraZoom, r17);
        if (r32 == 0.0d) goto L8;
        CameraOptions.Builder r7 = cameraOptionsBuilder;
        if (r7 == null) goto L8;
        r7.zoom(Double.valueOf(r32));
    L8:
        double r33 = r22.getCameraFloatAttribute(R.styleable.mapbox_MapView_mapbox_cameraTargetLng, r17);
        double r72 = r22.getCameraFloatAttribute(R.styleable.mapbox_MapView_mapbox_cameraTargetLat, r17);
        if (r72 == 0.0d) goto L11;
    L13:
        CameraOptions.Builder r9 = cameraOptionsBuilder;
        if (r9 == null) goto L16;
        r9.center(Point.fromLngLat(r33, r72));
    L16:
        double r34 = r22.getCameraFloatAttribute(R.styleable.mapbox_MapView_mapbox_cameraBearing, r17);
        if (r34 == 0.0d) goto L22;
        CameraOptions.Builder r73 = cameraOptionsBuilder;
        if (r73 == null) goto L22;
        r73.bearing(Double.valueOf(r34));
    L22:
        double r35 = r22.getCameraFloatAttribute(R.styleable.mapbox_MapView_mapbox_cameraPitch, r17);
        if (r35 == 0.0d) goto L28;
        CameraOptions.Builder r74 = cameraOptionsBuilder;
        if (r74 == null) goto L28;
        r74.pitch(Double.valueOf(r35));
    L28:
        double r36 = r22.getCameraFloatAttribute(R.styleable.mapbox_MapView_mapbox_cameraAnchorX, r17);
        double r75 = r22.getCameraFloatAttribute(R.styleable.mapbox_MapView_mapbox_cameraAnchorY, r17);
        if (r36 == 0.0d) goto L31;
    L33:
        CameraOptions.Builder r92 = cameraOptionsBuilder;
        if (r92 == null) goto L36;
        r92.anchor(new ScreenCoordinate(r36, r75));
    L36:
        double r8 = r22.getCameraFloatAttribute(R.styleable.mapbox_MapView_mapbox_cameraPaddingTop, r17);
        double r10 = r22.getCameraFloatAttribute(R.styleable.mapbox_MapView_mapbox_cameraPaddingLeft, r17);
        double r12 = r22.getCameraFloatAttribute(R.styleable.mapbox_MapView_mapbox_cameraPaddingBottom, r17);
        double r14 = r22.getCameraFloatAttribute(R.styleable.mapbox_MapView_mapbox_cameraPaddingRight, r17);
        if (r8 == 0.0d) goto L39;
    L45:
        CameraOptions.Builder r02 = cameraOptionsBuilder;
        if (r02 == null) goto L48;
        r02.padding(new EdgeInsets(r8, r10, r12, r14));
    L48:
        CameraOptions.Builder r03 = cameraOptionsBuilder;
        if (r03 != null) goto L51;
        return null;
    L51:
        return r03.build();
    L39:
        if (r10 != 0.0d) goto L45;
        if (r12 != 0.0d) goto L45;
        if (r14 != 0.0d) goto L45;
    L31:
        if (r75 != 0.0d) goto L33;
    L11:
        if (r33 != 0.0d) goto L13;
        goto L13
    }
}
